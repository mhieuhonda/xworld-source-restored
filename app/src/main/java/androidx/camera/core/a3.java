package androidx.camera.core;

import android.graphics.Bitmap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class a3 extends u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f2476c;

    public a3(z1 z1Var) {
        super(z1Var);
        this.f2476c = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.u0, androidx.camera.core.z1, java.lang.AutoCloseable
    public void close() {
        if (this.f2476c.getAndSet(true)) {
            return;
        }
        super.close();
    }

    @Override // androidx.camera.core.u0, androidx.camera.core.z1
    public /* bridge */ /* synthetic */ Bitmap toBitmap() {
        return y1.a(this);
    }
}
