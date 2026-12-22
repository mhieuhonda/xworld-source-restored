package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ZslDisablerQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1876a = Arrays.asList("SM-F936", "SM-S901U", "SM-S908U", "SM-S908U1", "SM-F721U1", "SM-S928U1");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f1877b = Arrays.asList("MI 8");

    public static boolean a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean b() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && a(f1876a);
    }

    public static boolean c() {
        return "xiaomi".equalsIgnoreCase(Build.BRAND) && a(f1877b);
    }

    public static boolean d() {
        return b() || c();
    }
}
