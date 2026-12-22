package t;

import android.os.Build;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static volatile String f45808Suddo;

    public static String Suddo() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.MANUFACTURER);
        sb2.append("_");
        String str = Build.MODEL;
        sb2.append(str != null ? str.trim().replaceAll("\\s*", "") : "");
        return sb2.toString();
    }

    public static String Sudfor() {
        String strSuddo;
        if (f45808Suddo == null) {
            synchronized (h.class) {
                if (f45808Suddo == null) {
                    String string = a0.a.Suddo("TechSudMGPGlobal.sp").f82Suddo.getString("key_device_id", null);
                    if (string != null) {
                        f45808Suddo = string;
                        return f45808Suddo;
                    }
                    if (TextUtils.isEmpty(null)) {
                        strSuddo = Suddo(DbParams.GZIP_DATA_ENCRYPT, "");
                    } else {
                        String string2 = a0.a.Suddo("TechSudMGPGlobal.sp").f82Suddo.getString("key_device_id", null);
                        if (string2 == null) {
                            Suddo("2", null);
                            throw null;
                        }
                        f45808Suddo = string2;
                        strSuddo = f45808Suddo;
                    }
                    return strSuddo;
                }
            }
        }
        return f45808Suddo;
    }

    public static String Sudif() {
        return Build.VERSION.SDK_INT + "";
    }

    public static String Suddo(String str, String str2) {
        String str3;
        if (str2.equals("")) {
            str3 = str + UUID.randomUUID().toString().replace("-", "");
        } else {
            str3 = str + UUID.nameUUIDFromBytes(str2.getBytes()).toString().replace("-", "");
        }
        f45808Suddo = str3;
        a0.a.Suddo("TechSudMGPGlobal.sp").Suddo("key_device_id", f45808Suddo, false);
        return f45808Suddo;
    }
}
