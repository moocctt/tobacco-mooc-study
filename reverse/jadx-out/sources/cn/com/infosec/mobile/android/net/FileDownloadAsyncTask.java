package cn.com.infosec.mobile.android.net;

import android.os.AsyncTask;
import java.io.File;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class FileDownloadAsyncTask extends AsyncTask<String, Integer, Object> {
    private File destDirectory;
    private NetworkInterface.NetworkDownloadCallback downloadCallback;

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.net.FileDownloadAsyncTask$1, reason: invalid class name */
    class AnonymousClass1 implements InfosecHttpRequest.ProgressCallback {
        final /* synthetic */ FileDownloadAsyncTask this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(FileDownloadAsyncTask fileDownloadAsyncTask) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.net.InfosecHttpRequest.ProgressCallback
        public void onProgress(long j, long j2, float f) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public FileDownloadAsyncTask(File file, NetworkInterface.NetworkDownloadCallback networkDownloadCallback) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$000(FileDownloadAsyncTask fileDownloadAsyncTask, Object[] objArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Object doInBackground(String[] strArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected java.lang.Object doInBackground2(java.lang.String... r9) {
        /*
            r8 = this;
            r0 = 0
            return r0
        L9:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.net.FileDownloadAsyncTask.doInBackground2(java.lang.String[]):java.lang.Object");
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
