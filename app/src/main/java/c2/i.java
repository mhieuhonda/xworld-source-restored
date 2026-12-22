package c2;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.core.e2;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.g3;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16389c;

    public i(g3 g3Var, g3 g3Var2) {
        this.f16387a = g3Var2.contains(TextureViewIsClosedQuirk.class);
        this.f16388b = g3Var.contains(PreviewOrientationIncorrectQuirk.class);
        this.f16389c = g3Var.contains(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public void onSessionEnd(List<DeferrableSurface> list) {
        if (!shouldForceClose() || list == null) {
            return;
        }
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        e2.d("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    public boolean shouldForceClose() {
        return this.f16387a || this.f16388b || this.f16389c;
    }
}
