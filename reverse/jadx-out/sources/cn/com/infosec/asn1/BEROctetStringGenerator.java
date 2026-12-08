package cn.com.infosec.asn1;

import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class BEROctetStringGenerator extends BERGenerator {

    private class BufferedBEROctetStream extends OutputStream {
        private byte[] _buf;
        private int _off;
        final /* synthetic */ BEROctetStringGenerator this$0;

        /* JADX WARN: Invalid debug info offset */
        BufferedBEROctetStream(BEROctetStringGenerator bEROctetStringGenerator, byte[] bArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.io.OutputStream
        public void write(int i) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public BEROctetStringGenerator(OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BEROctetStringGenerator(OutputStream outputStream, int i, boolean z) {
    }

    /* JADX WARN: Invalid debug info offset */
    public OutputStream getOctetOutputStream() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public OutputStream getOctetOutputStream(byte[] bArr) {
        return null;
    }
}
