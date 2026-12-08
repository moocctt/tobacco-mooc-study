package com.zxy.studentapp.business.utils;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public final class PermissionUtils {
    private static OnPermissionListener mOnPermissionListener = null;
    private static int mRequestCode = -1;

    public interface OnPermissionListener {
        void onPermissionDenied(String[] deniedPermissions);

        void onPermissionGranted();
    }

    public static abstract class RationaleHandler {
        private Context context;
        private String[] permissions;
        private int requestCode;

        /* JADX WARN: Invalid debug info offset */
        public void requestPermissionsAgain() {
        }

        protected abstract void showRationale();

        /* JADX WARN: Invalid debug info offset */
        void showRationale(Context context, int requestCode, String[] permissions) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private static String[] getDeniedPermissions(final Context context, final String[] permissions) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean hasAlwaysDeniedPermission(final Context context, final String... deniedPermissions) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static void onRequestPermissionsResult(Activity context, int requestCode, String[] permissions, int[] grantResults) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void requestPermissions(Context context, int requestCode, String[] permissions, OnPermissionListener listener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void requestPermissions(Context context, int requestCode, String[] permissions, OnPermissionListener listener, RationaleHandler handler) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static boolean shouldShowRequestPermissionRationale(final Context context, final String... deniedPermissions) {
        return false;
    }
}
