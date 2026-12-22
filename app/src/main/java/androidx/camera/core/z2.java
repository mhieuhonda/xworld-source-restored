package androidx.camera.core;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class z2 extends u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u1 f3425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Rect f3426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3428g;

    public z2(z1 z1Var, u1 u1Var) {
        this(z1Var, null, u1Var);
    }

    @Override // androidx.camera.core.u0, androidx.camera.core.z1
    public Rect getCropRect() {
        synchronized (this.f3424c) {
            try {
                if (this.f3426e == null) {
                    return new Rect(0, 0, getWidth(), getHeight());
                }
                return new Rect(this.f3426e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.u0, androidx.camera.core.z1
    public int getHeight() {
        return this.f3428g;
    }

    @Override // androidx.camera.core.u0, androidx.camera.core.z1
    public u1 getImageInfo() {
        return this.f3425d;
    }

    @Override // androidx.camera.core.u0, androidx.camera.core.z1
    public int getWidth() {
        return this.f3427f;
    }

    @Override // androidx.camera.core.u0, androidx.camera.core.z1
    public void setCropRect(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f3424c) {
            this.f3426e = rect;
        }
    }

    @Override // androidx.camera.core.u0, androidx.camera.core.z1
    public /* bridge */ /* synthetic */ Bitmap toBitmap() {
        return y1.a(this);
    }

    public z2(z1 z1Var, Size size, u1 u1Var) {
        super(z1Var);
        this.f3424c = new Object();
        if (size == null) {
            this.f3427f = super.getWidth();
            this.f3428g = super.getHeight();
        } else {
            this.f3427f = size.getWidth();
            this.f3428g = size.getHeight();
        }
        this.f3425d = u1Var;
    }
}
