package com.zxy.video.danmuku.jni;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DeviceUtils {
    public static final String ABI_MIPS = "mips";
    public static final String ABI_X86 = "x86";
    private static final int EM_386 = 3;
    private static final int EM_AARCH64 = 183;
    private static final int EM_ARM = 40;
    private static final int EM_MIPS = 8;
    private static ARCH sArch = ARCH.Unknown;

    public enum ARCH {
        Unknown,
        ARM,
        X86,
        MIPS,
        ARM64
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static synchronized com.zxy.video.danmuku.jni.DeviceUtils.ARCH getMyCpuArch() {
        /*
            r0 = 0
            return r0
        L6e:
        L73:
        L76:
        L79:
        L7c:
        L7e:
        L88:
        L8a:
        L94:
        L9c:
        La5:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.jni.DeviceUtils.getMyCpuArch():com.zxy.video.danmuku.jni.DeviceUtils$ARCH");
    }

    /* JADX WARN: Invalid debug info offset */
    public static String get_CPU_ABI() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static String get_CPU_ABI2() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean isARMSimulatedByX86() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean isMagicBoxDevice() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean isMiBox2Device() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean isProblemBoxDevice() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean isRealARMArch() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean isRealX86Arch() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean supportABI(String requestAbi) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean supportMips() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean supportX86() {
        return false;
    }
}
