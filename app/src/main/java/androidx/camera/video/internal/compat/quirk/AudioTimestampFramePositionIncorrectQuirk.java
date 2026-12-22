package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class AudioTimestampFramePositionIncorrectQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f3721a = Arrays.asList("cph1920", "cph1923", "cph2015", "cph2083");

    private static boolean a() {
        return "oppo".equalsIgnoreCase(Build.BRAND) && f3721a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean b() {
        return "lge".equalsIgnoreCase(Build.BRAND) && "lg-m250".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean c() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean d() {
        return "realme".equalsIgnoreCase(Build.BRAND) && "rmx1941".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean e() {
        return "Xiaomi".equalsIgnoreCase(Build.BRAND) && "Redmi 6A".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean f() {
        return "vivo".equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean g() {
        return "vivo".equalsIgnoreCase(Build.BRAND) && "VIVO Y17".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean h() {
        return a() || b() || c() || d() || e() || f() || g();
    }
}
