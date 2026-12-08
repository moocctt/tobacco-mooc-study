package com.ijm.dataencryption;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DETool {
    private static Context mContext;
    private static int attachCount = 0;
    private static int app_exist_FileObserver = 1;
    private static String enable_ohos_magic = "enable_ohos_magic_str";
    private static String loadFromAssets = "##loadFromAssets##";

    private static native boolean dowork(String str, int i, String str2, String str3, String str4, boolean z);

    public static synchronized Context getContext() {
        return mContext;
    }

    public static void loadDEso(Context context) {
        String fileName = "libijmDataEncryption.so";
        if (context == null) {
            return;
        }
        mContext = context;
        if (attachCount > 0) {
            return;
        }
        boolean is_ohos_device = enable_ohos_magic.equals("enable_ohos_magic_str") ? false : true;
        try {
            boolean is64BitMode = is64BitMode();
            String soPath = context.getFilesDir() + File.separator + "libijmDataEncryption.so";
            File soFile = new File(soPath);
            int cpuAbi = getRuntimeAbi();
            if (cpuAbi != 0) {
                if (is64BitMode) {
                    fileName = "libijmDataEncryption_x86_64.so";
                } else {
                    fileName = "libijmDataEncryption_x86.so";
                }
            } else if (is64BitMode) {
                fileName = "libijmDataEncryption_arm64.so";
            }
            attachCount++;
            if (loadFromAssets.isEmpty()) {
                String loadName = cpuAbi != 0 ? "ijmDataEncryption_x86" : "ijmDataEncryption";
                System.loadLibrary(loadName);
            } else {
                if (!soFile.getParentFile().exists()) {
                    soFile.getParentFile().mkdirs();
                }
                if (!soFile.exists()) {
                    copyFileFromAssets(context, soFile, fileName);
                } else {
                    long soFileCrc = g(soFile);
                    long assetCrc = asset_crc(context, fileName);
                    if (soFileCrc != assetCrc) {
                        soFile.delete();
                        copyFileFromAssets(context, soFile, fileName);
                    }
                }
                System.load(soPath);
            }
            dowork("qmFJh65QoklKoT9Vs7hFrSU=;" + context.getPackageName(), 1, "46FCD410B7609A19FC635DC4F181AC5B1FB4EF8846B47E4D6E6D8BFCA976DBC5", "0x4096", "0x16384", is_ohos_device);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static long asset_crc(Context context, String fileName) {
        CRC32 crc32 = new CRC32();
        InputStream inputStream = null;
        CheckedInputStream checkedinputstream = null;
        long crc = 0;
        try {
            try {
                inputStream = context.getAssets().open(fileName);
                checkedinputstream = new CheckedInputStream(inputStream, crc32);
                byte[] buffer = new byte[1024];
                while (checkedinputstream.read(buffer) != -1) {
                }
                crc = crc32.getValue();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e) {
                    }
                }
                checkedinputstream.close();
            } catch (IOException e2) {
            }
        } catch (Exception e3) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                }
            }
            if (checkedinputstream != null) {
                checkedinputstream.close();
            }
            return crc;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e5) {
                }
            }
            if (checkedinputstream != null) {
                try {
                    checkedinputstream.close();
                    throw th;
                } catch (IOException e6) {
                    throw th;
                }
            }
            throw th;
        }
        return crc;
    }

    private static long g(File file) {
        if (!file.exists()) {
            return 0L;
        }
        CRC32 crc32 = new CRC32();
        FileInputStream fileinputstream = null;
        CheckedInputStream checkedinputstream = null;
        long crc = 0;
        try {
            try {
                fileinputstream = new FileInputStream(file);
                checkedinputstream = new CheckedInputStream(fileinputstream, crc32);
                byte[] buffer = new byte[1024];
                while (checkedinputstream.read(buffer) != -1) {
                }
                crc = crc32.getValue();
                try {
                    fileinputstream.close();
                } catch (IOException e) {
                }
                checkedinputstream.close();
            } catch (IOException e2) {
            }
        } catch (Exception e3) {
            if (fileinputstream != null) {
                try {
                    fileinputstream.close();
                } catch (IOException e4) {
                }
            }
            if (checkedinputstream != null) {
                checkedinputstream.close();
            }
            return crc;
        } catch (Throwable th) {
            if (fileinputstream != null) {
                try {
                    fileinputstream.close();
                } catch (IOException e5) {
                }
            }
            if (checkedinputstream != null) {
                try {
                    checkedinputstream.close();
                    throw th;
                } catch (IOException e6) {
                    throw th;
                }
            }
            throw th;
        }
        return crc;
    }

    private static void copyFileFromAssets(Context context, File soFile, String fileName) {
        InputStream inputStream = null;
        FileOutputStream outStream = null;
        try {
            try {
                try {
                    inputStream = context.getAssets().open(fileName);
                    soFile.setReadable(true);
                    soFile.setWritable(true);
                    outStream = new FileOutputStream(soFile);
                    byte[] buffer = new byte[1024];
                    while (true) {
                        int len = inputStream.read(buffer);
                        if (len == -1) {
                            break;
                        } else {
                            outStream.write(buffer, 0, len);
                        }
                    }
                    outStream.flush();
                    if (soFile.canWrite()) {
                        soFile.setWritable(false);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                        }
                    }
                    outStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e3) {
                        }
                    }
                    if (outStream == null) {
                    } else {
                        outStream.close();
                    }
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                    }
                }
                if (outStream == null) {
                    throw th;
                }
                try {
                    outStream.close();
                    throw th;
                } catch (IOException e5) {
                    throw th;
                }
            }
        } catch (IOException e6) {
        }
    }

    private static int bytesToInt(byte[] bytes) {
        if (bytes.length != 4) {
            throw new IllegalArgumentException("字节数组的长度必须为4");
        }
        int value = ((bytes[0] & 255) << 24) | ((bytes[1] & 255) << 16) | ((bytes[2] & 255) << 8) | (bytes[3] & 255);
        return value;
    }

    private static int getRuntimeAbi() {
        FileInputStream fis = null;
        byte[] byteRead = new byte[20];
        int value = 0;
        try {
            try {
                fis = new FileInputStream("/proc/self/exe");
                fis.read(byteRead);
                value = bytesToInt(new byte[]{0, 0, byteRead[19], byteRead[18]});
                fis.close();
            } catch (Exception e) {
                if (fis != null) {
                    fis.close();
                }
                if (value != 3) {
                }
                return 1;
            } catch (Throwable th) {
                if (fis != null) {
                    try {
                        fis.close();
                    } catch (Exception e2) {
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
        }
        if (value != 3 || value == 6 || value == 7) {
            return 1;
        }
        if (value != 62) {
            return 0;
        }
        return 2;
    }

    private static boolean is64BitMode() {
        String s;
        BufferedReader bufferedReader = null;
        boolean result = false;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/maps")));
                do {
                    s = bufferedReader.readLine();
                    if (s != null) {
                        if (s.contains("/system/lib64/libart.so") || s.contains("/system/lib64/libartpalette-system") || s.contains("/system/lib64/libaoc.so")) {
                            break;
                        }
                    }
                    bufferedReader.close();
                    return result;
                } while (!s.contains("/system/bin/linker64"));
                result = true;
                bufferedReader.close();
            } catch (IOException e) {
            }
        } catch (Exception e2) {
            if (bufferedReader != null) {
                bufferedReader.close();
            }
        } catch (Throwable th) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e3) {
                }
            }
            throw th;
        }
        return result;
    }

    public static String getVersion() {
        return "4.3.4.25030901";
    }
}
