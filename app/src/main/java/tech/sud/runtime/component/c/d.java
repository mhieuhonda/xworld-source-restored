package tech.sud.runtime.component.c;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.view.TextureView;
import android.view.View;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;

/* JADX INFO: loaded from: classes8.dex */
public class d extends TextureView implements TextureView.SurfaceTextureListener, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f46146a = "d";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f46147c = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private tech.sud.runtime.component.d.a f46148b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference<d> f46149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f46150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private GLSurfaceView.Renderer f46151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f46152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private GLSurfaceView.EGLConfigChooser f46153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private GLSurfaceView.EGLContextFactory f46154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private GLSurfaceView.EGLWindowSurfaceFactory f46155j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private GLSurfaceView.GLWrapper f46156k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f46157l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f46158m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f46159n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<TextureView.SurfaceTextureListener> f46160o;

    public abstract class a implements GLSurfaceView.EGLConfigChooser {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int[] f46161a;

        public a(int[] iArr) {
            this.f46161a = a(iArr);
        }

        private int[] a(int[] iArr) {
            if (d.this.f46158m != 2 && d.this.f46158m != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i10 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            iArr2[i10] = 12352;
            if (d.this.f46158m == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        public abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f46161a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i10 = iArr[0];
            if (i10 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i10];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f46161a, eGLConfigArr, i10, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigA = a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigA != null) {
                return eGLConfigA;
            }
            throw new IllegalArgumentException("No config chosen");
        }
    }

    public class c implements GLSurfaceView.EGLContextFactory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f46172b;

        private c() {
            this.f46172b = 12440;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f46172b, d.this.f46158m, 12344};
            if (d.this.f46158m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            tech.sud.runtime.component.h.f.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
            StringBuilder sb2 = new StringBuilder("tid=");
            sb2.append(Thread.currentThread().getId());
            tech.sud.runtime.component.h.f.c("DefaultContextFactory", sb2.toString());
            e.a("eglDestroyContex", egl10.eglGetError());
        }
    }

    /* JADX INFO: renamed from: tech.sud.runtime.component.c.d$d, reason: collision with other inner class name */
    public static class C0680d implements GLSurfaceView.EGLWindowSurfaceFactory {
        private C0680d() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e10) {
                tech.sud.runtime.component.h.f.b(d.f46146a, "eglCreateWindowSurface", e10);
                return null;
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    public static class f extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f46180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f46181c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f46182d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f46183e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f46184f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f46185g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f46186h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f46187i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f46188j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f46189k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f46190l;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f46196r;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private e f46200v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private WeakReference<d> f46201w;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f46179a = "GLThread";

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private ArrayList<Runnable> f46197s = new ArrayList<>();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f46198t = true;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Runnable f46199u = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f46191m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f46192n = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f46194p = true;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f46193o = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f46195q = false;

        public f(WeakReference<d> weakReference) {
            this.f46201w = weakReference;
        }

        private void d() {
            if (this.f46188j) {
                this.f46188j = false;
                this.f46200v.e();
            }
        }

        private void e() {
            if (this.f46187i) {
                this.f46200v.f();
                this.f46187i = false;
                d.f46147c.b(this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:100:0x0163, code lost:
        
            r5 = tech.sud.runtime.component.c.d.f46147c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x0167, code lost:
        
            monitor-enter(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x0169, code lost:
        
            r20.f46189k = true;
            tech.sud.runtime.component.c.d.f46147c.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:104:0x0172, code lost:
        
            monitor-exit(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0173, code lost:
        
            r5 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:109:0x0178, code lost:
        
            r16 = tech.sud.runtime.component.c.d.f46147c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x017c, code lost:
        
            monitor-enter(r16);
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x017e, code lost:
        
            r20.f46189k = true;
            r20.f46185g = true;
            tech.sud.runtime.component.c.d.f46147c.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x0189, code lost:
        
            monitor-exit(r16);
         */
        /* JADX WARN: Code restructure failed: missing block: B:118:0x018e, code lost:
        
            if (r6 == false) goto L120;
         */
        /* JADX WARN: Code restructure failed: missing block: B:119:0x0190, code lost:
        
            r3 = (javax.microedition.khronos.opengles.GL10) r20.f46200v.c();
            r6 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x019a, code lost:
        
            if (r4 == false) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:121:0x019c, code lost:
        
            r0 = r20.f46201w.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:122:0x01a4, code lost:
        
            if (r0 == null) goto L124;
         */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x01a6, code lost:
        
            r0.f46151f.onSurfaceCreated(r3, r20.f46200v.f46176d);
         */
        /* JADX WARN: Code restructure failed: missing block: B:124:0x01b1, code lost:
        
            r4 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:125:0x01b2, code lost:
        
            if (r8 == false) goto L130;
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x01b4, code lost:
        
            r0 = r20.f46201w.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:127:0x01bc, code lost:
        
            if (r0 == null) goto L129;
         */
        /* JADX WARN: Code restructure failed: missing block: B:128:0x01be, code lost:
        
            r0.f46151f.onSurfaceChanged(r3, r12, r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:129:0x01c5, code lost:
        
            r8 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:130:0x01c6, code lost:
        
            r0 = r20.f46201w.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:131:0x01ce, code lost:
        
            if (r0 == null) goto L135;
         */
        /* JADX WARN: Code restructure failed: missing block: B:132:0x01d0, code lost:
        
            r0.f46151f.onDrawFrame(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:133:0x01d7, code lost:
        
            if (r15 == null) goto L135;
         */
        /* JADX WARN: Code restructure failed: missing block: B:134:0x01d9, code lost:
        
            r15.run();
            r15 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:135:0x01dd, code lost:
        
            r0 = r20.f46200v.d();
         */
        /* JADX WARN: Code restructure failed: missing block: B:136:0x01e5, code lost:
        
            if (r0 == 12288) goto L149;
         */
        /* JADX WARN: Code restructure failed: missing block: B:138:0x01e9, code lost:
        
            if (r0 == 12302) goto L148;
         */
        /* JADX WARN: Code restructure failed: missing block: B:139:0x01eb, code lost:
        
            r16 = r3;
            tech.sud.runtime.component.c.d.e.a("GLThread", "eglSwapBuffers", r0);
            r2 = tech.sud.runtime.component.c.d.f46147c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:140:0x01f8, code lost:
        
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:141:0x01f9, code lost:
        
            r0 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:142:0x01fa, code lost:
        
            r20.f46185g = true;
            tech.sud.runtime.component.c.d.f46147c.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:143:0x0203, code lost:
        
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:148:0x0208, code lost:
        
            r16 = r3;
            r0 = true;
            r7 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:149:0x020d, code lost:
        
            r16 = r3;
            r0 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:150:0x0210, code lost:
        
            if (r9 == false) goto L206;
         */
        /* JADX WARN: Code restructure failed: missing block: B:151:0x0212, code lost:
        
            r10 = r0;
            r3 = r16;
            r9 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:152:0x0219, code lost:
        
            r3 = r16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:158:0x02bb, code lost:
        
            r2 = tech.sud.runtime.component.c.d.f46147c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:159:0x02bf, code lost:
        
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:160:0x02c0, code lost:
        
            r0 = r20.f46201w.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:161:0x02c8, code lost:
        
            if (r0 == null) goto L165;
         */
        /* JADX WARN: Code restructure failed: missing block: B:162:0x02ca, code lost:
        
            r0.b();
         */
        /* JADX WARN: Code restructure failed: missing block: B:163:0x02ce, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:165:0x02d0, code lost:
        
            d();
            e();
         */
        /* JADX WARN: Code restructure failed: missing block: B:166:0x02d6, code lost:
        
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:167:0x02d7, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:169:0x02d9, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x014d, code lost:
        
            if (r14 == null) goto L97;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x014f, code lost:
        
            r14.run();
            r14 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x0159, code lost:
        
            if (r5 == false) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x0161, code lost:
        
            if (r20.f46200v.b() == false) goto L205;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void f() {
            /*
                Method dump skipped, instruction units count: 777
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: tech.sud.runtime.component.c.d.f.f():void");
        }

        private boolean g() {
            if (this.f46183e || !this.f46184f || this.f46185g || this.f46191m <= 0 || this.f46192n <= 0) {
                return false;
            }
            return this.f46194p || this.f46193o == 1;
        }

        public int b() {
            int i10;
            synchronized (d.f46147c) {
                i10 = this.f46193o;
            }
            return i10;
        }

        public void c() {
            synchronized (d.f46147c) {
                this.f46194p = true;
                d.f46147c.notifyAll();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            tech.sud.runtime.component.h.f.c("GLThread", "starting tid=" + getId());
            try {
                f();
            } catch (InterruptedException unused) {
            } finally {
                d.f46147c.a(this);
            }
        }

        public boolean a() {
            return this.f46187i && this.f46188j && g();
        }

        public void a(int i10) {
            if (i10 >= 0 && i10 <= 1) {
                synchronized (d.f46147c) {
                    this.f46193o = i10;
                    d.f46147c.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        public void b(tech.sud.runtime.component.d.a aVar) {
            synchronized (d.f46147c) {
                try {
                    tech.sud.runtime.component.h.f.c("GLThread", "surfaceDestroyed tid=" + getId());
                    boolean z10 = false;
                    this.f46184f = false;
                    d.f46147c.notifyAll();
                    while (!this.f46186h && !this.f46181c) {
                        if (z10) {
                            try {
                                d.f46147c.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        } else {
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            long millis = timeUnit.toMillis(System.nanoTime());
                            d.f46147c.wait(4000L);
                            if (timeUnit.toMillis(System.nanoTime()) - millis >= 4000) {
                                z10 = true;
                                tech.sud.runtime.component.h.f.c("GLThread", "surfaceDestroyed 触发了anr监控");
                                if (aVar != null) {
                                    aVar.a("onGameANRDetected", "");
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void d(tech.sud.runtime.component.d.a aVar) {
            synchronized (d.f46147c) {
                boolean z10 = false;
                try {
                    this.f46182d = false;
                    this.f46194p = true;
                    this.f46196r = false;
                    d.f46147c.notifyAll();
                    while (!this.f46181c && this.f46183e && !this.f46196r) {
                        if (z10) {
                            try {
                                d.f46147c.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        } else {
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            long millis = timeUnit.toMillis(System.nanoTime());
                            d.f46147c.wait(4000L);
                            if (timeUnit.toMillis(System.nanoTime()) - millis >= 4000) {
                                try {
                                    tech.sud.runtime.component.h.f.c("GLThread", "onResume 触发了anr监控");
                                    if (aVar != null) {
                                        aVar.a("onGameANRDetected", "");
                                    }
                                    z10 = true;
                                } catch (InterruptedException unused2) {
                                    z10 = true;
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void e(tech.sud.runtime.component.d.a aVar) {
            tech.sud.runtime.component.h.f.c("GLThread", "requestExitAndWait");
            synchronized (d.f46147c) {
                try {
                    this.f46180b = true;
                    d.f46147c.notifyAll();
                    boolean z10 = false;
                    while (!this.f46181c) {
                        if (z10) {
                            try {
                                d.f46147c.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        } else {
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            long millis = timeUnit.toMillis(System.nanoTime());
                            d.f46147c.wait(4000L);
                            if (timeUnit.toMillis(System.nanoTime()) - millis >= 4000) {
                                try {
                                    tech.sud.runtime.component.h.f.c("GLThread", "requestExitAndWait 触发了anr监控");
                                    if (aVar != null) {
                                        aVar.a("onGameANRDetected", "");
                                    }
                                    z10 = true;
                                } catch (InterruptedException unused2) {
                                    z10 = true;
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void c(tech.sud.runtime.component.d.a aVar) {
            synchronized (d.f46147c) {
                try {
                    this.f46182d = true;
                    d.f46147c.notifyAll();
                    boolean z10 = false;
                    while (!this.f46181c && !this.f46183e) {
                        if (z10) {
                            try {
                                d.f46147c.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        } else {
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            long millis = timeUnit.toMillis(System.nanoTime());
                            d.f46147c.wait(4000L);
                            if (timeUnit.toMillis(System.nanoTime()) - millis >= 4000) {
                                try {
                                    tech.sud.runtime.component.h.f.c("GLThread", "onPause 触发了anr监控");
                                    if (aVar != null) {
                                        aVar.a("onGameANRDetected", "");
                                    }
                                    z10 = true;
                                } catch (InterruptedException unused2) {
                                    z10 = true;
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void a(tech.sud.runtime.component.d.a aVar) {
            synchronized (d.f46147c) {
                try {
                    tech.sud.runtime.component.h.f.c("GLThread", "surfaceCreated tid=" + getId());
                    this.f46184f = true;
                    boolean z10 = false;
                    this.f46189k = false;
                    d.f46147c.notifyAll();
                    while (this.f46186h && !this.f46189k && !this.f46181c) {
                        if (z10) {
                            try {
                                d.f46147c.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        } else {
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            long millis = timeUnit.toMillis(System.nanoTime());
                            d.f46147c.wait(4000L);
                            if (timeUnit.toMillis(System.nanoTime()) - millis >= 4000) {
                                try {
                                    tech.sud.runtime.component.h.f.c("GLThread", "surfaceCreated 触发了anr监控");
                                    if (aVar != null) {
                                        aVar.a("onGameANRDetected", "");
                                    }
                                    z10 = true;
                                } catch (InterruptedException unused2) {
                                    z10 = true;
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void a(tech.sud.runtime.component.d.a aVar, int i10, int i11) {
            synchronized (d.f46147c) {
                try {
                    this.f46191m = i10;
                    this.f46192n = i11;
                    this.f46198t = true;
                    this.f46194p = true;
                    boolean z10 = false;
                    this.f46196r = false;
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    d.f46147c.notifyAll();
                    while (!this.f46181c && !this.f46183e && !this.f46196r && a()) {
                        if (z10) {
                            try {
                                d.f46147c.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        } else {
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            long millis = timeUnit.toMillis(System.nanoTime());
                            d.f46147c.wait(4000L);
                            if (timeUnit.toMillis(System.nanoTime()) - millis >= 4000) {
                                try {
                                    tech.sud.runtime.component.h.f.c("GLThread", "onWindowResize 触发了anr监控");
                                    if (aVar != null) {
                                        aVar.a("onGameANRDetected", "");
                                    }
                                    z10 = true;
                                } catch (InterruptedException unused2) {
                                    z10 = true;
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void a(Runnable runnable) {
            if (runnable != null) {
                synchronized (d.f46147c) {
                    this.f46197s.add(runnable);
                    d.f46147c.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static String f46202a = "GLThreadManager";

        private g() {
        }

        public synchronized void a(f fVar) {
            tech.sud.runtime.component.h.f.c(f46202a, "exiting tid=" + fVar.getId());
            fVar.f46181c = true;
            notifyAll();
        }

        public void b(f fVar) {
            notifyAll();
        }
    }

    public static class h extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StringBuilder f46203a = new StringBuilder();

        private void a() {
            if (this.f46203a.length() > 0) {
                tech.sud.runtime.component.h.f.a("GLTextureView", this.f46203a.toString());
                StringBuilder sb2 = this.f46203a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                char c10 = cArr[i10 + i12];
                if (c10 == '\n') {
                    a();
                } else {
                    this.f46203a.append(c10);
                }
            }
        }
    }

    public class i extends b {
        public i(boolean z10) {
            super(8, 8, 8, 0, z10 ? 16 : 0, 0);
        }
    }

    public d(Context context) {
        super(context);
        this.f46149d = new WeakReference<>(this);
        this.f46160o = new ArrayList();
        e();
    }

    public void a_() {
        this.f46150e.c();
    }

    public void b() {
    }

    public void finalize() throws Throwable {
        tech.sud.runtime.component.h.f.b(f46146a, "finalize");
        try {
            f fVar = this.f46150e;
            if (fVar != null) {
                fVar.e(this.f46148b);
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f46157l;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f46159n;
    }

    public int getRenderMode() {
        return this.f46150e.b();
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        tech.sud.runtime.component.h.f.b(f46146a, "onAttachedToWindow reattach =" + this.f46152g);
        if (this.f46152g && this.f46151f != null) {
            tech.sud.runtime.component.d.a aVar = this.f46148b;
            if (aVar != null) {
                aVar.a("GameViewOnAttachedToWindowReload", "");
                this.f46152g = false;
                return;
            }
            f fVar = this.f46150e;
            int iB = fVar != null ? fVar.b() : 1;
            f fVar2 = new f(this.f46149d);
            this.f46150e = fVar2;
            if (iB != 1) {
                fVar2.a(iB);
            }
            this.f46150e.start();
        }
        this.f46152g = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        tech.sud.runtime.component.h.f.b(f46146a, "onDetachedFromWindow");
        f fVar = this.f46150e;
        if (fVar != null) {
            fVar.e(this.f46148b);
        }
        this.f46152g = true;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        a(getSurfaceTexture(), 0, i12 - i10, i13 - i11);
    }

    public void onPause() {
        this.f46150e.c(this.f46148b);
    }

    public void onResume() {
        this.f46150e.d(this.f46148b);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        tech.sud.runtime.component.d.a aVar = this.f46148b;
        if (aVar != null) {
            aVar.a("GameViewOnSurfaceCreated", "");
        }
        a(surfaceTexture);
        a(surfaceTexture, 0, i10, i11);
        Iterator<TextureView.SurfaceTextureListener> it = this.f46160o.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceTextureAvailable(surfaceTexture, i10, i11);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        tech.sud.runtime.component.d.a aVar = this.f46148b;
        if (aVar != null) {
            aVar.a("GameViewOnSurfaceDestroyed", "");
        }
        b(surfaceTexture);
        Iterator<TextureView.SurfaceTextureListener> it = this.f46160o.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceTextureDestroyed(surfaceTexture);
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        a(surfaceTexture, 0, i10, i11);
        Iterator<TextureView.SurfaceTextureListener> it = this.f46160o.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceTextureSizeChanged(surfaceTexture, i10, i11);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        a_();
        Iterator<TextureView.SurfaceTextureListener> it = this.f46160o.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    public void queueEvent(Runnable runnable) {
        this.f46150e.a(runnable);
    }

    public void setDebugFlags(int i10) {
        this.f46157l = i10;
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        f();
        this.f46153h = eGLConfigChooser;
    }

    public void setEGLContextClientVersion(int i10) {
        f();
        this.f46158m = i10;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        f();
        this.f46154i = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        f();
        this.f46155j = eGLWindowSurfaceFactory;
    }

    public void setExternalInterface(tech.sud.runtime.component.d.a aVar) {
        this.f46148b = aVar;
    }

    public void setGLWrapper(GLSurfaceView.GLWrapper gLWrapper) {
        this.f46156k = gLWrapper;
    }

    public void setPreserveEGLContextOnPause(boolean z10) {
        this.f46159n = z10;
    }

    public void setRenderMode(int i10) {
        this.f46150e.a(i10);
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        f();
        if (this.f46153h == null) {
            this.f46153h = new i(true);
        }
        if (this.f46154i == null) {
            this.f46154i = new c();
        }
        if (this.f46155j == null) {
            this.f46155j = new C0680d();
        }
        this.f46151f = renderer;
        f fVar = new f(this.f46149d);
        this.f46150e = fVar;
        fVar.start();
    }

    private void e() {
        setSurfaceTextureListener(this);
    }

    private void f() {
        if (this.f46150e != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    public void a(SurfaceTexture surfaceTexture) {
        this.f46150e.a(this.f46148b);
    }

    public void a(SurfaceTexture surfaceTexture, int i10, int i11, int i12) {
        this.f46150e.a(this.f46148b, i11, i12);
    }

    public void b(SurfaceTexture surfaceTexture) {
        this.f46150e.b(this.f46148b);
    }

    public void setEGLConfigChooser(boolean z10) {
        setEGLConfigChooser(new i(z10));
    }

    public static String a(int i10) {
        switch (i10) {
            case 12288:
                return "EGL_SUCCESS";
            case 12289:
                return "EGL_NOT_INITIALIZED";
            case 12290:
                return "EGL_BAD_ACCESS";
            case 12291:
                return "EGL_BAD_ALLOC";
            case 12292:
                return "EGL_BAD_ATTRIBUTE";
            case 12293:
                return "EGL_BAD_CONFIG";
            case 12294:
                return "EGL_BAD_CONTEXT";
            case 12295:
                return "EGL_BAD_CURRENT_SURFACE";
            case 12296:
                return "EGL_BAD_DISPLAY";
            case 12297:
                return "EGL_BAD_MATCH";
            case 12298:
                return "EGL_BAD_NATIVE_PIXMAP";
            case 12299:
                return "EGL_BAD_NATIVE_WINDOW";
            case 12300:
                return "EGL_BAD_PARAMETER";
            case 12301:
                return "EGL_BAD_SURFACE";
            case 12302:
                return "EGL_CONTEXT_LOST";
            default:
                return b(i10);
        }
    }

    private static String b(int i10) {
        return "0x" + Integer.toHexString(i10);
    }

    public void setEGLConfigChooser(int i10, int i11, int i12, int i13, int i14, int i15) {
        setEGLConfigChooser(new b(i10, i11, i12, i13, i14, i15));
    }

    public class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f46163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f46164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f46165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f46166f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected int f46167g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected int f46168h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int[] f46170j;

        public b(int i10, int i11, int i12, int i13, int i14, int i15) {
            super(new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12344});
            this.f46170j = new int[1];
            this.f46163c = i10;
            this.f46164d = i11;
            this.f46165e = i12;
            this.f46166f = i13;
            this.f46167g = i14;
            this.f46168h = i15;
        }

        @Override // tech.sud.runtime.component.c.d.a
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            int i10 = 0;
            while (i10 < length) {
                EGLConfig eGLConfig = eGLConfigArr[i10];
                EGL10 egl102 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iA = a(egl102, eGLDisplay2, eGLConfig, 12325, 0);
                int iA2 = a(egl102, eGLDisplay2, eGLConfig, 12326, 0);
                if (iA >= this.f46167g && iA2 >= this.f46168h) {
                    int iA3 = a(egl102, eGLDisplay2, eGLConfig, 12324, 0);
                    int iA4 = a(egl102, eGLDisplay2, eGLConfig, 12323, 0);
                    int iA5 = a(egl102, eGLDisplay2, eGLConfig, 12322, 0);
                    int iA6 = a(egl102, eGLDisplay2, eGLConfig, 12321, 0);
                    if (iA3 == this.f46163c && iA4 == this.f46164d && iA5 == this.f46165e && iA6 == this.f46166f) {
                        return eGLConfig;
                    }
                }
                i10++;
                egl10 = egl102;
                eGLDisplay = eGLDisplay2;
            }
            return null;
        }

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, this.f46170j) ? this.f46170j[0] : i11;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        EGL10 f46173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        EGLDisplay f46174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        EGLSurface f46175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        EGLConfig f46176d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        EGLContext f46177e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<d> f46178f;

        public e(WeakReference<d> weakReference) {
            this.f46178f = weakReference;
        }

        private void g() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f46175c;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f46173a.eglMakeCurrent(this.f46174b, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            d dVar = this.f46178f.get();
            if (dVar != null) {
                dVar.f46155j.destroySurface(this.f46173a, this.f46174b, this.f46175c);
            }
            this.f46175c = null;
        }

        public void a() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f46173a = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f46174b = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.f46173a.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            d dVar = this.f46178f.get();
            if (dVar == null) {
                this.f46176d = null;
                this.f46177e = null;
            } else {
                this.f46176d = dVar.f46153h.chooseConfig(this.f46173a, this.f46174b);
                this.f46177e = dVar.f46154i.createContext(this.f46173a, this.f46174b, this.f46176d);
            }
            EGLContext eGLContext = this.f46177e;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f46177e = null;
                a("createContext");
            }
            this.f46175c = null;
        }

        public boolean b() {
            if (this.f46173a == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f46174b == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f46176d == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            g();
            d dVar = this.f46178f.get();
            if (dVar != null) {
                this.f46175c = dVar.f46155j.createWindowSurface(this.f46173a, this.f46174b, this.f46176d, dVar.getSurfaceTexture());
            } else {
                this.f46175c = null;
            }
            EGLSurface eGLSurface = this.f46175c;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f46173a.eglGetError() == 12299) {
                    tech.sud.runtime.component.h.f.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f46173a.eglMakeCurrent(this.f46174b, eGLSurface, eGLSurface, this.f46177e)) {
                return true;
            }
            a("EGLHelper", "eglMakeCurrent", this.f46173a.eglGetError());
            return false;
        }

        public GL c() {
            GL gl2 = this.f46177e.getGL();
            d dVar = this.f46178f.get();
            if (dVar == null) {
                return gl2;
            }
            if (dVar.f46156k != null) {
                gl2 = dVar.f46156k.wrap(gl2);
            }
            if ((dVar.f46157l & 3) != 0) {
                return GLDebugHelper.wrap(gl2, (dVar.f46157l & 1) == 0 ? 0 : 1, (dVar.f46157l & 2) != 0 ? new h() : null);
            }
            return gl2;
        }

        public int d() {
            if (this.f46173a.eglSwapBuffers(this.f46174b, this.f46175c)) {
                return 12288;
            }
            return this.f46173a.eglGetError();
        }

        public void e() {
            g();
        }

        public void f() {
            if (this.f46177e != null) {
                d dVar = this.f46178f.get();
                if (dVar != null) {
                    dVar.f46154i.destroyContext(this.f46173a, this.f46174b, this.f46177e);
                }
                this.f46177e = null;
            }
            EGLDisplay eGLDisplay = this.f46174b;
            if (eGLDisplay != null) {
                this.f46173a.eglTerminate(eGLDisplay);
                this.f46174b = null;
            }
        }

        public static String b(String str, int i10) {
            return str + " failed: " + d.a(i10);
        }

        private void a(String str) {
            a(str, this.f46173a.eglGetError());
        }

        public static void a(String str, int i10) {
            String strB = b(str, i10);
            tech.sud.runtime.component.h.f.e("EglHelper", "throwEglException tid=" + Thread.currentThread().getId() + " " + strB);
            throw new RuntimeException(strB);
        }

        public static void a(String str, String str2, int i10) {
            tech.sud.runtime.component.h.f.d(str, b(str2, i10));
        }
    }
}
