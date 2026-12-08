package cn.com.infosec.mobile.android;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import cn.com.infosec.mobile.android.net.FileDownloadAsyncTask;
import cn.com.infosec.mobile.android.net.FileUploadAsyncTask;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.xlog.XLog;
import cn.com.infosec.mobile.tls.SSL_PROTOCOL;
import cn.com.infosec.mobile.tls.TLSAndroidUtils;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.text.Typography;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import xhttp3.Call;
import xhttp3.Callback;
import xhttp3.ConnectionSpec;
import xhttp3.FormBody;
import xhttp3.OkHttpClient;
import xhttp3.Request;
import xhttp3.Response;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSDefaultNetworkImpl extends NetworkInterface {
    private String HOST;
    private ExecutorService executors;
    private final Handler mainHandler;
    private OkHttpClient okHttpClient;
    private String sslCACert;

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.IMSDefaultNetworkImpl$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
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
        }
    }

    private static final class MyHostNameVerifier implements HostnameVerifier {
        private MyHostNameVerifier() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    private static final class MyX509TrustManager implements X509TrustManager {
        private String[] trustCerts;

        public MyX509TrustManager(String[] strArr) {
            this.trustCerts = strArr;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            try {
                X509Certificate[] x509CertificateArr = new X509Certificate[this.trustCerts.length];
                for (int i = 0; i < this.trustCerts.length; i++) {
                    x509CertificateArr[i] = (X509Certificate) CertificateFactory.getInstance("X.509", IHSM.INFOSEC).generateCertificate(new ByteArrayInputStream(Base64.decode(this.trustCerts[i], 2)));
                }
                return x509CertificateArr;
            } catch (NoSuchProviderException e) {
                e.printStackTrace();
                return null;
            } catch (CertificateException e2) {
                e2.printStackTrace();
                return null;
            }
        }
    }

    public IMSDefaultNetworkImpl(Context context, String str, String str2) {
        this.HOST = str;
        this.sslCACert = str2;
        TLSAndroidUtils.version();
        this.executors = Executors.newCachedThreadPool();
        this.mainHandler = new Handler(context.getMainLooper());
        try {
            if (TextUtils.isEmpty(str2)) {
                this.okHttpClient = new OkHttpClient();
            } else {
                String[] strArrFilterCerts = filterCerts(str2);
                X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(Base64.decode(strArrFilterCerts[0], 2)));
                if (x509Certificate != null) {
                    if (TextUtils.equals(x509Certificate.getSigAlgOID(), "1.2.156.10197.1.501")) {
                        OkHttpClient.Builder builderHostnameVerifier = new OkHttpClient.Builder().sslSocketFactory(createGMSSLSocketFactory(strArrFilterCerts), new MyX509TrustManager(strArrFilterCerts)).connectionSpecs(getConnectionSpecs(SSL_PROTOCOL.GM)).hostnameVerifier(new MyHostNameVerifier());
                        long j = IMSSdk.timeoutMillSeconds;
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        this.okHttpClient = builderHostnameVerifier.readTimeout(j, timeUnit).connectTimeout(IMSSdk.timeoutMillSeconds, timeUnit).writeTimeout(IMSSdk.timeoutMillSeconds, timeUnit).build();
                    } else {
                        OkHttpClient.Builder builderHostnameVerifier2 = new OkHttpClient.Builder().sslSocketFactory(createGJSSLSocketFactory(strArrFilterCerts), new MyX509TrustManager(strArrFilterCerts)).connectionSpecs(getConnectionSpecs(SSL_PROTOCOL.GJ)).hostnameVerifier(new MyHostNameVerifier());
                        long j2 = IMSSdk.timeoutMillSeconds;
                        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                        this.okHttpClient = builderHostnameVerifier2.readTimeout(j2, timeUnit2).connectTimeout(IMSSdk.timeoutMillSeconds, timeUnit2).writeTimeout(IMSSdk.timeoutMillSeconds, timeUnit2).build();
                    }
                } else {
                    this.okHttpClient = new OkHttpClient();
                }
            }
        } catch (Exception e) {
            this.okHttpClient = new OkHttpClient();
            e.printStackTrace();
        }
    }

    private SSLSocketFactory createGJSSLSocketFactory(String[] strArr) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null);
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        for (int i = 0; i < strArr.length; i++) {
            keyStore.setCertificateEntry("CACert" + i, (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(Base64.decode(strArr[i], 2))));
        }
        KeyStore keyStore2 = KeyStore.getInstance("AndroidCAStore");
        keyStore2.load(null);
        Enumeration<String> enumerationAliases = keyStore2.aliases();
        while (enumerationAliases.hasMoreElements()) {
            String strNextElement = enumerationAliases.nextElement();
            keyStore.setCertificateEntry(strNextElement, keyStore2.getCertificate(strNextElement));
        }
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
        trustManagerFactory.init(keyStore);
        sSLContext.init(new KeyManager[0], trustManagerFactory.getTrustManagers(), SecureRandom.getInstance("SHA1PRNG"));
        return sSLContext.getSocketFactory();
    }

    private SSLSocketFactory createGMSSLSocketFactory(String[] strArr) {
        return TLSAndroidUtils.createSSLSocketFactory("GMTLSV1.1", strArr);
    }

    private void doRequest(final NetworkInterface.NetworkCallback<JSONObject> networkCallback, final String str, Request request) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.okHttpClient.newCall(request).enqueue(new Callback() { // from class: cn.com.infosec.mobile.android.IMSDefaultNetworkImpl.1
            @Override // xhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                IMSDefaultNetworkImpl.this.mainHandler.post(new Runnable(this, iOException) { // from class: cn.com.infosec.mobile.android.IMSDefaultNetworkImpl.1.1
                    final /* synthetic */ AnonymousClass1 this$1;
                    final /* synthetic */ IOException val$e;

                    /* JADX WARN: Invalid debug info offset */
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                });
            }

            @Override // xhttp3.Callback
            public void onResponse(Call call, final Response response) {
                if (IMSSdk.enableLogRequestTime) {
                    XLog.d("接口 " + str + " 请求时间: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                }
                final String strString = response.body().string();
                if (IMSSdk.enableDebugLog) {
                    XLog.d("接口 " + str + " 响应数据: " + strString);
                }
                IMSDefaultNetworkImpl.this.mainHandler.post(new Runnable() { // from class: cn.com.infosec.mobile.android.IMSDefaultNetworkImpl.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!response.isSuccessful()) {
                            networkCallback.onFailed("网络请求失败: " + strString);
                            XLog.d("接口 " + str + " 网络请求失败: " + strString);
                            return;
                        }
                        try {
                            networkCallback.onSucceed(new JSONObject(strString));
                        } catch (JSONException unused) {
                            networkCallback.onFailed("Json解析异常: " + strString);
                            XLog.d("接口 " + str + " Json解析异常: " + strString);
                        }
                    }
                });
            }
        });
    }

    private ArrayList<ConnectionSpec> getConnectionSpecs(SSL_PROTOCOL ssl_protocol) {
        ArrayList<ConnectionSpec> arrayList = new ArrayList<>();
        int i = AnonymousClass5.$SwitchMap$cn$com$infosec$mobile$tls$SSL_PROTOCOL[ssl_protocol.ordinal()];
        if (i == 1) {
            arrayList.add(new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).tlsVersions("GMTLSv1.1").cipherSuites("TLS_ECC_WITH_SM4_SM3", "TLS_ECDHE_WITH_SM4_SM3").build());
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("protocol not supported " + ssl_protocol);
            }
            arrayList.add(ConnectionSpec.MODERN_TLS);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FormBody getRequestBody(Map<String, String> map) {
        FormBody.Builder builder = new FormBody.Builder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.add(entry.getKey(), entry.getValue());
        }
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseError(IOException iOException, NetworkInterface.NetworkCallback<JSONObject> networkCallback, String str) {
        String strConcat;
        if (iOException instanceof ConnectTimeoutException) {
            strConcat = "连接服务器超时";
        } else if (iOException instanceof SocketTimeoutException) {
            strConcat = "请求超时";
        } else if (iOException instanceof UnknownHostException) {
            strConcat = "域名解析异常";
        } else if (iOException instanceof SSLHandshakeException) {
            strConcat = "SSL握手异常";
        } else if (iOException instanceof InterruptedIOException) {
            strConcat = "IO中断异常";
        } else if (iOException instanceof EOFException) {
            strConcat = "流结束异常";
        } else if (iOException instanceof UnsupportedEncodingException) {
            strConcat = "编码异常";
        } else if (iOException instanceof ProtocolException) {
            strConcat = "协议异常";
        } else {
            strConcat = !TextUtils.isEmpty(iOException.getMessage()) ? "网络请求失败，原因: ".concat(iOException.getMessage()) : "网络请求失败";
        }
        XLog.d("接口 " + str + " 请求失败 callback = " + strConcat);
        networkCallback.onFailed(strConcat);
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    protected void doDownload(String str, String str2, File file, NetworkInterface.NetworkDownloadCallback networkDownloadCallback) {
        new FileDownloadAsyncTask(file, networkDownloadCallback).execute(str, str2, this.sslCACert);
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    protected void doHTTPGet(String str, Map<String, String> map, NetworkInterface.NetworkCallback<JSONObject> networkCallback) {
        String strConcat = getExactHost().concat(str);
        doRequest(networkCallback, strConcat, new Request.Builder().url(strConcat).get().build());
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    protected void doHTTPPost(String str, Map<String, String> map, NetworkInterface.NetworkCallback<JSONObject> networkCallback) {
        String strConcat = getExactHost().concat(str);
        doRequest(networkCallback, str, new Request.Builder().url(strConcat).post(getRequestBody(map)).build());
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    protected void doUpload(String str, String str2, File file, Map<String, String> map, NetworkInterface.NetworkUploadCallback networkUploadCallback) {
        new FileUploadAsyncTask(file, map, networkUploadCallback).execute(str, str2, this.sslCACert);
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    protected String encodeParametersForGet(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(URLEncoder.encode(entry.getKey()));
            sb.append('=');
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(URLEncoder.encode(value));
            }
            sb.append(Typography.amp);
        }
        return sb.toString();
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    protected byte[] encodeParametersForPost(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(URLEncoder.encode(entry.getKey(), str));
                sb.append('=');
                String value = entry.getValue();
                if (!TextUtils.isEmpty(value)) {
                    sb.append(URLEncoder.encode(value, str));
                }
                sb.append(Typography.amp);
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("不支持的编码格式: " + str, e);
        }
    }

    public String[] filterCerts(String str) {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("\n");
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (String str2 : strArrSplit) {
            if (str2.startsWith("-----BEGIN CERTIFICATE-----")) {
                z = true;
            } else if (str2.startsWith("-----END CERTIFICATE-----")) {
                arrayList.add(sb.toString());
                sb = new StringBuilder();
                z = false;
            } else if (z) {
                sb.append(str2.trim());
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    public String getExactHost() {
        return (TextUtils.isEmpty(this.sslCACert) ? "http" : "https").concat("://").concat(this.HOST);
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    public String getSSLTrustCert() {
        return this.sslCACert;
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    protected boolean doDownload(String str, String str2) {
        return ((File) this.executors.submit(new Callable<File>(this, str, str2) { // from class: cn.com.infosec.mobile.android.IMSDefaultNetworkImpl.4
            final /* synthetic */ IMSDefaultNetworkImpl this$0;
            final /* synthetic */ String val$destFilePath;
            final /* synthetic */ String val$urlSuffix;

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Invalid debug info offset */
            @Override // java.util.concurrent.Callable
            public File call() {
                return null;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ File call() {
                return null;
            }
        }).get()).length() > 0;
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    protected JSONObject doHTTPGet(String str, Map<String, String> map) {
        return (JSONObject) this.executors.submit(new Callable<JSONObject>(this, str) { // from class: cn.com.infosec.mobile.android.IMSDefaultNetworkImpl.2
            final /* synthetic */ IMSDefaultNetworkImpl this$0;
            final /* synthetic */ String val$urlSuffix;

            /* JADX WARN: Invalid debug info offset */
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ JSONObject call() {
                return null;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
            public JSONObject call2() {
                return null;
            }
        }).get();
    }

    @Override // cn.com.infosec.mobile.android.net.NetworkInterface
    protected JSONObject doHTTPPost(final String str, final Map<String, String> map) {
        try {
            return (JSONObject) this.executors.submit(new Callable<JSONObject>() { // from class: cn.com.infosec.mobile.android.IMSDefaultNetworkImpl.3
                @Override // java.util.concurrent.Callable
                public JSONObject call() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Response responseExecute = IMSDefaultNetworkImpl.this.okHttpClient.newCall(new Request.Builder().url(IMSDefaultNetworkImpl.this.getExactHost().concat(str)).post(IMSDefaultNetworkImpl.this.getRequestBody(map)).build()).execute();
                    if (IMSSdk.enableLogRequestTime) {
                        XLog.d("接口 " + str + " 请求时间: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                    }
                    String strString = responseExecute.body().string();
                    if (IMSSdk.enableDebugLog) {
                        XLog.d("接口 " + str + " 响应数据: " + strString);
                    }
                    if (responseExecute.isSuccessful()) {
                        return new JSONObject(strString);
                    }
                    XLog.d("接口 " + str + " doHTTPPost 网络请求失败");
                    return null;
                }
            }).get();
        } catch (InterruptedException | ExecutionException e) {
            XLog.d("接口 " + str + " 网络请求失败", e);
            return null;
        }
    }
}
