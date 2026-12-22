package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.j0;
import androidx.camera.video.w;

/* JADX INFO: loaded from: classes.dex */
public class VideoEncoderCrashQuirk implements VideoQualityQuirk {
    private static boolean a() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean b() {
        return a();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    public boolean isProblematicVideoQuality(j0 j0Var, w wVar) {
        return a() && j0Var.getLensFacing() == 0 && wVar == w.SD;
    }
}
