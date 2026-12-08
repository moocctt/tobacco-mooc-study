package cn.com.infosec.mobile.android.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.gensee.routine.IRTEvent;
import java.io.File;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class Util {
    private static String CACHED_DEVICE_IDENTIFIER = "CACHED_DEVICE_IDENTIFIER";

    public static boolean deleteFolder(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                deleteFolder(file2);
            }
        }
        return file.delete();
    }

    public static String getAuthToken() {
        return genTimeOTP("2017infosecAND".getBytes(), System.currentTimeMillis() / 60000, null, 8);
    }

    public static String getIdentifier(Context context) {
        return "ABCDEFGH01234567";
    }

    public static String getNetWorkType(Context context) {
        NetworkInfo.State state;
        NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1);
        if (networkInfo != null && (state = networkInfo.getState()) != null && (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
            return "NETWORK_WIFI";
        }
        switch (((TelephonyManager) context.getSystemService(IRTEvent.IRoomEvent.AppPlatform.APP_PHONE)).getNetworkType()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "NETWORK_2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "NETWORK_3G";
            case 13:
                return "NETWORK_4G";
            default:
                return "NETWORK_MOBILE";
        }
    }

    public static String genTimeOTP(byte[] bArr, long j, byte[] bArr2, int i) {
        byte[] bArr3 = new byte[8];
        for (int i2 = 7; i2 >= 0; i2--) {
            bArr3[i2] = (byte) (255 & j);
            j >>= 8;
        }
        String strByte2Hex = Hex.byte2Hex(bArr3);
        while (strByte2Hex.length() < 16) {
            strByte2Hex = "0" + strByte2Hex;
        }
        String strByte2Hex2 = Hex.byte2Hex(bArr);
        String str = strByte2Hex + (bArr2 != null ? Hex.byte2Hex(bArr2) : "");
        while (str.length() < 32) {
            str = str + "0";
        }
        byte[] bArrHex2Byte = Hex.hex2Byte(strByte2Hex2 + str);
        SM3Digest sM3Digest = new SM3Digest();
        sM3Digest.update(bArrHex2Byte);
        byte[] bArr4 = new byte[32];
        sM3Digest.digest(bArr4);
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i3 = 0; i3 < 8; i3++) {
            byte[] bArr5 = new byte[4];
            System.arraycopy(bArr4, i3 * 4, bArr5, 0, 4);
            bigIntegerAdd = bigIntegerAdd.add(new BigInteger(1, bArr5));
        }
        String strValueOf = String.valueOf(bigIntegerAdd.mod(BigInteger.valueOf(2L).pow(32)).mod(BigInteger.valueOf(10L).pow(i)).intValue());
        while (strValueOf.length() < i) {
            strValueOf = "0" + strValueOf;
        }
        return strValueOf;
    }
}
