package cn.com.infosec.mobile.android;

import android.content.Context;
import cn.com.bouncycastle.crypto.Digest;
import cn.com.bouncycastle.tls.crypto.impl.external.ExternalCredentialedProvider;
import cn.com.infosec.mobile.android.managers.CertManager;
import cn.com.infosec.mobile.android.managers.SignManager;
import java.security.SecureRandom;
import java.util.List;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class MAuthSDKCredentialedProvider extends ExternalCredentialedProvider {
    private String PIN;
    private String cert;
    private CertManager certManager;
    private SignManager signManager;
    private String userName;

    /* JADX WARN: Invalid debug info offset */
    public MAuthSDKCredentialedProvider(Context context, String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.bouncycastle.tls.crypto.impl.external.ExternalCryptor
    public byte[] decrypt(byte[] bArr) {
        return null;
    }

    @Override // cn.com.bouncycastle.tls.crypto.impl.external.ExternalCryptor
    public List<byte[]> generateKeyExchange(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.bouncycastle.tls.crypto.impl.external.ExternalCertificateSource
    public String getEncCert() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.bouncycastle.tls.crypto.impl.external.ExternalCertificateSource
    public String getSignCert() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.bouncycastle.tls.crypto.impl.external.ExternalCryptor
    public byte[] signHash(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.bouncycastle.tls.crypto.impl.external.ExternalCryptor
    public byte[] signHashWithPSS(byte[] bArr, Digest digest, SecureRandom secureRandom) {
        return null;
    }
}
