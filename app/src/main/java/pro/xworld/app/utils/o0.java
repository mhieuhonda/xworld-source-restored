package pro.xworld.app.utils;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
public class o0 {
    public static String a(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
        return (!TextUtils.isEmpty(string) || "9774d56d682e549c".equals(string)) ? string : UUID.randomUUID().toString();
    }

    public static String b(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        byte[] bArr = new byte[(int) randomAccessFile.length()];
        randomAccessFile.readFully(bArr);
        randomAccessFile.close();
        return new String(bArr);
    }

    public static void c(File file, String str) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(str.getBytes());
        fileOutputStream.close();
    }

    public static synchronized String id(Context context) {
        File file = new File(context.getFilesDir(), "INSTALLATION");
        try {
            if (file.exists()) {
                return b(file);
            }
            String strA = a(context);
            c(file, strA);
            return strA;
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public static synchronized String uuid(Context context) {
        File file = new File(context.getFilesDir(), "INSTALLATION_UUID");
        try {
            if (file.exists()) {
                return b(file);
            }
            String string = UUID.randomUUID().toString();
            c(file, string);
            return string;
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}
