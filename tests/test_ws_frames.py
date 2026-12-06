"""mooc_ws: 帧编解码 / 握手 / 半帧超时清 buf —— 全部走假 socket, 不联网。

回归背景:
- recv_text 超时若不清 self.buf, 半帧残留会让重连后的新连接解析错位（审计 中5）
- 帧长度 126/127 扩展编码与掩码解码是纯手写的 RFC 6455 实现, 需要回归保护
"""
import struct

from mooc_ws import WSClient, WSClosed


class _Raises:
    """pytest.raises 的本地极简替身: 本文件不用夹具, 免第三方导入依赖。"""

    def __init__(self, exc_type, match=None):
        self.exc_type = exc_type
        self.match = match

    def __enter__(self):
        return self

    def __exit__(self, et, ev, tb):
        if et is None:
            raise AssertionError(f"expected {self.exc_type.__name__} not raised")
        if not issubclass(et, self.exc_type):
            return False
        if self.match and self.match not in str(ev):
            raise AssertionError(f"{self.match!r} not in {ev!r}")
        return True


def raises(exc_type, match=None):
    return _Raises(exc_type, match)


class _Timeout:
    pass


TIMEOUT = _Timeout()
CLOSED = _Timeout()          # recv 返回 b"" 表示对端关闭


class FakeSocket:
    """按脚本逐段吐数据; sendall 全量记录, 便于断言客户端发出的帧。"""

    def __init__(self, script):
        self.script = list(script)
        self.sent = []
        self.frames = []          # 帧单独记录: 排除握手 HTTP 请求
        self.closed = False
        self.timeout = None

    def settimeout(self, t):
        self.timeout = t

    def sendall(self, data):
        self.sent.append(bytes(data))
        if not data.startswith(b"GET "):
            self.frames.append(bytes(data))

    def recv(self, n):
        if not self.script:
            raise TimeoutError()
        item = self.script.pop(0)
        if item is TIMEOUT:
            raise TimeoutError()
        if item is CLOSED:
            return b""
        return item

    def close(self):
        self.closed = True


def _connect_with(fake, url):
    """在假 socket 上完成握手, 返回 WSClient（不打桩 patch 残留）。"""
    import mooc_ws as m
    orig = m.socket.create_connection
    m.socket.create_connection = lambda addr, timeout=None: fake
    try:
        return WSClient(url)
    finally:
        m.socket.create_connection = orig


def make_client(script, url="ws://mooc.ctt.cn/api/v1/course-study/ws/course?token=t"):
    """造一个已握手的 WSClient: 握手响应 101, 剩余字节进 buf。返回 (client, fake)。"""
    fake = FakeSocket(script)
    fake.script.insert(
        0, b"HTTP/1.1 101 Switching Protocols\r\n"
           b"Upgrade: websocket\r\nConnection: Upgrade\r\n"
           b"Sec-WebSocket-Accept: fake\r\n\r\n")
    return _connect_with(fake, url), fake


def frame(opcode, payload=b"", fin=True, mask=None):
    """按 RFC 6455 编一帧。mask=None 表示不掩码（服务端→客户端的常规形态）。"""
    b1 = (0x80 if fin else 0x00) | opcode
    n = len(payload)
    if mask is None:
        if n < 126:
            return struct.pack("!BB", b1, n) + payload
        if n < 65536:
            return struct.pack("!BBH", b1, 126, n) + payload
        return struct.pack("!BBQ", b1, 127, n) + payload
    if n < 126:
        head = struct.pack("!BB", b1, 0x80 | n)
    elif n < 65536:
        head = struct.pack("!BBH", b1, 0x80 | 126, n)
    else:
        head = struct.pack("!BBQ", b1, 0x80 | 127, n)
    masked = bytes(b ^ mask[i % 4] for i, b in enumerate(payload))
    return head + mask + masked


def unmask_client_frame(sent):
    """解开客户端发出的掩码帧: 返回 (opcode, payload)。"""
    b1, b2 = sent[0], sent[1]
    opcode = b1 & 0x0F
    n = b2 & 0x7F
    off = 2
    if n == 126:
        n = struct.unpack("!H", sent[2:4])[0]
        off = 4
    elif n == 127:
        n = struct.unpack("!Q", sent[2:10])[0]
        off = 10
    mask = sent[off:off + 4]
    payload = bytes(b ^ mask[i % 4] for i, b in enumerate(sent[off + 4:off + 4 + n]))
    return opcode, payload


# ---------------------------------------------------------------- 握手

def test_handshake_leftover_bytes_go_into_buf():
    """握手响应里夹带的完整帧不能丢, 直接留在 buf 里等 recv 消费。"""
    payload = frame(0x1, b"PANG")
    fake = FakeSocket([])
    fake.script.insert(0, b"HTTP/1.1 101 Switching Protocols\r\n\r\n" + payload)
    client = _connect_with(fake, "ws://x/course")
    assert client.buf == payload
    op, data = client.recv()
    assert (op, data) == (0x1, b"PANG")


def test_handshake_reject_raises_wsclosed():
    fake = FakeSocket([b"HTTP/1.1 403 Forbidden\r\n\r\n"])
    with raises(WSClosed, match="升级失败"):
        _connect_with(fake, "ws://x/course")


def test_handshake_connection_closed_midway():
    fake = FakeSocket([b"HTTP/1.1 101 Switching", CLOSED])   # 半个头就断了
    with raises(WSClosed, match="握手期间连接被关闭"):
        _connect_with(fake, "ws://x/course")


# ---------------------------------------------------------------- 帧接收

def test_recv_unmasked_text_frame():
    c, _ = make_client([frame(0x1, b"hello")])
    assert c.recv() == (0x1, b"hello")


def test_recv_masked_frame_unmasks_payload():
    c, _ = make_client([frame(0x2, b"\x01\x02\x03", mask=b"\xa5\x5a\x00\xff")])
    op, data = c.recv()
    assert (op, data) == (0x2, b"\x01\x02\x03")


def test_recv_empty_frame():
    c, _ = make_client([frame(0x1, b"")])
    assert c.recv() == (0x1, b"")


def test_recv_16bit_extended_length():
    payload = b"x" * 300
    c, _ = make_client([frame(0x1, payload)])
    assert c.recv() == (0x1, payload)


def test_recv_64bit_extended_length():
    payload = b"y" * 70000
    c, _ = make_client([frame(0x1, payload)])
    assert c.recv() == (0x1, payload)


def test_recv_frame_split_across_chunks():
    """半帧: 头/载荷分多个 chunk 到达, buf 要正确续接。"""
    f = frame(0x1, b"chunked-payload")
    c, _ = make_client([f[:1], f[1:3], f[3:6], f[6:]])
    assert c.recv() == (0x1, b"chunked-payload")


def test_recv_peer_close_raises():
    c, _ = make_client([CLOSED])
    with raises(WSClosed, match="连接被关闭"):
        c.recv()


def test_ping_auto_pong_then_next_frame():
    """服务端 PING → 客户端必须回同载荷的 PONG, 然后继续读下一帧。"""
    c, fake = make_client([frame(0x9, b"probe"),
                           frame(0x1, b"timeExpand_30")])
    op, data = c.recv()
    assert (op, data) == (0x1, b"timeExpand_30")
    assert len(fake.frames) == 1                    # 只回了这一帧
    p_op, p_data = unmask_client_frame(fake.frames[0])
    assert p_op == 0xA                               # PONG
    assert p_data == b"probe"                        # PONG 载荷 = PING 载荷


def test_pong_from_server_is_skipped():
    c, _ = make_client([frame(0xA, b"ack"), frame(0x1, b"real")])
    assert c.recv() == (0x1, b"real")


def test_server_close_frame_raises():
    c, _ = make_client([frame(0x8, b"")])
    with raises(WSClosed, match="服务端主动关闭"):
        c.recv()


def test_recv_text_decodes_utf8_with_replacement():
    c, _ = make_client([frame(0x1, b"\xff\xfe bad")])
    text = c.recv_text()
    assert "bad" in text and "\ufffd" in text


def test_recv_text_timeout_clears_buf_and_raises():
    """审计 中5: 半帧超时必须清空残留并抛 WSClosed, 让上层重连。"""
    f = frame(0x1, b"never-completes")
    c, fake = make_client([f[:2], TIMEOUT])
    with raises(WSClosed, match="收帧超时"):
        c.recv_text(timeout=1)
    assert c.buf == b""                              # 半帧残留必须清掉
    assert fake.timeout == 1


def test_recv_text_idle_timeout_propagates():
    """审计 中5 收尾: 纯空闲超时（未消费任何字节）交上层按节奏处理, 不弃连接。"""
    c, fake = make_client([TIMEOUT])
    with raises(TimeoutError):
        c.recv_text(timeout=1)
    assert c.buf == b""


# ---------------------------------------------------------------- 帧发送

def test_send_text_frame_is_masked():
    c, fake = make_client([])
    c.send("PING")
    assert len(fake.frames) == 1
    op, payload = unmask_client_frame(fake.frames[0])
    assert (op, payload) == (0x1, b"PING")
    assert fake.frames[0][1] & 0x80                  # 客户端帧必须带掩码位
    assert fake.frames[0][1] & 0x7F == 4


def test_send_extended_16bit_frame():
    c, fake = make_client([])
    payload = b"z" * 300
    c._send_frame(payload)
    op, data = unmask_client_frame(fake.frames[0])
    assert op == 0x1 and data == payload
    assert fake.frames[0][1] & 0x7F == 126


def test_send_extended_64bit_frame():
    c, fake = make_client([])
    payload = b"z" * 70000
    c._send_frame(payload)
    op, data = unmask_client_frame(fake.frames[0])
    assert op == 0x1 and data == payload
    assert fake.frames[0][1] & 0x7F == 127


def test_close_sends_close_frame_then_idempotent():
    c, fake = make_client([])
    c.close()
    assert fake.closed is True
    assert c.sock is None
    op, payload = unmask_client_frame(fake.frames[0])
    assert op == 0x8 and payload == b""
    c.close()                                        # sock 已为 None, 二次关不炸
