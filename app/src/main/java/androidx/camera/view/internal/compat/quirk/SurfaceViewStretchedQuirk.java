package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;

/* JADX INFO: loaded from: classes.dex */
public class SurfaceViewStretchedQuirk implements c3 {
    public static boolean a() {
        return "LENOVO".equalsIgnoreCase(Build.MANUFACTURER) && "Q706F".equalsIgnoreCase(Build.DEVICE);
    }

    public static boolean b() {
        return "OPPO".equalsIgnoreCase(Build.MANUFACTURER) && "OP4E75L1".equalsIgnoreCase(Build.DEVICE);
    }

    public static boolean c() {
        if (!"SAMSUNG".equalsIgnoreCase(Build.MANUFACTURER)) {
            return false;
        }
        String str = Build.DEVICE;
        return "F2Q".equalsIgnoreCase(str) || "Q2Q".equalsIgnoreCase(str);
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT < 33) {
            return c() || b() || a();
        }
        return false;
    }
}
