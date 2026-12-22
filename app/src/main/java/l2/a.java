package l2;

import androidx.camera.core.impl.j0;
import androidx.camera.core.p2;
import androidx.camera.core.y;

/* JADX INFO: loaded from: classes.dex */
public class a implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32832a;

    public a(j0 j0Var) {
        this.f32832a = j0Var.isPreviewStabilizationSupported();
    }

    public static p2 from(y yVar) {
        return new a((j0) yVar);
    }

    @Override // androidx.camera.core.p2
    public boolean isStabilizationSupported() {
        return this.f32832a;
    }
}
