package cn.com.infosec.mobile.android.net;

import android.os.AsyncTask;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class FileUploadAsyncTask extends AsyncTask<String, Integer, Object> {
    private Map<String, String> params;
    private File srcFile;
    private NetworkInterface.NetworkUploadCallback uploadCallback;

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.net.FileUploadAsyncTask$1, reason: invalid class name */
    class AnonymousClass1 implements InfosecHttpRequest.ProgressCallback {
        final /* synthetic */ FileUploadAsyncTask this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(FileUploadAsyncTask fileUploadAsyncTask) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.net.InfosecHttpRequest.ProgressCallback
        public void onProgress(long j, long j2, float f) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public FileUploadAsyncTask(File file, Map<String, String> map, NetworkInterface.NetworkUploadCallback networkUploadCallback) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$000(FileUploadAsyncTask fileUploadAsyncTask, Object[] objArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Object doInBackground(String[] strArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected Object doInBackground2(String... strArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.os.AsyncTask
    protected void onPreExecute() {
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX INFO: renamed from: onProgressUpdate, reason: avoid collision after fix types in other method */
    protected void onProgressUpdate2(Integer... numArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onProgressUpdate(Integer[] numArr) {
    }
}
