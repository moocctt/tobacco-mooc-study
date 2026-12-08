package cn.com.infosec.asn1;

import cn.com.infosec.util.io.Streams;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class DefiniteLengthInputStream extends LimitedInputStream {
    private static final byte[] EMPTY_BYTES = new byte[0];
    private int _length;

    DefiniteLengthInputStream(InputStream inputStream, int i) {
        super(inputStream);
        if (i < 0) {
            throw new IllegalArgumentException("negative lengths not allowed");
        }
        this._length = i;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this._length <= 0) {
            setParentEofDetect(true);
            return -1;
        }
        int i = this._in.read();
        if (i < 0) {
            throw new EOFException();
        }
        this._length--;
        return i;
    }

    byte[] toByteArray() throws EOFException {
        byte[] bArr;
        int i = this._length;
        if (i > 0) {
            bArr = new byte[i];
            if (Streams.readFully(this._in, bArr) < this._length) {
                throw new EOFException();
            }
            this._length = 0;
        } else {
            bArr = EMPTY_BYTES;
        }
        setParentEofDetect(true);
        return bArr;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this._length;
        if (i3 > 0) {
            int i4 = this._in.read(bArr, i, Math.min(i2, i3));
            if (i4 >= 0) {
                this._length -= i4;
                return i4;
            }
            throw new EOFException();
        }
        setParentEofDetect(true);
        return -1;
    }
}
