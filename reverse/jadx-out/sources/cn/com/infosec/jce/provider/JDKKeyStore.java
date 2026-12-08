package cn.com.infosec.jce.provider;

import cn.com.infosec.jce.interfaces.BCKeyStore;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreSpi;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JDKKeyStore extends KeyStoreSpi implements BCKeyStore {
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    private static final String KEY_CIPHER = "PBEWithSHAAnd3-KeyTripleDES-CBC";
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    private static final int KEY_SALT_SIZE = 20;
    static final int KEY_SECRET = 2;
    private static final int MIN_ITERATIONS = 1024;
    static final int NULL = 0;
    static final int SEALED = 4;
    static final int SECRET = 3;
    private static final String STORE_CIPHER = "PBEWithSHAAndTwofish-CBC";
    private static final int STORE_SALT_SIZE = 20;
    private static final int STORE_VERSION = 1;
    protected SecureRandom random;
    protected Hashtable table;

    public static class InfosecStore extends JDKKeyStore {
        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyStore, java.security.KeyStoreSpi
        public void engineLoad(InputStream inputStream, char[] cArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyStore, java.security.KeyStoreSpi
        public void engineStore(OutputStream outputStream, char[] cArr) {
        }
    }

    private class StoreEntry {
        String alias;
        Certificate[] certChain;
        Date date;
        Object obj;
        final /* synthetic */ JDKKeyStore this$0;
        int type;

        /* JADX WARN: Invalid debug info offset */
        StoreEntry(JDKKeyStore jDKKeyStore, String str, Key key, char[] cArr, Certificate[] certificateArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        StoreEntry(JDKKeyStore jDKKeyStore, String str, Key key, Certificate[] certificateArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        StoreEntry(JDKKeyStore jDKKeyStore, String str, Certificate certificate) {
        }

        /* JADX WARN: Invalid debug info offset */
        StoreEntry(JDKKeyStore jDKKeyStore, String str, Date date, int i, Object obj) {
        }

        /* JADX WARN: Invalid debug info offset */
        StoreEntry(JDKKeyStore jDKKeyStore, String str, Date date, int i, Object obj, Certificate[] certificateArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        StoreEntry(JDKKeyStore jDKKeyStore, String str, byte[] bArr, Certificate[] certificateArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        String getAlias() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        Certificate[] getCertificateChain() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        Date getDate() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        Object getObject() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0021
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        java.lang.Object getObject(char[] r11) {
            /*
                Method dump skipped, instruction units count: 264
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyStore.StoreEntry.getObject(char[]):java.lang.Object");
        }

        /* JADX WARN: Invalid debug info offset */
        int getType() {
            return 0;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$0(JDKKeyStore jDKKeyStore, Key key, DataOutputStream dataOutputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Key access$1(JDKKeyStore jDKKeyStore, DataInputStream dataInputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000d
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.security.cert.Certificate decodeCertificate(java.io.DataInputStream r3) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L1d:
        L28:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyStore.decodeCertificate(java.io.DataInputStream):java.security.cert.Certificate");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0073
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.security.Key decodeKey(java.io.DataInputStream r6) {
        /*
            r5 = this;
            r0 = 0
            return r0
        La5:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyStore.decodeKey(java.io.DataInputStream):java.security.Key");
    }

    /* JADX WARN: Invalid debug info offset */
    private void encodeCertificate(Certificate certificate, DataOutputStream dataOutputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void encodeKey(Key key, DataOutputStream dataOutputStream) {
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
    @Override // java.security.KeyStoreSpi
    public Certificate[] engineGetCertificateChain(String str) {
        return null;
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
    @Override // java.security.KeyStoreSpi
    public void engineLoad(InputStream inputStream, char[] cArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyStoreSpi
    public void engineSetCertificateEntry(String str, Certificate certificate) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000f
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(java.lang.String r9, java.security.Key r10, char[] r11, java.security.cert.Certificate[] r12) {
        /*
            r8 = this;
            return
        L20:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyStore.engineSetKeyEntry(java.lang.String, java.security.Key, char[], java.security.cert.Certificate[]):void");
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
    @Override // java.security.KeyStoreSpi
    public void engineStore(OutputStream outputStream, char[] cArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected boolean isSameAs(byte[] bArr, byte[] bArr2) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    protected void loadStore(InputStream inputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected javax.crypto.Cipher makePBECipher(java.lang.String r4, int r5, char[] r6, byte[] r7, int r8) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L1c:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyStore.makePBECipher(java.lang.String, int, char[], byte[], int):javax.crypto.Cipher");
    }

    /* JADX WARN: Invalid debug info offset */
    protected void saveStore(OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.BCKeyStore
    public void setRandom(SecureRandom secureRandom) {
    }
}
