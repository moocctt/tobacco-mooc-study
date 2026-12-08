package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.asn1.x509.SubjectKeyIdentifier;
import cn.com.infosec.asn1.x509.X509ObjectIdentifiers;
import cn.com.infosec.jce.interfaces.BCKeyStore;
import java.security.Key;
import java.security.KeyStoreSpi;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JDKPKCS12KeyStore extends KeyStoreSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers, BCKeyStore {
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    static final int KEY_SECRET = 2;
    private static final int MIN_ITERATIONS = 1024;
    static final int NULL = 0;
    private static final int SALT_SIZE = 20;
    static final int SEALED = 4;
    static final int SECRET = 3;
    private CertificateFactory certFact;
    private IgnoresCaseHashtable certs;
    private Hashtable chainCerts;
    private Hashtable keyCerts;
    private IgnoresCaseHashtable keys;
    private Hashtable localIds;
    protected SecureRandom random;
    private static final DERObjectIdentifier KEY_ALGORITHM = PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC;
    private static final DERObjectIdentifier CERT_ALGORITHM = PKCSObjectIdentifiers.pbewithSHAAnd40BitRC2_CBC;

    public static class BCPKCS12KeyStore extends JDKPKCS12KeyStore {
    }

    private class CertId {
        byte[] id;
        final /* synthetic */ JDKPKCS12KeyStore this$0;

        /* JADX WARN: Invalid debug info offset */
        CertId(JDKPKCS12KeyStore jDKPKCS12KeyStore, PublicKey publicKey) {
        }

        /* JADX WARN: Invalid debug info offset */
        CertId(JDKPKCS12KeyStore jDKPKCS12KeyStore, byte[] bArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public boolean equals(Object obj) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        public int hashCode() {
            return 0;
        }
    }

    public static class DefPKCS12KeyStore extends JDKPKCS12KeyStore {
    }

    private static class IgnoresCaseHashtable {
        private Hashtable keys;
        private Hashtable orig;

        /* JADX WARN: Invalid debug info offset */
        private IgnoresCaseHashtable() {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ IgnoresCaseHashtable(IgnoresCaseHashtable ignoresCaseHashtable) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Enumeration elements() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Object get(String str) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Enumeration keys() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public void put(String str, Object obj) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Object remove(String str) {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0034
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public JDKPKCS12KeyStore(java.lang.String r4) {
        /*
            r3 = this;
            return
        L42:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKPKCS12KeyStore.<init>(java.lang.String):void");
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ SubjectKeyIdentifier access$0(JDKPKCS12KeyStore jDKPKCS12KeyStore, PublicKey publicKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static byte[] calculatePbeMac(DERObjectIdentifier dERObjectIdentifier, byte[] bArr, int i, char[] cArr, boolean z, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private SubjectKeyIdentifier createSubjectKeyId(PublicKey publicKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x001a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected byte[] cryptData(boolean r6, cn.com.infosec.asn1.x509.AlgorithmIdentifier r7, char[] r8, boolean r9, byte[] r10) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L49:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKPKCS12KeyStore.cryptData(boolean, cn.com.infosec.asn1.x509.AlgorithmIdentifier, char[], boolean, byte[]):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public Enumeration engineAliases() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public boolean engineContainsAlias(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public void engineDeleteEntry(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public Certificate engineGetCertificate(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public String engineGetCertificateAlias(Certificate certificate) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x003b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.KeyStoreSpi
    public java.security.cert.Certificate[] engineGetCertificateChain(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKPKCS12KeyStore.engineGetCertificateChain(java.lang.String):java.security.cert.Certificate[]");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public Date engineGetCreationDate(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public Key engineGetKey(String str, char[] cArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public boolean engineIsCertificateEntry(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public boolean engineIsKeyEntry(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0066
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.KeyStoreSpi
    public void engineLoad(java.io.InputStream r20, char[] r21) {
        /*
            Method dump skipped, instruction units count: 1368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKPKCS12KeyStore.engineLoad(java.io.InputStream, char[]):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public void engineSetCertificateEntry(String str, Certificate certificate) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public int engineSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x00dd
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.KeyStoreSpi
    public void engineStore(java.io.OutputStream r18, char[] r19) {
        /*
            Method dump skipped, instruction units count: 1196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKPKCS12KeyStore.engineStore(java.io.OutputStream, char[]):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.BCKeyStore
    public void setRandom(SecureRandom secureRandom) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x001a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected java.security.PrivateKey unwrapKey(cn.com.infosec.asn1.x509.AlgorithmIdentifier r6, byte[] r7, char[] r8, boolean r9) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L4b:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKPKCS12KeyStore.unwrapKey(cn.com.infosec.asn1.x509.AlgorithmIdentifier, byte[], char[], boolean):java.security.PrivateKey");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0007
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected byte[] wrapKey(java.lang.String r5, java.security.Key r6, cn.com.infosec.asn1.pkcs.PKCS12PBEParams r7, char[] r8) {
        /*
            r4 = this;
            r0 = 0
            return r0
        L2d:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKPKCS12KeyStore.wrapKey(java.lang.String, java.security.Key, cn.com.infosec.asn1.pkcs.PKCS12PBEParams, char[]):byte[]");
    }
}
