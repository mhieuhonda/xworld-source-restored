package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class InvalidVideoProfilesQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1865a = Arrays.asList("pixel 4", "pixel 4a", "pixel 4a (5g)", "pixel 4 xl", "pixel 5", "pixel 5a", "pixel 6", "pixel 6a", "pixel 6 pro", "pixel 7", "pixel 7 pro");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f1866b = Arrays.asList("cph2417", "cph2451");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f1867c = Arrays.asList("cph2437", "cph2525", "pht110");

    public static boolean a() {
        return Build.VERSION.SDK_INT == 33;
    }

    public static boolean b() {
        return c() && a();
    }

    public static boolean c() {
        return f1866b.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean d() {
        return e() && a();
    }

    public static boolean e() {
        return f1867c.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean f() {
        return m() || k();
    }

    public static boolean g() {
        return h() && f();
    }

    public static boolean h() {
        return f1865a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean i() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && m();
    }

    public static boolean j() {
        String str = Build.BRAND;
        if ("redmi".equalsIgnoreCase(str) || "xiaomi".equalsIgnoreCase(str)) {
            return l() || m();
        }
        return false;
    }

    public static boolean k() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("td1a");
    }

    public static boolean l() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tkq1");
    }

    public static boolean m() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a");
    }

    public static boolean n() {
        return i() || g() || j() || b() || d();
    }
}
