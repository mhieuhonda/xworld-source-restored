package t;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final String f45807Suddo = "SudGIP ".concat(f.class.getSimpleName());

    /* JADX WARN: Finally extract failed */
    public static c.d Suddo(String str, String str2) throws Throwable {
        ZipFile zipFile;
        c.d dVar = new c.d();
        File file = new File(str);
        File file2 = new File(str2);
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(file);
            } catch (Throwable th2) {
                th = th2;
                zipFile = zipFile2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            if (!file2.exists()) {
                file2.mkdirs();
            }
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
            byte[] bArr = new byte[1024];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    h0.a.Suddo(zipFile);
                    return dVar;
                }
                String name = nextEntry.getName();
                if (!name.contains("__MACOSX")) {
                    if (nextEntry.isDirectory()) {
                        new File(file2, name).mkdirs();
                    } else {
                        InputStream inputStream = zipFile.getInputStream(nextEntry);
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(file2, name));
                        while (true) {
                            try {
                                int i10 = inputStream.read(bArr);
                                if (i10 < 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i10);
                            } catch (Throwable th3) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        }
                        fileOutputStream.flush();
                        inputStream.close();
                        fileOutputStream.close();
                    }
                }
                zipInputStream.closeEntry();
            }
        } catch (Exception e11) {
            e = e11;
            zipFile2 = zipFile;
            LogUtils.file("FileUtils", "unzip2 error:" + LogUtils.getErrorInfo(e));
            e.printStackTrace();
            dVar.f16343Suddo = -1;
            dVar.f16344Sudif = e.toString();
            h0.a.Suddo(zipFile2);
            return dVar;
        } catch (Throwable th5) {
            th = th5;
            h0.a.Suddo(zipFile);
            throw th;
        }
    }

    public static boolean Suddo(long j10, String str, String str2) {
        if (str != null && !str.isEmpty() && str2 != null && !str2.isEmpty() && 0 != j10) {
            File file = new File(str, str2);
            String absolutePath = file.getAbsolutePath();
            if (absolutePath == null ? false : new File(absolutePath).exists()) {
                long length = file.length();
                if (length != 0 && length == j10) {
                    return true;
                }
                LogUtils.file("FileUtils", "checkFileIsOk size error:" + str + "  fileName:" + str2 + "  size:" + j10 + "  fileSize:" + length);
                SudLogger.d(f45807Suddo, "checkFileIsOk size error:" + str + "  fileName:" + str2 + "  size:" + j10 + "  fileSize:" + length);
                return false;
            }
            LogUtils.file("FileUtils", "checkFileIsOk notExists path:" + str + "  fileName:" + str2 + "  size:" + j10);
            SudLogger.d(f45807Suddo, "checkFileIsOk notExists path:" + str + "  fileName:" + str2 + "  size:" + j10);
            return false;
        }
        LogUtils.file("FileUtils", "checkFileIsOk empty path:" + str + "  fileName:" + str2 + "  size:" + j10);
        SudLogger.d(f45807Suddo, "checkFileIsOk empty path:" + str + "  fileName:" + str2 + "  size:" + j10);
        return false;
    }
}
