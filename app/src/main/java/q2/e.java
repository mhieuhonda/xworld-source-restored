package q2;

import androidx.camera.core.impl.g3;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static boolean a(SurfaceProcessingQuirk surfaceProcessingQuirk) {
        return true;
    }

    public static boolean b(g3 g3Var) {
        Iterator it = g3Var.getAll(SurfaceProcessingQuirk.class).iterator();
        while (it.hasNext()) {
            if (((SurfaceProcessingQuirk) it.next()).workaroundBySurfaceProcessing()) {
                return true;
            }
        }
        return false;
    }
}
