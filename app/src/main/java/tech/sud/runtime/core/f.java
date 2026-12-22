package tech.sud.runtime.core;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes8.dex */
class f extends tech.sud.runtime.component.c.d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f46478a;

    public f(g gVar, Context context) {
        super(context);
        setPreserveEGLContextOnPause(true);
        this.f46478a = new d(gVar, this);
    }

    @Override // tech.sud.runtime.core.c
    public d a() {
        return this.f46478a;
    }

    @Override // tech.sud.runtime.component.c.d
    public void b(SurfaceTexture surfaceTexture) {
        this.f46478a.a(true);
        this.f46478a.b(true);
        super.b(surfaceTexture);
        this.f46478a.b(false);
    }

    @Override // tech.sud.runtime.component.c.d, android.view.View
    public void onDetachedFromWindow() {
        this.f46478a.b(true);
        super.onDetachedFromWindow();
        this.f46478a.b(false);
    }

    @Override // tech.sud.runtime.component.c.d, tech.sud.runtime.core.c
    public void onPause() {
        if (this.f46478a.d()) {
            return;
        }
        super.onPause();
        this.f46478a.c();
    }

    @Override // tech.sud.runtime.component.c.d, tech.sud.runtime.core.c
    public void onResume() {
        if (this.f46478a.d()) {
            return;
        }
        super.onResume();
        this.f46478a.b();
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.f46478a.b(true);
        super.onSizeChanged(i10, i11, i12, i13);
        this.f46478a.b(false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f46478a.a(motionEvent);
        return true;
    }

    @Override // tech.sud.runtime.component.c.d
    public void a(SurfaceTexture surfaceTexture) {
        this.f46478a.a(false);
        super.a(surfaceTexture);
    }

    @Override // tech.sud.runtime.component.c.d
    public void b() {
        this.f46478a.e();
    }
}
