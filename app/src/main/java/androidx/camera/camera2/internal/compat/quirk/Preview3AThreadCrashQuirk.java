package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;

/* JADX INFO: loaded from: classes.dex */
public class Preview3AThreadCrashQuirk implements c3 {
    public static boolean a() {
        return "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE);
    }
}
