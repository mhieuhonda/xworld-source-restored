package pro.xworld.app.utils;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* JADX INFO: loaded from: classes8.dex */
public abstract class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f41604a = {"huawei"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f41605b = {"vivo"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f41606c = {"xiaomi"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f41607d = {"oppo"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f41608e = {"leeco", "letv"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f41609f = {"360", "qiku"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f41610g = {"zte"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f41611h = {"oneplus"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f41612i = {"nubia"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f41613j = {"coolpad", "yulong"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f41614k = {"lg", "lge"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f41615l = {"google"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f41616m = {"samsung"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f41617n = {"meizu"};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f41618o = {"lenovo"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f41619p = {"smartisan", "deltainno"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f41620q = {"htc"};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f41621r = {"sony"};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String[] f41622s = {"gionee", "amigo"};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String[] f41623t = {"motorola"};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static a f41624u = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f41625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f41626b;

        public String getName() {
            return this.f41625a;
        }

        public String getVersion() {
            return this.f41626b;
        }

        public String toString() {
            return "RomInfo{name=" + this.f41625a + ", version=" + this.f41626b + "}";
        }
    }

    public static String a() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static String b() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static String c(String str) {
        String strD = !TextUtils.isEmpty(str) ? d(str) : "";
        if (TextUtils.isEmpty(strD) || strD.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    strD = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(strD) ? "unknown" : strD;
    }

    public static String d(String str) throws Throwable {
        String strF = f(str);
        if (!TextUtils.isEmpty(strF)) {
            return strF;
        }
        String strG = g(str);
        return (TextUtils.isEmpty(strG) && Build.VERSION.SDK_INT < 28) ? e(str) : strG;
    }

    public static String e(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static String f(String str) throws Throwable {
        BufferedReader bufferedReader;
        String line;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            } catch (IOException unused) {
                return "";
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            line = bufferedReader.readLine();
        } catch (IOException unused3) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 == null) {
                return "";
            }
            bufferedReader2.close();
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
        if (line != null) {
            try {
                bufferedReader.close();
            } catch (IOException unused5) {
            }
            return line;
        }
        bufferedReader.close();
        return "";
    }

    public static String g(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static a getRomInfo() {
        a aVar = f41624u;
        if (aVar != null) {
            return aVar;
        }
        f41624u = new a();
        String strA = a();
        String strB = b();
        String[] strArr = f41604a;
        if (h(strA, strB, strArr)) {
            f41624u.f41625a = strArr[0];
            String strC = c("ro.build.version.emui");
            String[] strArrSplit = strC.split("_");
            if (strArrSplit.length > 1) {
                f41624u.f41626b = strArrSplit[1];
            } else {
                f41624u.f41626b = strC;
            }
            return f41624u;
        }
        String[] strArr2 = f41605b;
        if (h(strA, strB, strArr2)) {
            f41624u.f41625a = strArr2[0];
            f41624u.f41626b = c("ro.vivo.os.build.display.id");
            return f41624u;
        }
        String[] strArr3 = f41606c;
        if (h(strA, strB, strArr3)) {
            f41624u.f41625a = strArr3[0];
            f41624u.f41626b = c("ro.build.version.incremental");
            return f41624u;
        }
        String[] strArr4 = f41607d;
        if (h(strA, strB, strArr4)) {
            f41624u.f41625a = strArr4[0];
            f41624u.f41626b = c("ro.build.version.opporom");
            return f41624u;
        }
        String[] strArr5 = f41608e;
        if (h(strA, strB, strArr5)) {
            f41624u.f41625a = strArr5[0];
            f41624u.f41626b = c("ro.letv.release.version");
            return f41624u;
        }
        String[] strArr6 = f41609f;
        if (h(strA, strB, strArr6)) {
            f41624u.f41625a = strArr6[0];
            f41624u.f41626b = c("ro.build.uiversion");
            return f41624u;
        }
        String[] strArr7 = f41610g;
        if (h(strA, strB, strArr7)) {
            f41624u.f41625a = strArr7[0];
            f41624u.f41626b = c("ro.build.MiFavor_version");
            return f41624u;
        }
        String[] strArr8 = f41611h;
        if (h(strA, strB, strArr8)) {
            f41624u.f41625a = strArr8[0];
            f41624u.f41626b = c("ro.rom.version");
            return f41624u;
        }
        String[] strArr9 = f41612i;
        if (h(strA, strB, strArr9)) {
            f41624u.f41625a = strArr9[0];
            f41624u.f41626b = c("ro.build.rom.id");
            return f41624u;
        }
        String[] strArr10 = f41613j;
        if (h(strA, strB, strArr10)) {
            f41624u.f41625a = strArr10[0];
        } else {
            String[] strArr11 = f41614k;
            if (h(strA, strB, strArr11)) {
                f41624u.f41625a = strArr11[0];
            } else {
                String[] strArr12 = f41615l;
                if (h(strA, strB, strArr12)) {
                    f41624u.f41625a = strArr12[0];
                } else {
                    String[] strArr13 = f41616m;
                    if (h(strA, strB, strArr13)) {
                        f41624u.f41625a = strArr13[0];
                    } else {
                        String[] strArr14 = f41617n;
                        if (h(strA, strB, strArr14)) {
                            f41624u.f41625a = strArr14[0];
                        } else {
                            String[] strArr15 = f41618o;
                            if (h(strA, strB, strArr15)) {
                                f41624u.f41625a = strArr15[0];
                            } else {
                                String[] strArr16 = f41619p;
                                if (h(strA, strB, strArr16)) {
                                    f41624u.f41625a = strArr16[0];
                                } else {
                                    String[] strArr17 = f41620q;
                                    if (h(strA, strB, strArr17)) {
                                        f41624u.f41625a = strArr17[0];
                                    } else {
                                        String[] strArr18 = f41621r;
                                        if (h(strA, strB, strArr18)) {
                                            f41624u.f41625a = strArr18[0];
                                        } else {
                                            String[] strArr19 = f41622s;
                                            if (h(strA, strB, strArr19)) {
                                                f41624u.f41625a = strArr19[0];
                                            } else {
                                                String[] strArr20 = f41623t;
                                                if (h(strA, strB, strArr20)) {
                                                    f41624u.f41625a = strArr20[0];
                                                } else {
                                                    f41624u.f41625a = strB;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        f41624u.f41626b = c("");
        return f41624u;
    }

    public static boolean h(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    public static boolean is360() {
        return f41609f[0].equals(getRomInfo().f41625a);
    }

    public static boolean isCoolpad() {
        return f41613j[0].equals(getRomInfo().f41625a);
    }

    public static boolean isGionee() {
        return f41622s[0].equals(getRomInfo().f41625a);
    }

    public static boolean isGoogle() {
        return f41615l[0].equals(getRomInfo().f41625a);
    }

    public static boolean isHtc() {
        return f41620q[0].equals(getRomInfo().f41625a);
    }

    public static boolean isHuawei() {
        return f41604a[0].equals(getRomInfo().f41625a);
    }

    public static boolean isLeeco() {
        return f41608e[0].equals(getRomInfo().f41625a);
    }

    public static boolean isLenovo() {
        return f41618o[0].equals(getRomInfo().f41625a);
    }

    public static boolean isLg() {
        return f41614k[0].equals(getRomInfo().f41625a);
    }

    public static boolean isMeizu() {
        return f41617n[0].equals(getRomInfo().f41625a);
    }

    public static boolean isMotorola() {
        return f41623t[0].equals(getRomInfo().f41625a);
    }

    public static boolean isNubia() {
        return f41612i[0].equals(getRomInfo().f41625a);
    }

    public static boolean isOneplus() {
        return f41611h[0].equals(getRomInfo().f41625a);
    }

    public static boolean isOppo() {
        return f41607d[0].equals(getRomInfo().f41625a);
    }

    public static boolean isSamsung() {
        return f41616m[0].equals(getRomInfo().f41625a);
    }

    public static boolean isSmartisan() {
        return f41619p[0].equals(getRomInfo().f41625a);
    }

    public static boolean isSony() {
        return f41621r[0].equals(getRomInfo().f41625a);
    }

    public static boolean isVivo() {
        return f41605b[0].equals(getRomInfo().f41625a);
    }

    public static boolean isXiaomi() {
        return f41606c[0].equals(getRomInfo().f41625a);
    }

    public static boolean isZte() {
        return f41610g[0].equals(getRomInfo().f41625a);
    }
}
