package com.zxy.studentapp.badges;

import android.app.NotificationChannel;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class MyService extends Service {
    public static int count;
    private boolean isStop;
    IconBadgeNumManager setIconBadgeNumManager;
    Thread thread;

    /* JADX INFO: renamed from: com.zxy.studentapp.badges.MyService$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ MyService this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final MyService this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.lang.Runnable
        public void run() {
            /*
                r2 = this;
                return
            Le:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.badges.MyService.AnonymousClass1.run():void");
        }
    }

    static {
        C.i(33554547);
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$000(MyService myService) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$100(MyService myService) {
    }

    private static native NotificationChannel createNotificationChannel();

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x001d
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void sendIconNumNotification() {
        /*
            r5 = this;
            return
        L90:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.badges.MyService.sendIconNumNotification():void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public native void onDestroy();

    /* JADX WARN: Invalid debug info offset */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 0;
    }
}
