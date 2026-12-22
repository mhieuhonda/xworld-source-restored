package pro.xworld.app.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes8.dex */
public class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f41453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f41454b;

    public static boolean a(String str) throws Throwable {
        String str2 = f41453a;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strB = b("ro.miui.ui.version.name");
        f41454b = strB;
        if (TextUtils.isEmpty(strB)) {
            String strB2 = b("ro.build.version.emui");
            f41454b = strB2;
            if (TextUtils.isEmpty(strB2)) {
                String strB3 = b("ro.build.version.opporom");
                f41454b = strB3;
                if (TextUtils.isEmpty(strB3)) {
                    String strB4 = b("ro.vivo.os.version");
                    f41454b = strB4;
                    if (TextUtils.isEmpty(strB4)) {
                        String strB5 = b("ro.smartisan.version");
                        f41454b = strB5;
                        if (TextUtils.isEmpty(strB5)) {
                            String str3 = Build.DISPLAY;
                            f41454b = str3;
                            if (str3.toUpperCase().contains("FLYME")) {
                                f41453a = "FLYME";
                            } else {
                                f41454b = "unknown";
                                f41453a = Build.MANUFACTURER.toUpperCase();
                            }
                        } else {
                            f41453a = "SMARTISAN";
                        }
                    } else {
                        f41453a = "VIVO";
                    }
                } else {
                    f41453a = "OPPO";
                }
            } else {
                f41453a = "EMUI";
            }
        } else {
            f41453a = "MIUI";
        }
        return f41453a.equals(str);
    }

    public static String b(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                    return line;
                } catch (IOException e10) {
                    e10.printStackTrace();
                    return line;
                }
            } catch (IOException unused) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String getName() throws Throwable {
        if (f41453a == null) {
            a("");
        }
        return f41453a;
    }

    public static String getVersion() throws Throwable {
        if (f41454b == null) {
            a("");
        }
        return f41454b;
    }

    public static boolean is360() {
        return a("QIKU") || a("360");
    }

    public static boolean isEmui() {
        return a("EMUI");
    }

    public static boolean isFlyme() {
        return a("FLYME");
    }

    public static boolean isMiui() {
        return a("MIUI");
    }

    public static boolean isOppo() {
        return a("OPPO");
    }

    public static boolean isSmartisan() {
        return a("SMARTISAN");
    }

    public static boolean isVivo() {
        return a("VIVO");
    }
}
