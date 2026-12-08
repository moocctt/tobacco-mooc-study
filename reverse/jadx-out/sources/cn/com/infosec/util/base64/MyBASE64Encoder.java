package cn.com.infosec.util.base64;

import cn.com.bouncycastle.pqc.math.linearalgebra.Matrix;
import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class MyBASE64Encoder extends MyCharacterEncoder {
    private static final char[] pem_array = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'M', 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', 'Y', Matrix.MATRIX_TYPE_ZERO, 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    @Override // cn.com.infosec.util.base64.MyCharacterEncoder
    protected int bytesPerAtom() {
        return 3;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.base64.MyCharacterEncoder
    protected int bytesPerLine() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.base64.MyCharacterEncoder
    protected void encodeAtom(OutputStream outputStream, byte[] bArr, int i, int i2) {
    }
}
