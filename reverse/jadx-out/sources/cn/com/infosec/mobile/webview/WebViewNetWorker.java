package cn.com.infosec.mobile.webview;

import java.io.IOException;
import java.io.InputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface WebViewNetWorker {

    public static final class HttpResult {
        public InputStream responseBody;
        public int responseCode;
        public JSONObject responseHeaders;
        public String responseMsg;

        /* JADX WARN: Invalid debug info offset */
        public HttpResult() {
        }

        /* JADX WARN: Invalid debug info offset */
        public HttpResult(int i, String str, JSONObject jSONObject, InputStream inputStream) {
        }

        /* JADX WARN: Invalid debug info offset */
        public InputStream getResponseBody() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public int getResponseCode() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public JSONObject getResponseHeaders() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public String getResponseMsg() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public void setResponseBody(InputStream inputStream) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setResponseCode(int i) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setResponseHeaders(JSONObject jSONObject) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void setResponseMsg(String str) {
        }
    }

    HttpResult handleNetworkRequest(String str, String str2, String str3, String str4) throws IOException;
}
