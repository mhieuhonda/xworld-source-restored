package k2;

import androidx.camera.core.ImageCaptureException;

/* JADX INFO: loaded from: classes.dex */
public class k implements androidx.camera.core.processing.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.processing.y f29894a;

    public k(androidx.camera.core.processing.y yVar) {
        this.f29894a = yVar;
    }

    @Override // androidx.camera.core.processing.b0
    public androidx.camera.core.processing.c0 apply(androidx.camera.core.processing.c0 c0Var) throws ImageCaptureException {
        this.f29894a.safeProcess(new androidx.camera.core.processing.v(new y0(c0Var), 1));
        throw null;
    }
}
