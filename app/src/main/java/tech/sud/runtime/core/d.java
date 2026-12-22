package tech.sud.runtime.core;

import android.opengl.GLSurfaceView;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes8.dex */
class d implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f46460b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f46464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f46465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g f46466h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f46469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private tech.sud.runtime.component.e.d f46470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c f46471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final View f46472n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f46459a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f46461c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f46462d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f46463e = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f46467i = new AtomicBoolean();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f46468j = 16666666;

    public <GLViewC extends View & c> d(g gVar, GLViewC glviewc) {
        this.f46460b = false;
        this.f46464f = false;
        this.f46465g = glviewc.getContext().getApplicationContext().getResources().getDisplayMetrics().density;
        this.f46466h = gVar;
        GLViewC glviewc2 = glviewc;
        this.f46471m = glviewc2;
        this.f46472n = glviewc;
        glviewc2.setEGLContextClientVersion(2);
        glviewc.setFocusableInTouchMode(true);
        glviewc2.setEGLConfigChooser(8, 8, 8, 8, 16, 8);
        glviewc2.setEGLContextFactory(new GLSurfaceView.EGLContextFactory() { // from class: tech.sud.runtime.core.d.1
            @Override // android.opengl.GLSurfaceView.EGLContextFactory
            public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
                return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
            }

            @Override // android.opengl.GLSurfaceView.EGLContextFactory
            public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
                d.this.i();
                if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                    return;
                }
                tech.sud.runtime.component.h.f.e("SudNative", "GLView.eglDestroyContext failed");
            }
        });
        this.f46460b = false;
        this.f46464f = true;
        this.f46469k = System.nanoTime();
        glviewc2.setRenderer(this);
        glviewc2.setRenderMode(1);
    }

    private boolean f() {
        if (this.f46463e) {
            return true;
        }
        return this.f46466h.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.f46461c = true;
        if (this.f46463e) {
            return;
        }
        this.f46466h.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (!this.f46463e) {
            this.f46466h.g();
        }
        this.f46461c = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f46463e) {
            return;
        }
        this.f46463e = true;
        this.f46466h.h();
    }

    public boolean d() {
        boolean z10;
        synchronized (this.f46459a) {
            z10 = this.f46462d;
        }
        return z10;
    }

    public void e() {
        i();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        if (this.f46463e || this.f46461c) {
            return;
        }
        synchronized (this.f46459a) {
            if (!this.f46460b && !this.f46464f && !this.f46462d) {
                while (!this.f46467i.get()) {
                    synchronized (this.f46459a) {
                        if (!this.f46460b && !this.f46464f) {
                            boolean zF = f();
                            long jNanoTime = System.nanoTime() - this.f46469k;
                            long j10 = this.f46468j;
                            if (jNanoTime < j10) {
                                long j11 = j10 - jNanoTime;
                                if (j11 > 1000000) {
                                    try {
                                        synchronized (this.f46459a) {
                                            this.f46459a.wait(j11 / 1000000);
                                        }
                                    } catch (Exception e10) {
                                        e10.printStackTrace();
                                    }
                                }
                            }
                            this.f46469k = System.nanoTime();
                            if (zF) {
                                return;
                            }
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        a(i10, i11);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        synchronized (this.f46459a) {
            this.f46464f = false;
            this.f46459a.notify();
        }
    }

    public void a() {
        synchronized (this.f46459a) {
            this.f46462d = true;
            this.f46460b = true;
        }
        this.f46471m.queueEvent(new Runnable() { // from class: tech.sud.runtime.core.d.2
            @Override // java.lang.Runnable
            public void run() {
                d.this.i();
            }
        });
        synchronized (this.f46459a) {
            this.f46459a.notify();
        }
    }

    public void b() {
        this.f46471m.setRenderMode(1);
        this.f46471m.queueEvent(new Runnable() { // from class: tech.sud.runtime.core.d.3
            @Override // java.lang.Runnable
            public void run() {
                d.this.h();
            }
        });
        synchronized (this.f46459a) {
            this.f46460b = false;
            this.f46459a.notify();
        }
    }

    public void c() {
        synchronized (this.f46459a) {
            this.f46460b = true;
        }
        this.f46471m.setRenderMode(0);
        this.f46471m.queueEvent(new Runnable() { // from class: tech.sud.runtime.core.d.4
            @Override // java.lang.Runnable
            public void run() {
                d.this.g();
            }
        });
        synchronized (this.f46459a) {
            this.f46459a.notify();
        }
    }

    public void b(boolean z10) {
        this.f46467i.set(z10);
        if (z10) {
            synchronized (this.f46459a) {
                this.f46459a.notify();
            }
        }
    }

    public void a(tech.sud.runtime.component.e.d dVar) {
        this.f46470l = dVar;
    }

    public void a(boolean z10) {
        synchronized (this.f46459a) {
            this.f46464f = z10;
        }
    }

    private void b(MotionEvent motionEvent) {
        float[] fArr;
        float[] fArr2;
        int[] iArr;
        int actionMasked = motionEvent.getActionMasked();
        int pointerCount = motionEvent.getPointerCount();
        if (pointerCount < 0) {
            return;
        }
        if (actionMasked == 0 || actionMasked == 1) {
            int actionIndex = motionEvent.getActionIndex();
            int[] iArr2 = {motionEvent.getPointerId(actionIndex)};
            fArr = new float[]{motionEvent.getX(actionIndex)};
            fArr2 = new float[]{motionEvent.getY(actionIndex)};
            iArr = iArr2;
        } else if (actionMasked == 2 || actionMasked == 3) {
            int[] iArr3 = new int[pointerCount];
            fArr = new float[pointerCount];
            fArr2 = new float[pointerCount];
            for (int i10 = 0; i10 < pointerCount; i10++) {
                iArr3[i10] = motionEvent.getPointerId(i10);
                fArr[i10] = motionEvent.getX(i10);
                fArr2[i10] = motionEvent.getY(i10);
            }
            iArr = iArr3;
        } else {
            if (actionMasked != 5 && actionMasked != 6) {
                return;
            }
            int actionIndex2 = motionEvent.getActionIndex();
            int[] iArr22 = {motionEvent.getPointerId(actionIndex2)};
            fArr = new float[]{motionEvent.getX(actionIndex2)};
            fArr2 = new float[]{motionEvent.getY(actionIndex2)};
            iArr = iArr22;
        }
        this.f46466h.a(actionMasked % 5, iArr, fArr, fArr2, motionEvent.getEventTime() / 1000.0d);
    }

    public void a(MotionEvent motionEvent) {
        b(motionEvent);
        tech.sud.runtime.component.e.d dVar = this.f46470l;
        if (dVar != null) {
            dVar.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003 A[PHI: r0
      0x0003: PHI (r0v5 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0001, B:6:0x0007] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 >= r0) goto L5
        L3:
            r5 = r0
            goto La
        L5:
            r0 = 60
            if (r5 <= r0) goto La
            goto L3
        La:
            double r0 = (double) r5
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = r2 / r0
            r0 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r2 = r2 * r0
            long r0 = (long) r2
            r4.f46468j = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tech.sud.runtime.core.d.a(int):void");
    }

    private void a(int i10, int i11) {
        if (this.f46463e) {
            return;
        }
        this.f46466h.a(i10, i11, tech.sud.runtime.component.c.h.a(this.f46472n.getContext()), this.f46465g);
    }
}
