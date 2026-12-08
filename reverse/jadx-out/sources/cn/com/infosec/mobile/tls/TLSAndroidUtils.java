package cn.com.infosec.mobile.tls;

import android.text.TextUtils;
import cn.com.bouncycastle.tls.TLSUtils;
import cn.com.bouncycastle.tls.crypto.impl.external.ExternalCredentialedProvider;
import cn.com.infosec.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import org.apache.hc.client5.http.ssl.NoopHostnameVerifier;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactoryBuilder;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class TLSAndroidUtils extends TLSUtils {
    static {
        caches.put("PLATFORM", "Android");
    }

    private static OkHttpClient.Builder getBuilder(SSLSocketFactory sSLSocketFactory, List<ConnectionSpec> list, String[] strArr, boolean z) throws GeneralSecurityException, IOException {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.sslSocketFactory(sSLSocketFactory, (X509TrustManager) createTrustManager(strArr));
        if (!list.isEmpty()) {
            builder.connectionSpecs(list);
        }
        if (z) {
            builder.hostnameVerifier(createDefaultHostNameVerifier());
        }
        return builder;
    }

    public static OkHttpClient.Builder createOkHttpClientBuilder(SSL_PROTOCOL ssl_protocol, boolean z, boolean z2, String[] strArr) throws GeneralSecurityException, IOException {
        String str;
        caches.put("IS_IN_OKHTTP", true);
        caches.put("IS_OKHTTP4", Boolean.valueOf(z));
        List<ConnectionSpec> listCreateOkHttpConnectionSpecs = createOkHttpConnectionSpecs(z);
        ConnectionSpec connectionSpec = listCreateOkHttpConnectionSpecs.get(0);
        ConnectionSpec connectionSpec2 = listCreateOkHttpConnectionSpecs.get(1);
        ArrayList arrayList = new ArrayList();
        int i = AnonymousClass1.$SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[ssl_protocol.ordinal()];
        if (i == 1) {
            arrayList.add(connectionSpec);
            str = "GMTLSv1.1";
        } else if (i == 2) {
            arrayList.add(connectionSpec2);
            str = "TLS";
        } else if (i == 3) {
            str = "MIXTLS";
        } else if (i == 4) {
            str = "XIMTLS";
        } else if (i != 5) {
            str = null;
        } else {
            if (!z) {
                throw new GeneralSecurityException("TLSv1.3 not supported before okhttp4");
            }
            arrayList.add(connectionSpec2);
            str = "TLSv1.3";
        }
        return getBuilder(createSSLSocketFactory(str, strArr), arrayList, strArr, z2);
    }

    /* JADX INFO: renamed from: cn.com.infosec.mobile.tls.TLSAndroidUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL;

        static {
            int[] iArr = new int[SSL_PROTOCOL.values().length];
            $SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL = iArr;
            try {
                iArr[SSL_PROTOCOL.GM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[SSL_PROTOCOL.GJ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[SSL_PROTOCOL.GMThenGJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[SSL_PROTOCOL.GJThenGM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[SSL_PROTOCOL.TLS13.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static OkHttpClient.Builder createOkHttpClientBuilder(SSL_PROTOCOL ssl_protocol, boolean z, boolean z2, String[] strArr, String str, String str2, String str3, String str4, String str5, String str6) throws GeneralSecurityException, IOException {
        String str7;
        caches.put("IS_IN_OKHTTP", true);
        caches.put("IS_OKHTTP4", Boolean.valueOf(z));
        List<ConnectionSpec> listCreateOkHttpConnectionSpecs = createOkHttpConnectionSpecs(z);
        ConnectionSpec connectionSpec = listCreateOkHttpConnectionSpecs.get(0);
        ConnectionSpec connectionSpec2 = listCreateOkHttpConnectionSpecs.get(1);
        ArrayList arrayList = new ArrayList();
        int i = AnonymousClass1.$SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[ssl_protocol.ordinal()];
        if (i == 1) {
            arrayList.add(connectionSpec);
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                throw new GeneralSecurityException("keystore params must mot null");
            }
            str7 = "GMTLSv1.1";
        } else if (i == 2) {
            arrayList.add(connectionSpec2);
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                throw new GeneralSecurityException("sign keystore params must mot null");
            }
            str7 = "TLS";
        } else if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    throw new GeneralSecurityException("unsupported protocol");
                }
                if (!z) {
                    throw new GeneralSecurityException("TLSv1.3 not supported before okhttp4");
                }
                arrayList.add(connectionSpec2);
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                    throw new GeneralSecurityException("sign keystore params must mot null");
                }
                str7 = "TLSv1.3";
            } else {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                    throw new GeneralSecurityException("keystore params must mot null");
                }
                str7 = "XIMTLS";
            }
        } else {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                throw new GeneralSecurityException("keystore params must mot null");
            }
            str7 = "MIXTLS";
        }
        return getBuilder(createSSLSocketFactory(str7, strArr, str, str2, str3, str4, str5, str6), arrayList, strArr, z2);
    }

    public static OkHttpClient.Builder createOkHttpClientBuilder(SSL_PROTOCOL ssl_protocol, boolean z, boolean z2, String[] strArr, InputStream inputStream, String str, String str2, InputStream inputStream2, String str3, String str4) throws GeneralSecurityException, IOException {
        String str5;
        caches.put("IS_IN_OKHTTP", true);
        caches.put("IS_OKHTTP4", Boolean.valueOf(z));
        List<ConnectionSpec> listCreateOkHttpConnectionSpecs = createOkHttpConnectionSpecs(z);
        ConnectionSpec connectionSpec = listCreateOkHttpConnectionSpecs.get(0);
        ConnectionSpec connectionSpec2 = listCreateOkHttpConnectionSpecs.get(1);
        ArrayList arrayList = new ArrayList();
        int i = AnonymousClass1.$SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[ssl_protocol.ordinal()];
        if (i == 1) {
            arrayList.add(connectionSpec);
            if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || inputStream2 == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                throw new GeneralSecurityException("keystore params must mot null");
            }
            str5 = "GMTLSv1.1";
        } else if (i == 2) {
            arrayList.add(connectionSpec2);
            if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                throw new GeneralSecurityException("sign keystore params must mot null");
            }
            str5 = "TLS";
        } else if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    throw new GeneralSecurityException("unsupported protocol");
                }
                if (!z) {
                    throw new GeneralSecurityException("TLSv1.3 not supported before okhttp4");
                }
                arrayList.add(connectionSpec2);
                if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    throw new GeneralSecurityException("sign keystore params must mot null");
                }
                str5 = "TLSv1.3";
            } else {
                if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || inputStream2 == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                    throw new GeneralSecurityException("keystore params must mot null");
                }
                str5 = "XIMTLS";
            }
        } else {
            if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || inputStream2 == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                throw new GeneralSecurityException("keystore params must mot null");
            }
            str5 = "MIXTLS";
        }
        return getBuilder(createSSLSocketFactory(str5, strArr, inputStream, str, str2, inputStream2, str3, str4), arrayList, strArr, z2);
    }

    public static OkHttpClient.Builder createOkHttpClientBuilder(SSL_PROTOCOL ssl_protocol, boolean z, boolean z2, String[] strArr, ExternalCredentialedProvider externalCredentialedProvider) throws GeneralSecurityException, IOException {
        String str;
        caches.put("IS_IN_OKHTTP", true);
        caches.put("IS_OKHTTP4", Boolean.valueOf(z));
        List<ConnectionSpec> listCreateOkHttpConnectionSpecs = createOkHttpConnectionSpecs(z);
        ConnectionSpec connectionSpec = listCreateOkHttpConnectionSpecs.get(0);
        ConnectionSpec connectionSpec2 = listCreateOkHttpConnectionSpecs.get(1);
        ArrayList arrayList = new ArrayList();
        if (ssl_protocol == SSL_PROTOCOL.GM) {
            arrayList.add(connectionSpec);
            str = "GMTLSv1.1";
        } else if (ssl_protocol == SSL_PROTOCOL.GJ) {
            arrayList.add(connectionSpec2);
            str = "TLS";
        } else if (ssl_protocol == SSL_PROTOCOL.GMThenGJ) {
            str = "MIXTLS";
        } else if (ssl_protocol == SSL_PROTOCOL.GJThenGM) {
            str = "XIMTLS";
        } else {
            if (ssl_protocol != SSL_PROTOCOL.TLS13) {
                throw new GeneralSecurityException("unsupported protocol");
            }
            if (!z) {
                throw new GeneralSecurityException("TLSv1.3 not supported before okhttp4");
            }
            arrayList.add(connectionSpec2);
            str = "TLSv1.3";
        }
        if (externalCredentialedProvider == null) {
            throw new GeneralSecurityException("externalCredentialedProvider params must not null");
        }
        return getBuilder(createSSLSocketFactory(str, strArr, externalCredentialedProvider), arrayList, strArr, z2);
    }

    public static List<ConnectionSpec> createOkHttpConnectionSpecs(boolean z) {
        ConnectionSpec.Builder builder = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS);
        String[] strArr = new String[1];
        strArr[0] = z ? "TLSv1.2" : "GMTLSv1.1";
        return Arrays.asList(builder.tlsVersions(strArr).cipherSuites("TLS_ECC_WITH_SM4_SM3", "TLS_ECDHE_WITH_SM4_SM3").build(), ConnectionSpec.MODERN_TLS);
    }

    private static SSLConnectionSocketFactory getSslConnectFactory(SSLContext sSLContext, boolean z) {
        SSLConnectionSocketFactoryBuilder sslContext = SSLConnectionSocketFactoryBuilder.create().setSslContext(sSLContext);
        if (z) {
            sslContext.setHostnameVerifier(NoopHostnameVerifier.INSTANCE).build();
        }
        return sslContext.build();
    }

    public static SSLConnectionSocketFactory createHttpClientConnectionManagerBuilder(SSL_PROTOCOL ssl_protocol, boolean z, String[] strArr) throws GeneralSecurityException, IOException {
        String str;
        int i = AnonymousClass1.$SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[ssl_protocol.ordinal()];
        if (i == 1) {
            str = "GMTLSv1.1";
        } else if (i == 2) {
            str = "TLS";
        } else if (i == 3) {
            str = "MIXTLS";
        } else if (i == 4) {
            str = "XIMTLS";
        } else {
            if (i != 5) {
                throw new GeneralSecurityException("unsupported protocol");
            }
            str = "TLSv1.3";
        }
        return getSslConnectFactory(createSSLContext(str, strArr), z);
    }

    public static SSLConnectionSocketFactory createHttpClientConnectionManagerBuilder(SSL_PROTOCOL ssl_protocol, boolean z, String[] strArr, String str, String str2, String str3, String str4, String str5, String str6) throws GeneralSecurityException, IOException {
        String str7;
        int i = AnonymousClass1.$SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[ssl_protocol.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                                throw new GeneralSecurityException("sign keystore params must mot null");
                            }
                            str7 = "TLSv1.3";
                        } else {
                            throw new GeneralSecurityException("unsupported protocol");
                        }
                    } else {
                        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                            throw new GeneralSecurityException("keystore params must mot null");
                        }
                        str7 = "XIMTLS";
                    }
                } else {
                    if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                        throw new GeneralSecurityException("keystore params must mot null");
                    }
                    str7 = "MIXTLS";
                }
            } else {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                    throw new GeneralSecurityException("sign keystore params must mot null");
                }
                str7 = "TLS";
            }
        } else {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
                throw new GeneralSecurityException("keystore params must mot null");
            }
            str7 = "GMTLSv1.1";
        }
        return getSslConnectFactory(createSSLContext(str7, strArr, str, str2, str3, str4, str5, str6), z);
    }

    public static SSLConnectionSocketFactory createHttpClientConnectionManagerBuilder(SSL_PROTOCOL ssl_protocol, boolean z, String[] strArr, InputStream inputStream, String str, String str2, InputStream inputStream2, String str3, String str4) throws GeneralSecurityException, IOException {
        String str5;
        int i = AnonymousClass1.$SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[ssl_protocol.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                                throw new GeneralSecurityException("sign keystore params must mot null");
                            }
                            str5 = "TLSv1.3";
                        } else {
                            throw new GeneralSecurityException("unsupported protocol");
                        }
                    } else {
                        if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || inputStream2 == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                            throw new GeneralSecurityException("keystore params must mot null");
                        }
                        str5 = "XIMTLS";
                    }
                } else {
                    if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || inputStream2 == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                        throw new GeneralSecurityException("keystore params must mot null");
                    }
                    str5 = "MIXTLS";
                }
            } else {
                if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    throw new GeneralSecurityException("sign keystore params must mot null");
                }
                str5 = "TLS";
            }
        } else {
            if (inputStream == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || inputStream2 == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                throw new GeneralSecurityException("keystore params must mot null");
            }
            str5 = "GMTLSv1.1";
        }
        return getSslConnectFactory(createSSLContext(str5, strArr, inputStream, str, str2, inputStream2, str3, str4), z);
    }

    public static SSLConnectionSocketFactory createHttpClientConnectionManagerBuilder(SSL_PROTOCOL ssl_protocol, boolean z, String[] strArr, ExternalCredentialedProvider externalCredentialedProvider) throws GeneralSecurityException, IOException {
        String str;
        if (ssl_protocol == SSL_PROTOCOL.GM) {
            str = "GMTLSv1.1";
        } else if (ssl_protocol == SSL_PROTOCOL.GJ) {
            str = "TLS";
        } else if (ssl_protocol == SSL_PROTOCOL.GMThenGJ) {
            str = "MIXTLS";
        } else if (ssl_protocol == SSL_PROTOCOL.GJThenGM) {
            str = "XIMTLS";
        } else {
            if (ssl_protocol != SSL_PROTOCOL.TLS13) {
                throw new GeneralSecurityException("unsupported protocol");
            }
            str = "TLSv1.3";
        }
        if (externalCredentialedProvider == null) {
            throw new GeneralSecurityException("externalCredentialedProvider params must mot null");
        }
        return getSslConnectFactory(createSSLContext(str, strArr, externalCredentialedProvider), z);
    }

    public static String version() {
        getVersionName();
        return BuildConfig.VERSION_NAME;
    }
}
