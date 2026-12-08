package com.zxy.studentapp.common.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.baidu.idl.face.platform.FaceEnvironment;
import com.gensee.routine.IRTEvent;
import com.umeng.commonsdk.proguard.g;
import com.zxy.studentapp.R;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DeviceSecurityChecker {
    private static final boolean DEBUG = true;
    private static final String TAG = "DeviceSecurityChecker";
    private static final String[] ROOT_PATHS = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/data/adb/magisk", "/data/adb/modules"};
    private static final String[] COMMON_EMULATOR_FILES = {"/system/bin/qemu-props", "/dev/socket/qemud", "/dev/qemu_pipe", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/androVM-prop", "/system/lib/libdvm_qemu.so", "/dev/vboxguest", "/dev/vboxuser", "/dev/ttVM", "/system/bin/ttVM-prop"};
    private static final String[][] VENDOR_FILES = {new String[]{"/data/data/com.ldmnq.ldplayer", "/system/bin/ldprop", "/system/bin/ldmount", "/system/lib/libldvm.so", "/system/bin/ldplayer"}, new String[]{"/system/bin/nox-prop", "/system/lib/libnoxd.so", "/data/data/com.bignox.noxserver"}, new String[]{"/system/bin/mumu-prop", "/dev/mumu"}, new String[]{"/system/bin/memu-prop", "/dev/memud"}, new String[]{"/system/bin/gameloop-prop", "/data/data/com.tencent.gameloop"}, new String[]{"/system/bin/bluestacks-prop", "/dev/bstt"}};
    private static final String[] EMULATOR_BUILD_KEYWORDS = {"emulator", "simulator", "android_", "vbox", "qemu", "goldfish", "ranchu", "genymotion", "nox", "mumu", "memu", "ldplayer", "ttvm", "androVM", "bst", "gameloop", "bluestacks", "vbox86p"};
    private static final String[] VIRTUAL_NIC_KEYWORDS = {"vbox", "vmnet", "vmx", "qemu", "virbr", "docker"};
    private static final String[] SENSOR_KEYWORDS = {"goldfish", "qemu", "virtual", "emulator"};

    private static boolean checkCpuArchitecture() {
        return false;
    }

    public static boolean isRooted() {
        Log.d(TAG, "========== 开始 Root 检测 ==========");
        boolean z = logCheck("checkBuildTags", checkBuildTags()) || logCheck("checkRootPaths", checkRootPaths()) || logCheck("checkSuCommand", checkSuCommand()) || logCheck("checkMagisk", checkMagisk());
        Log.d(TAG, "Root 检测结果: " + z);
        return z;
    }

    private static boolean checkBuildTags() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    private static boolean checkRootPaths() {
        for (String str : ROOT_PATHS) {
            if (new File(str).exists()) {
                Log.d(TAG, "发现 Root 路径: " + str);
                return true;
            }
        }
        return false;
    }

    private static boolean checkSuCommand() {
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
            boolean z = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
            if (processExec != null) {
                processExec.destroy();
            }
            return z;
        } catch (Throwable unused) {
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }

    private static boolean checkMagisk() {
        return new File("/data/adb/magisk").exists() || new File("/data/adb/modules").exists();
    }

    public static boolean isEmulator() {
        Log.d(TAG, "========== 开始模拟器检测 ==========");
        boolean z = logCheck("checkBuildProperties", checkBuildProperties()) || logCheck("checkCommonEmulatorFiles", checkCommonEmulatorFiles()) || logCheck("checkVendorSpecificFiles", checkVendorSpecificFiles()) || logCheck("checkQemuDrivers", checkQemuDrivers()) || logCheck("checkKernelQemuProperty", checkKernelQemuProperty()) || logCheck("checkVirtualNetworkInterface", checkVirtualNetworkInterface()) || logCheck("checkCpuInfo", checkCpuInfo()) || logCheck("checkProcesses", checkProcesses()) || logCheck("checkFingerprintConflict", checkFingerprintConflict()) || logCheck("checkMemInfo", checkMemInfo()) || logCheck("checkProcMaps", checkProcMaps()) || logCheck("checkSystemPropertiesDeep", checkSystemPropertiesDeep());
        Log.d(TAG, "模拟器检测结果: " + z);
        return z;
    }

    public static boolean isEmulator(Context context) {
        boolean z = isEmulator() || logCheck("checkTelephony", checkTelephony(context)) || logCheck("checkSensors", checkSensors(context)) || logCheck("checkSensorNames", checkSensorNames(context)) || logCheck("checkServices", checkServices(context));
        Log.d(TAG, "带 Context 的模拟器检测结果: " + z);
        return z;
    }

    private static boolean logCheck(String name, boolean value) {
        if (value) {
            Log.d(TAG, ">>> " + name + " 返回 true");
        }
        return value;
    }

    private static boolean checkBuildProperties() {
        String[] strArr = {Build.PRODUCT, Build.MODEL, Build.MANUFACTURER, Build.BRAND, Build.DEVICE, Build.HARDWARE, Build.FINGERPRINT, Build.BOARD, Build.BOOTLOADER, Build.DISPLAY, Build.HOST};
        for (int i = 0; i < 11; i++) {
            String str = strArr[i];
            if (!TextUtils.isEmpty(str) && containsAnyIgnoreCase(str, EMULATOR_BUILD_KEYWORDS)) {
                Log.d(TAG, "Build 属性匹配: " + str);
                return true;
            }
        }
        return false;
    }

    private static boolean checkCommonEmulatorFiles() {
        for (String str : COMMON_EMULATOR_FILES) {
            if (new File(str).exists()) {
                Log.d(TAG, "发现通用模拟器文件: " + str);
                return true;
            }
        }
        return false;
    }

    private static boolean checkVendorSpecificFiles() {
        for (String[] strArr : VENDOR_FILES) {
            for (String str : strArr) {
                if (new File(str).exists()) {
                    Log.d(TAG, "发现厂商特有模拟器文件: " + str);
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean checkQemuDrivers() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("ls /dev/").getInputStream()));
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    return false;
                }
                if (line.contains("qemu") || line.contains("vbox") || line.contains("nox") || line.contains("mumu") || line.contains("memu")) {
                    break;
                }
            } while (!line.contains("bst"));
            Log.d(TAG, "发现模拟器驱动: /dev/" + line);
            return true;
        } catch (Exception e) {
            Log.e(TAG, "检查驱动异常", e);
            return false;
        }
    }

    private static boolean checkKernelQemuProperty() {
        try {
            String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.kernel.qemu");
            return !TextUtils.isEmpty(str) && "1".equals(str);
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean checkVirtualNetworkInterface() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                String name = ((NetworkInterface) it.next()).getName();
                if (name != null && containsAnyIgnoreCase(name, VIRTUAL_NIC_KEYWORDS)) {
                    Log.d(TAG, "发现虚拟网卡: " + name);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "检查网卡异常", e);
            return false;
        }
    }

    private static boolean checkCpuInfo() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            do {
                line = bufferedReader.readLine();
                if (line != null) {
                    if (line.toLowerCase().contains("hypervisor") || line.toLowerCase().contains("vbox")) {
                        break;
                    }
                } else {
                    bufferedReader.close();
                    return false;
                }
            } while (!line.toLowerCase().contains("qemu"));
            Log.d(TAG, "CPU 信息包含虚拟机特征: " + line);
            bufferedReader.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean checkProcesses() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("ps").getInputStream()));
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    return false;
                }
                if (line.contains("vbox") || line.contains("qemu") || line.contains("nox") || line.contains("mumu")) {
                    break;
                }
            } while (!line.contains("ldplayer"));
            Log.d(TAG, "发现模拟器进程: " + line);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean checkFingerprintConflict() {
        String str = Build.FINGERPRINT;
        String str2 = Build.BRAND;
        String str3 = Build.HARDWARE;
        if (str == null) {
            return false;
        }
        if (containsAnyIgnoreCase(str, "sdk_gphone", "emulator", "vbox", "qemu") && !containsAnyIgnoreCase(str2, "vbox", "qemu", "sdk", "emulator", "generic", "unknown", FaceEnvironment.OS)) {
            Log.d(TAG, "指纹矛盾[规则1]: 指纹含模拟器关键词，品牌为正常品牌");
            return true;
        }
        if (!containsAnyIgnoreCase(str, "huawei", "samsung", "xiaomi", "oppo", "vivo", "oneplus", "google") || str3 == null || !containsAnyIgnoreCase(str3, "qemu", "vbox", "goldfish", "ranchu")) {
            return false;
        }
        Log.d(TAG, "指纹矛盾[规则2]: 指纹含真机品牌，硬件为虚拟化");
        return true;
    }

    private static boolean checkMemInfo() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"));
            do {
                line = bufferedReader.readLine();
                if (line != null) {
                }
                bufferedReader.close();
                return false;
            } while (!line.startsWith("MemTotal:"));
            String strReplaceAll = line.replaceAll("\\D+", "");
            if (!strReplaceAll.isEmpty()) {
                long j = Long.parseLong(strReplaceAll) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                if (j <= 4) {
                    Log.d(TAG, "内存较小: " + j + "GB (辅助信息)");
                }
            }
            bufferedReader.close();
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean checkProcMaps() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (!line.contains("/data/") && !line.toLowerCase(Locale.US).contains("knox") && (line.contains("qemu") || line.contains("vbox") || line.contains("nox") || line.contains("mumu") || line.contains("ldplayer") || line.contains("ldprop") || line.contains("ldmount") || line.contains("libldvm.so") || line.contains("goldfish"))) {
                        if (!line.contains("libc_malloc_debug_qemu.so") && !line.contains("libdvm_qemu.so")) {
                            Log.d(TAG, "maps 中包含虚拟化相关路径: " + line);
                            bufferedReader.close();
                            return true;
                        }
                    }
                } else {
                    bufferedReader.close();
                    return false;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean checkSystemPropertiesDeep() {
        String strSubstring;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop").getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    String strSubstring2 = null;
                    if (line.startsWith("[") && line.contains("]: [")) {
                        int iIndexOf = line.indexOf("]: [");
                        strSubstring = line.substring(1, iIndexOf);
                        int iLastIndexOf = line.lastIndexOf(93);
                        int i = iIndexOf + 4;
                        if (iLastIndexOf > i) {
                            strSubstring2 = line.substring(i, iLastIndexOf);
                        }
                    } else {
                        strSubstring2 = line;
                        strSubstring = strSubstring2;
                    }
                    if (!containsAnyIgnoreCase(strSubstring, "knox") && !containsAnyIgnoreCase(strSubstring, "lgemu")) {
                        if (containsAnyIgnoreCase(strSubstring, "vbox", "nox", "mumu", "ldplayer", "androVM", "genymotion", "ttVM")) {
                            Log.d(TAG, "getprop 高特异性关键词: " + line);
                            bufferedReader.close();
                            return true;
                        }
                        if (strSubstring.toLowerCase(Locale.US).contains("qemu")) {
                            if (strSubstring2 != null && !"0".equals(strSubstring2.trim()) && !"false".equalsIgnoreCase(strSubstring2.trim())) {
                                Log.d(TAG, "getprop qemu 属性值非零: " + line);
                                bufferedReader.close();
                                return true;
                            }
                            if (strSubstring2 != null && containsAnyIgnoreCase(strSubstring2, "qemu", "goldfish", "vbox")) {
                                Log.d(TAG, "getprop qemu 属性值含虚拟化关键词: " + line);
                                bufferedReader.close();
                                return true;
                            }
                            Log.d(TAG, "getprop 忽略 qemu 属性（值为0/无风险）: " + line);
                        } else if (!line.toLowerCase(Locale.US).contains("knox") && !line.toLowerCase(Locale.US).contains("lgemu") && (line.toLowerCase(Locale.US).contains("qemu") || line.toLowerCase(Locale.US).contains("vbox") || line.toLowerCase(Locale.US).contains("nox") || line.toLowerCase(Locale.US).contains("mumu") || line.toLowerCase(Locale.US).contains("ldplayer") || line.toLowerCase(Locale.US).contains("androVM") || line.toLowerCase(Locale.US).contains("genymotion") || line.toLowerCase(Locale.US).contains("ttVM"))) {
                            Log.d(TAG, "getprop 行整体包含模拟器关键词: " + line);
                            bufferedReader.close();
                            return true;
                        }
                    }
                } else {
                    bufferedReader.close();
                    return false;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean checkSensorNames(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService(g.aa);
        if (sensorManager == null) {
            return false;
        }
        Iterator<Sensor> it = sensorManager.getSensorList(-1).iterator();
        while (it.hasNext()) {
            String name = it.next().getName();
            if (name != null && containsAnyIgnoreCase(name, SENSOR_KEYWORDS)) {
                Log.d(TAG, "传感器名称包含模拟器关键词: " + name);
                return true;
            }
        }
        return false;
    }

    private static boolean checkServices(Context context) {
        try {
            Method method = Class.forName("android.os.ServiceManager").getMethod("getService", String.class);
            String[] strArr = {"ldplayer", "nox", "mumu", "memu", "qemu", "vbox"};
            for (int i = 0; i < 6; i++) {
                String str = strArr[i];
                if (method.invoke(null, str) != null) {
                    Log.d(TAG, "发现模拟器系统服务: " + str);
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private static boolean checkTelephony(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(IRTEvent.IRoomEvent.AppPlatform.APP_PHONE);
            if (telephonyManager == null) {
                return false;
            }
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            if (TextUtils.isEmpty(networkOperatorName) || !networkOperatorName.equalsIgnoreCase("Android")) {
                return false;
            }
            Log.d(TAG, "运营商名称为 Android");
            return true;
        } catch (SecurityException e) {
            Log.w(TAG, "电话权限缺失", e);
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean checkSensors(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService(g.aa);
        if (sensorManager == null || !sensorManager.getSensorList(-1).isEmpty()) {
            return false;
        }
        Log.d(TAG, "传感器列表为空，疑似模拟器");
        return true;
    }

    private static boolean containsAnyIgnoreCase(String text, String... keywords) {
        if (text == null) {
            return false;
        }
        String lowerCase = text.toLowerCase(Locale.US);
        for (String str : keywords) {
            if (lowerCase.contains(str.toLowerCase(Locale.US))) {
                return true;
            }
        }
        return false;
    }

    public static String getDetailedReport(Context context) {
        SensorManager sensorManager;
        StringBuilder sb = new StringBuilder();
        sb.append("========== 设备检测详细报告 ==========\n");
        sb.append("Root 检测结果: ");
        sb.append(isRooted());
        sb.append("\n");
        sb.append("模拟器检测结果: ");
        sb.append(isEmulator(context));
        sb.append("\n\n");
        sb.append("Build 信息:\n");
        sb.append("  BOARD: ");
        sb.append(Build.BOARD);
        sb.append("\n");
        sb.append("  BOOTLOADER: ");
        sb.append(Build.BOOTLOADER);
        sb.append("\n");
        sb.append("  BRAND: ");
        sb.append(Build.BRAND);
        sb.append("\n");
        sb.append("  DEVICE: ");
        sb.append(Build.DEVICE);
        sb.append("\n");
        sb.append("  DISPLAY: ");
        sb.append(Build.DISPLAY);
        sb.append("\n");
        sb.append("  FINGERPRINT: ");
        sb.append(Build.FINGERPRINT);
        sb.append("\n");
        sb.append("  HARDWARE: ");
        sb.append(Build.HARDWARE);
        sb.append("\n");
        sb.append("  HOST: ");
        sb.append(Build.HOST);
        sb.append("\n");
        sb.append("  ID: ");
        sb.append(Build.ID);
        sb.append("\n");
        sb.append("  MANUFACTURER: ");
        sb.append(Build.MANUFACTURER);
        sb.append("\n");
        sb.append("  MODEL: ");
        sb.append(Build.MODEL);
        sb.append("\n");
        sb.append("  PRODUCT: ");
        sb.append(Build.PRODUCT);
        sb.append("\n");
        sb.append("  TAGS: ");
        sb.append(Build.TAGS);
        sb.append("\n");
        sb.append("  TYPE: ");
        sb.append(Build.TYPE);
        sb.append("\n");
        sb.append("  USER: ");
        sb.append(Build.USER);
        sb.append("\n");
        sb.append("  SDK: ");
        sb.append(Build.VERSION.SDK_INT);
        sb.append("\n");
        sb.append("\n检查模拟器文件:\n");
        String[] strArr = COMMON_EMULATOR_FILES;
        int length = strArr.length;
        int i = 0;
        while (true) {
            String str = "存在";
            if (i >= length) {
                break;
            }
            String str2 = strArr[i];
            sb.append("  ");
            sb.append(str2);
            sb.append(": ");
            if (!new File(str2).exists()) {
                str = "不存在";
            }
            sb.append(str);
            sb.append("\n");
            i++;
        }
        for (String[] strArr2 : VENDOR_FILES) {
            for (String str3 : strArr2) {
                sb.append("  ");
                sb.append(str3);
                sb.append(": ");
                sb.append(new File(str3).exists() ? "存在" : "不存在");
                sb.append("\n");
            }
        }
        if (context != null && (sensorManager = (SensorManager) context.getSystemService(g.aa)) != null) {
            int size = sensorManager.getSensorList(-1).size();
            sb.append("\n传感器数量: ");
            sb.append(size);
            sb.append("\n");
        }
        return sb.toString();
    }

    public static List<String> getRootReasons() {
        ArrayList arrayList = new ArrayList();
        if (checkBuildTagsWithReason() != null) {
            arrayList.add(checkBuildTagsWithReason());
        }
        if (checkRootPathsWithReason() != null) {
            arrayList.add(checkRootPathsWithReason());
        }
        if (checkSuCommandWithReason() != null) {
            arrayList.add(checkSuCommandWithReason());
        }
        if (checkMagiskWithReason() != null) {
            arrayList.add(checkMagiskWithReason());
        }
        return arrayList;
    }

    public static List<String> getEmulatorReasons(Context context) {
        ArrayList arrayList = new ArrayList();
        String strCheckBuildPropertiesWithReason = checkBuildPropertiesWithReason();
        if (strCheckBuildPropertiesWithReason != null) {
            arrayList.add(strCheckBuildPropertiesWithReason);
        }
        String strCheckCommonEmulatorFilesWithReason = checkCommonEmulatorFilesWithReason();
        if (strCheckCommonEmulatorFilesWithReason != null) {
            arrayList.add(strCheckCommonEmulatorFilesWithReason);
        }
        String strCheckVendorSpecificFilesWithReason = checkVendorSpecificFilesWithReason();
        if (strCheckVendorSpecificFilesWithReason != null) {
            arrayList.add(strCheckVendorSpecificFilesWithReason);
        }
        String strCheckQemuDriversWithReason = checkQemuDriversWithReason();
        if (strCheckQemuDriversWithReason != null) {
            arrayList.add(strCheckQemuDriversWithReason);
        }
        String strCheckKernelQemuPropertyWithReason = checkKernelQemuPropertyWithReason();
        if (strCheckKernelQemuPropertyWithReason != null) {
            arrayList.add(strCheckKernelQemuPropertyWithReason);
        }
        String strCheckVirtualNetworkInterfaceWithReason = checkVirtualNetworkInterfaceWithReason();
        if (strCheckVirtualNetworkInterfaceWithReason != null) {
            arrayList.add(strCheckVirtualNetworkInterfaceWithReason);
        }
        String strCheckCpuInfoWithReason = checkCpuInfoWithReason();
        if (strCheckCpuInfoWithReason != null) {
            arrayList.add(strCheckCpuInfoWithReason);
        }
        String strCheckProcessesWithReason = checkProcessesWithReason();
        if (strCheckProcessesWithReason != null) {
            arrayList.add(strCheckProcessesWithReason);
        }
        String strCheckFingerprintConflictWithReason = checkFingerprintConflictWithReason();
        if (strCheckFingerprintConflictWithReason != null) {
            arrayList.add(strCheckFingerprintConflictWithReason);
        }
        String strCheckProcMapsWithReason = checkProcMapsWithReason();
        if (strCheckProcMapsWithReason != null) {
            arrayList.add(strCheckProcMapsWithReason);
        }
        String strCheckSystemPropertiesDeepWithReason = checkSystemPropertiesDeepWithReason();
        if (strCheckSystemPropertiesDeepWithReason != null) {
            arrayList.add(strCheckSystemPropertiesDeepWithReason);
        }
        if (context != null) {
            String strCheckTelephonyWithReason = checkTelephonyWithReason(context);
            if (strCheckTelephonyWithReason != null) {
                arrayList.add(strCheckTelephonyWithReason);
            }
            String strCheckSensorsWithReason = checkSensorsWithReason(context);
            if (strCheckSensorsWithReason != null) {
                arrayList.add(strCheckSensorsWithReason);
            }
            String strCheckSensorNamesWithReason = checkSensorNamesWithReason(context);
            if (strCheckSensorNamesWithReason != null) {
                arrayList.add(strCheckSensorNamesWithReason);
            }
            String strCheckServicesWithReason = checkServicesWithReason(context);
            if (strCheckServicesWithReason != null) {
                arrayList.add(strCheckServicesWithReason);
            }
        }
        return arrayList;
    }

    public static void showDetectionDialog(Activity activity) {
        List<String> rootReasons = getRootReasons();
        List<String> emulatorReasons = getEmulatorReasons(activity.getApplicationContext());
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(48, 24, 48, 24);
        TextView textView = new TextView(activity);
        textView.setText("📋 设备安全检测报告");
        textView.setTextSize(18.0f);
        textView.setTextColor(-13421773);
        textView.setPadding(0, 0, 0, 24);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = 12;
        if (!rootReasons.isEmpty()) {
            addGroupTitle(linearLayout, "🔴 Root 检测命中", -2937041);
            Iterator<String> it = rootReasons.iterator();
            while (it.hasNext()) {
                linearLayout.addView(createReasonItem(activity, it.next(), -2937041), layoutParams);
            }
        }
        if (!emulatorReasons.isEmpty()) {
            addGroupTitle(linearLayout, "🔴 模拟器检测命中", -2937041);
            Iterator<String> it2 = emulatorReasons.iterator();
            while (it2.hasNext()) {
                linearLayout.addView(createReasonItem(activity, it2.next(), -2937041), layoutParams);
            }
        }
        if (rootReasons.isEmpty() && emulatorReasons.isEmpty()) {
            addGroupTitle(linearLayout, "✅ 设备环境安全", -13070788);
            TextView textView2 = new TextView(activity);
            textView2.setText("未检测到 Root 或模拟器特征");
            textView2.setTextSize(14.0f);
            textView2.setTextColor(-10066330);
            textView2.setPadding(16, 8, 0, 0);
            linearLayout.addView(textView2);
        }
        ScrollView scrollView = new ScrollView(activity);
        scrollView.addView(linearLayout);
        scrollView.setFillViewport(true);
        new AlertDialog.Builder(activity, R.style.DetectionDialogTheme).setView(scrollView).setPositiveButton("我知道了", (DialogInterface.OnClickListener) null).show();
    }

    private static void addGroupTitle(LinearLayout container, String title, int color) {
        TextView textView = new TextView(container.getContext());
        textView.setText(title);
        textView.setTextSize(15.0f);
        textView.setTextColor(color);
        textView.setTypeface(null, 1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = 24;
        textView.setLayoutParams(layoutParams);
        container.addView(textView);
    }

    private static LinearLayout createReasonItem(Context context, String reason, int color) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        textView.setText("●");
        textView.setTextSize(14.0f);
        textView.setTextColor(color);
        textView.setPadding(0, 0, 16, 0);
        TextView textView2 = new TextView(context);
        textView2.setText(reason);
        textView2.setTextSize(14.0f);
        textView2.setTextColor(-11184811);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        return linearLayout;
    }

    private static String checkBuildTagsWithReason() {
        String str = Build.TAGS;
        if (str == null || !str.contains("test-keys")) {
            return null;
        }
        return "Build.TAGS 包含 test-keys";
    }

    private static String checkRootPathsWithReason() {
        for (String str : ROOT_PATHS) {
            if (new File(str).exists()) {
                return "发现 Root 路径: " + str;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035 A[PHI: r1
      0x0035: PHI (r1v2 java.lang.Process) = (r1v1 java.lang.Process), (r1v4 java.lang.Process) binds: [B:14:0x0033, B:10:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    private static String checkSuCommandWithReason() {
        Process processExec;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
            try {
                if (new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null) {
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    return "which su 返回结果";
                }
                if (processExec != null) {
                    processExec.destroy();
                }
                return null;
            } catch (Throwable unused) {
                if (processExec != null) {
                    processExec.destroy();
                }
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
    }

    private static String checkMagiskWithReason() {
        if (new File("/data/adb/magisk").exists()) {
            return "存在 Magisk 目录 /data/adb/magisk";
        }
        if (new File("/data/adb/modules").exists()) {
            return "存在 Magisk Modules 目录 /data/adb/modules";
        }
        return null;
    }

    private static String checkBuildPropertiesWithReason() {
        String[] strArr = {Build.PRODUCT, Build.MODEL, Build.MANUFACTURER, Build.BRAND, Build.DEVICE, Build.HARDWARE, Build.FINGERPRINT, Build.BOARD, Build.BOOTLOADER, Build.DISPLAY, Build.HOST};
        for (int i = 0; i < 11; i++) {
            String str = strArr[i];
            if (!TextUtils.isEmpty(str) && containsAnyIgnoreCase(str, EMULATOR_BUILD_KEYWORDS)) {
                return "Build 属性包含模拟器关键词: " + str;
            }
        }
        return null;
    }

    private static String checkCommonEmulatorFilesWithReason() {
        for (String str : COMMON_EMULATOR_FILES) {
            if (new File(str).exists()) {
                return "发现通用模拟器文件: " + str;
            }
        }
        return null;
    }

    private static String checkVendorSpecificFilesWithReason() {
        for (String[] strArr : VENDOR_FILES) {
            for (String str : strArr) {
                if (new File(str).exists()) {
                    return "发现厂商特有模拟器文件: " + str;
                }
            }
        }
        return null;
    }

    private static String checkQemuDriversWithReason() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("ls /dev/").getInputStream()));
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    return null;
                }
                if (line.contains("qemu") || line.contains("vbox") || line.contains("nox") || line.contains("mumu") || line.contains("memu")) {
                    break;
                }
            } while (!line.contains("bst"));
            return "发现模拟器驱动: /dev/" + line;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String checkKernelQemuPropertyWithReason() {
        try {
            String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.kernel.qemu");
            if (TextUtils.isEmpty(str) || !"1".equals(str)) {
                return null;
            }
            return "ro.kernel.qemu = 1";
        } catch (Exception unused) {
            return null;
        }
    }

    private static String checkVirtualNetworkInterfaceWithReason() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                String name = ((NetworkInterface) it.next()).getName();
                if (name != null && containsAnyIgnoreCase(name, VIRTUAL_NIC_KEYWORDS)) {
                    return "发现虚拟网卡: " + name;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String checkCpuInfoWithReason() {
        String line;
        String lowerCase;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            do {
                line = bufferedReader.readLine();
                if (line != null) {
                    lowerCase = line.toLowerCase();
                    if (lowerCase.contains("hypervisor") || lowerCase.contains("vbox")) {
                        break;
                    }
                } else {
                    bufferedReader.close();
                    return null;
                }
            } while (!lowerCase.contains("qemu"));
            bufferedReader.close();
            return "CPU 信息包含虚拟机特征: " + line.trim();
        } catch (Exception unused) {
            return null;
        }
    }

    private static String checkProcessesWithReason() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("ps").getInputStream()));
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    return null;
                }
                if (line.contains("vbox") || line.contains("qemu") || line.contains("nox") || line.contains("mumu")) {
                    break;
                }
            } while (!line.contains("ldplayer"));
            return "发现模拟器进程: " + line.trim();
        } catch (Exception unused) {
            return null;
        }
    }

    private static String checkFingerprintConflictWithReason() {
        String str = Build.FINGERPRINT;
        String str2 = Build.BRAND;
        String str3 = Build.HARDWARE;
        if (str == null) {
            return null;
        }
        if (containsAnyIgnoreCase(str, "sdk_gphone", "emulator", "vbox", "qemu") && !containsAnyIgnoreCase(str2, "vbox", "qemu", "sdk", "emulator", "generic", "unknown", FaceEnvironment.OS)) {
            return "指纹矛盾[规则1]: 指纹含模拟器关键词，品牌为正常品牌";
        }
        if (containsAnyIgnoreCase(str, "huawei", "samsung", "xiaomi", "oppo", "vivo", "oneplus", "google") && str3 != null && containsAnyIgnoreCase(str3, "qemu", "vbox", "goldfish", "ranchu")) {
            return "指纹矛盾[规则2]: 指纹含真机品牌，硬件为虚拟化";
        }
        return null;
    }

    private static String checkProcMapsWithReason() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (!line.contains("/data/") && !line.toLowerCase(Locale.US).contains("knox")) {
                        if ((line.contains("qemu") || line.contains("vbox") || line.contains("nox") || line.contains("mumu") || line.contains("ldplayer") || line.contains("ldprop") || line.contains("ldmount") || line.contains("libldvm.so") || line.contains("goldfish")) && !line.contains("libc_malloc_debug_qemu.so") && !line.contains("libdvm_qemu.so")) {
                            bufferedReader.close();
                            return "proc/self/maps 含虚拟化路径: " + line.trim();
                        }
                    }
                } else {
                    bufferedReader.close();
                    return null;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    private static String checkSystemPropertiesDeepWithReason() {
        String strSubstring;
        String strSubstring2;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop").getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (line.startsWith("[") && line.contains("]: [")) {
                        int iIndexOf = line.indexOf("]: [");
                        strSubstring2 = line.substring(1, iIndexOf);
                        int iLastIndexOf = line.lastIndexOf(93);
                        int i = iIndexOf + 4;
                        strSubstring = iLastIndexOf > i ? line.substring(i, iLastIndexOf) : null;
                    } else {
                        strSubstring = line;
                        strSubstring2 = strSubstring;
                    }
                    if (!containsAnyIgnoreCase(strSubstring2, "knox") && !containsAnyIgnoreCase(strSubstring2, "lgemu")) {
                        if (containsAnyIgnoreCase(strSubstring2, "vbox", "nox", "mumu", "ldplayer", "androVM", "genymotion", "ttVM")) {
                            bufferedReader.close();
                            return "getprop 高特异性属性: " + line.trim();
                        }
                        if (!strSubstring2.toLowerCase(Locale.US).contains("qemu")) {
                            continue;
                        } else {
                            if (strSubstring != null && !"0".equals(strSubstring.trim()) && !"false".equalsIgnoreCase(strSubstring.trim())) {
                                bufferedReader.close();
                                return "getprop qemu 属性非零/非false: " + line.trim();
                            }
                            if (strSubstring != null && containsAnyIgnoreCase(strSubstring, "qemu", "goldfish", "vbox")) {
                                bufferedReader.close();
                                return "getprop qemu 属性值含虚拟化关键词: " + line.trim();
                            }
                        }
                    }
                } else {
                    bufferedReader.close();
                    break;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static String checkTelephonyWithReason(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(IRTEvent.IRoomEvent.AppPlatform.APP_PHONE);
            if (telephonyManager == null) {
                return null;
            }
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            if (TextUtils.isEmpty(networkOperatorName) || !networkOperatorName.equalsIgnoreCase("Android")) {
                return null;
            }
            return "运营商名称为 Android";
        } catch (Exception unused) {
            return null;
        }
    }

    private static String checkSensorsWithReason(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService(g.aa);
        if (sensorManager == null || !sensorManager.getSensorList(-1).isEmpty()) {
            return null;
        }
        return "传感器列表为空";
    }

    private static String checkSensorNamesWithReason(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService(g.aa);
        if (sensorManager == null) {
            return null;
        }
        Iterator<Sensor> it = sensorManager.getSensorList(-1).iterator();
        while (it.hasNext()) {
            String name = it.next().getName();
            if (name != null && containsAnyIgnoreCase(name, SENSOR_KEYWORDS)) {
                return "传感器名称含模拟器关键词: " + name;
            }
        }
        return null;
    }

    private static String checkServicesWithReason(Context context) {
        try {
            Method method = Class.forName("android.os.ServiceManager").getMethod("getService", String.class);
            String[] strArr = {"ldplayer", "nox", "mumu", "memu", "qemu", "vbox"};
            for (int i = 0; i < 6; i++) {
                String str = strArr[i];
                if (method.invoke(null, str) != null) {
                    return "发现模拟器系统服务: " + str;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
