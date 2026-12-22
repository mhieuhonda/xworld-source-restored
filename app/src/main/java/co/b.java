package co;

import android.os.Build;
import android.text.TextUtils;
import c.d;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    public static void Suddo(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static d Suddo(String str, String str2) {
        FileChannel fileChannel;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileChannel fileChannel2;
        FileInputStream fileInputStream2;
        FileChannel fileChannel3;
        FileChannel channel;
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        d dVar = new d();
        dVar.f16343Suddo = 0;
        File file2 = new File(str2);
        if (file2.exists()) {
            return dVar;
        }
        File parentFile = file2.getParentFile();
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            dVar.f16343Suddo = -1;
            dVar.f16344Sudif = "Make dir failed";
            LogUtils.file("SudRuntimeUtils", "Make dir failed: " + parentFile.getAbsolutePath());
            return dVar;
        }
        File file3 = new File(str);
        if (!file3.exists()) {
            dVar.f16343Suddo = -10401;
            dVar.f16344Sudif = "File not exist";
            LogUtils.file("SudRuntimeUtils", "File not exist: " + str);
            return dVar;
        }
        FileChannel fileChannel4 = null;
        try {
            fileInputStream2 = new FileInputStream(file3);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel2 = fileInputStream2.getChannel();
                    try {
                        channel = fileOutputStream.getChannel();
                        try {
                            channel2.transferTo(0L, channel2.size(), channel);
                            Suddo(fileInputStream2);
                            Suddo(channel2);
                            Suddo(fileOutputStream);
                            Suddo(channel);
                            return dVar;
                        } catch (IOException e10) {
                            e = e10;
                            fileChannel4 = channel2;
                            fileInputStream = fileInputStream2;
                            fileChannel2 = fileChannel4;
                            fileChannel4 = channel;
                            try {
                                dVar.f16343Suddo = -10401;
                                dVar.f16344Sudif = e.toString();
                                LogUtils.file("SudRuntimeUtils", "File copy failed: " + str + " -> " + str2);
                                StringBuilder sb2 = new StringBuilder("copyIfNotExist error:");
                                sb2.append(LogUtils.getErrorInfo(e));
                                LogUtils.file("SudRuntimeUtils", sb2.toString());
                                e.printStackTrace();
                                Suddo(fileInputStream);
                                Suddo(fileChannel2);
                                Suddo(fileOutputStream);
                                Suddo(fileChannel4);
                                return dVar;
                            } catch (Throwable th2) {
                                th = th2;
                                fileChannel = fileChannel4;
                                fileChannel4 = fileChannel2;
                                FileChannel fileChannel5 = fileChannel4;
                                fileChannel4 = fileChannel;
                                fileChannel3 = fileChannel5;
                                fileInputStream2 = fileInputStream;
                                Suddo(fileInputStream2);
                                Suddo(fileChannel3);
                                Suddo(fileOutputStream);
                                Suddo(fileChannel4);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileChannel4 = channel2;
                            fileChannel3 = fileChannel4;
                            fileChannel4 = channel;
                            Suddo(fileInputStream2);
                            Suddo(fileChannel3);
                            Suddo(fileOutputStream);
                            Suddo(fileChannel4);
                            throw th;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        channel = null;
                    } catch (Throwable th4) {
                        th = th4;
                        channel = null;
                    }
                } catch (IOException e12) {
                    e = e12;
                    channel = null;
                } catch (Throwable th5) {
                    th = th5;
                    channel = null;
                }
            } catch (IOException e13) {
                e = e13;
                fileOutputStream = null;
                fileInputStream = fileInputStream2;
                fileChannel2 = null;
            } catch (Throwable th6) {
                th = th6;
                fileChannel3 = null;
                fileOutputStream = null;
            }
        } catch (IOException e14) {
            e = e14;
            fileOutputStream = null;
            fileChannel2 = null;
            fileInputStream = null;
        } catch (Throwable th7) {
            th = th7;
            fileChannel = null;
            fileOutputStream = null;
            fileInputStream = null;
            FileChannel fileChannel52 = fileChannel4;
            fileChannel4 = fileChannel;
            fileChannel3 = fileChannel52;
            fileInputStream2 = fileInputStream;
            Suddo(fileInputStream2);
            Suddo(fileChannel3);
            Suddo(fileOutputStream);
            Suddo(fileChannel4);
            throw th;
        }
    }

    public static String Suddo() {
        String str = Build.CPU_ABI;
        if (str != null && (str.equals("armeabi-v7a") || str.equals("arm64-v8a") || str.equals("x86") || str.equals("x86_64"))) {
            return str;
        }
        String str2 = Build.CPU_ABI2;
        return (str2 == null || !(str2.equals("armeabi-v7a") || str2.equals("arm64-v8a") || str2.equals("x86") || str2.equals("x86_64"))) ? "arm64-v8a" : str2;
    }

    public static void Suddo(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2 != null) {
                String name = file2.getName();
                if (!TextUtils.isEmpty(name) && !name.endsWith(".prof") && (!file2.isDirectory() || !name.endsWith("oat"))) {
                    if (file2.isDirectory()) {
                        Suddo(file2);
                    } else {
                        LogUtils.file("SudRuntimeUtils", "setCoreFileReadOnly:" + file2.setReadOnly());
                    }
                }
            }
        }
    }
}
