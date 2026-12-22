package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import androidx.camera.core.p0;

/* JADX INFO: loaded from: classes.dex */
public class HdrRepeatingRequestFailureQuirk implements c3 {
    public static boolean a() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && "pa3q".equalsIgnoreCase(Build.DEVICE);
    }

    public static boolean b() {
        return a();
    }

    public boolean workaroundBySurfaceProcessing(p0 p0Var) {
        return a() && (p0Var != p0.SDR);
    }
}
