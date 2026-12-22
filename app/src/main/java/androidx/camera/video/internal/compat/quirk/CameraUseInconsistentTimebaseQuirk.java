package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CameraUseInconsistentTimebaseQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f3722a = new HashSet(Arrays.asList("samsungexynos7570", "samsungexynos7870", "qcom"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f3723b = new HashSet(Arrays.asList("sm4350", "sm6375", "sm7325"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f3724c = new HashSet(Arrays.asList("m2007j20cg", "m2007j20ct"));

    private static boolean a() {
        return f3724c.contains(Build.MODEL.toLowerCase());
    }

    public static boolean b() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && f3722a.contains(Build.HARDWARE.toLowerCase());
    }

    public static boolean c() {
        return d() || b() || a();
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 31 && f3723b.contains(Build.SOC_MODEL.toLowerCase());
    }
}
