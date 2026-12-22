package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class LargeJpegImageQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f3057a = new HashSet(Arrays.asList("SM-A520F", "SM-A520L", "SM-A520K", "SM-A520S", "SM-A520X", "SM-A520W", "SM-A525F", "SM-A525M", "SM-A705F", "SM-A705FN", "SM-A705GM", "SM-A705MN", "SM-A7050", "SM-A705W", "SM-A705YN", "SM-A705U", "SM-A715F", "SM-A715F/DS", "SM-A715F/DSM", "SM-A715F/DSN", "SM-A715W", "SM-A715X", "SM-A725F", "SM-A725M", "SM-M515F", "SM-M515F/DSN", "SM-G930T", "SM-G930V", "SM-S901B", "SM-S901B/DS", "SM-S906B"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f3058b = new HashSet(Arrays.asList("V2244A", "V2045", "V2046"));

    public static boolean a() {
        return "Samsung".equalsIgnoreCase(Build.BRAND);
    }

    private static boolean b() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f3057a.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    public static boolean c() {
        return "Vivo".equalsIgnoreCase(Build.BRAND) && f3058b.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    public static boolean d() {
        return a() || c();
    }

    public boolean shouldCheckInvalidJpegData(byte[] bArr) {
        return b() || c() || bArr.length > 10000000;
    }
}
