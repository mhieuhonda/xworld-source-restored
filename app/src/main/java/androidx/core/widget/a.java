package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.core.view.q1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements View.OnTouchListener {
    public static final int EDGE_TYPE_INSIDE = 0;
    public static final int EDGE_TYPE_INSIDE_EXTEND = 1;
    public static final int EDGE_TYPE_OUTSIDE = 2;
    public static final float NO_MAX = Float.MAX_VALUE;
    public static final float NO_MIN = 0.0f;
    public static final float RELATIVE_UNSPECIFIED = 0.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f12802r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f12805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f12806d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12810h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12819q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0187a f12803a = new C0187a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Interpolator f12804b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f12807e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f12808f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f12811i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f12812j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f12813k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    public static class C0187a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f12822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f12823d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f12829j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f12830k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f12824e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f12828i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f12825f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12826g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f12827h = 0;

        public final float a(long j10) {
            if (j10 < this.f12824e) {
                return 0.0f;
            }
            long j11 = this.f12828i;
            if (j11 < 0 || j10 < j11) {
                return a.c((j10 - r0) / this.f12820a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f12829j;
            return (1.0f - f10) + (f10 * a.c((j10 - j11) / this.f12830k, 0.0f, 1.0f));
        }

        public final float b(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void computeScrollDelta() {
            if (this.f12825f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fB = b(a(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f12825f;
            this.f12825f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fB;
            this.f12826g = (int) (this.f12822c * f10);
            this.f12827h = (int) (f10 * this.f12823d);
        }

        public int getDeltaX() {
            return this.f12826g;
        }

        public int getDeltaY() {
            return this.f12827h;
        }

        public int getHorizontalDirection() {
            float f10 = this.f12822c;
            return (int) (f10 / Math.abs(f10));
        }

        public int getVerticalDirection() {
            float f10 = this.f12823d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean isFinished() {
            return this.f12828i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f12828i + ((long) this.f12830k);
        }

        public void requestStop() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f12830k = a.d((int) (jCurrentAnimationTimeMillis - this.f12824e), 0, this.f12821b);
            this.f12829j = a(jCurrentAnimationTimeMillis);
            this.f12828i = jCurrentAnimationTimeMillis;
        }

        public void setRampDownDuration(int i10) {
            this.f12821b = i10;
        }

        public void setRampUpDuration(int i10) {
            this.f12820a = i10;
        }

        public void setTargetVelocity(float f10, float f11) {
            this.f12822c = f10;
            this.f12823d = f11;
        }

        public void start() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f12824e = jCurrentAnimationTimeMillis;
            this.f12828i = -1L;
            this.f12825f = jCurrentAnimationTimeMillis;
            this.f12829j = 0.5f;
            this.f12826g = 0;
            this.f12827h = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f12817o) {
                if (aVar.f12815m) {
                    aVar.f12815m = false;
                    aVar.f12803a.start();
                }
                C0187a c0187a = a.this.f12803a;
                if (c0187a.isFinished() || !a.this.h()) {
                    a.this.f12817o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f12816n) {
                    aVar2.f12816n = false;
                    aVar2.a();
                }
                c0187a.computeScrollDelta();
                a.this.scrollTargetBy(c0187a.getDeltaX(), c0187a.getDeltaY());
                q1.postOnAnimation(a.this.f12805c, this);
            }
        }
    }

    public a(@NonNull View view) {
        this.f12805c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        setMaximumVelocity(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        setMinimumVelocity(f12, f12);
        setEdgeType(1);
        setMaximumEdges(Float.MAX_VALUE, Float.MAX_VALUE);
        setRelativeEdges(0.2f, 0.2f);
        setRelativeVelocity(1.0f, 1.0f);
        setActivationDelay(f12802r);
        setRampUpDuration(500);
        setRampDownDuration(500);
    }

    public static float c(float f10, float f11, float f12) {
        return f10 > f12 ? f12 : f10 < f11 ? f11 : f10;
    }

    public static int d(int i10, int i11, int i12) {
        return i10 > i12 ? i12 : i10 < i11 ? i11 : i10;
    }

    public void a() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f12805c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final float b(int i10, float f10, float f11, float f12) {
        float f13 = f(this.f12807e[i10], f11, this.f12808f[i10], f10);
        if (f13 == 0.0f) {
            return 0.0f;
        }
        float f14 = this.f12811i[i10];
        float f15 = this.f12812j[i10];
        float f16 = this.f12813k[i10];
        float f17 = f14 * f12;
        return f13 > 0.0f ? c(f13 * f17, f15, f16) : -c((-f13) * f17, f15, f16);
    }

    public abstract boolean canTargetScrollHorizontally(int i10);

    public abstract boolean canTargetScrollVertically(int i10);

    public final float e(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f12809g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f12817o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    public final float f(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fC = c(f10 * f11, 0.0f, f12);
        float fE = e(f11 - f13, fC) - e(f13, fC);
        if (fE < 0.0f) {
            interpolation = -this.f12804b.getInterpolation(-fE);
        } else {
            if (fE <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f12804b.getInterpolation(fE);
        }
        return c(interpolation, -1.0f, 1.0f);
    }

    public final void g() {
        if (this.f12815m) {
            this.f12817o = false;
        } else {
            this.f12803a.requestStop();
        }
    }

    public boolean h() {
        C0187a c0187a = this.f12803a;
        int verticalDirection = c0187a.getVerticalDirection();
        int horizontalDirection = c0187a.getHorizontalDirection();
        if (verticalDirection == 0 || !canTargetScrollVertically(verticalDirection)) {
            return horizontalDirection != 0 && canTargetScrollHorizontally(horizontalDirection);
        }
        return true;
    }

    public final void i() {
        int i10;
        if (this.f12806d == null) {
            this.f12806d = new b();
        }
        this.f12817o = true;
        this.f12815m = true;
        if (this.f12814l || (i10 = this.f12810h) <= 0) {
            this.f12806d.run();
        } else {
            q1.postOnAnimationDelayed(this.f12805c, this.f12806d, i10);
        }
        this.f12814l = true;
    }

    public boolean isEnabled() {
        return this.f12818p;
    }

    public boolean isExclusive() {
        return this.f12819q;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f12818p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.g()
            goto L58
        L1a:
            r5.f12816n = r2
            r5.f12814l = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f12805c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.b(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f12805c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.b(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f12803a
            r7.setTargetVelocity(r0, r6)
            boolean r6 = r5.f12817o
            if (r6 != 0) goto L58
            boolean r6 = r5.h()
            if (r6 == 0) goto L58
            r5.i()
        L58:
            boolean r6 = r5.f12819q
            if (r6 == 0) goto L61
            boolean r6 = r5.f12817o
            if (r6 == 0) goto L61
            return r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public abstract void scrollTargetBy(int i10, int i11);

    @NonNull
    public a setActivationDelay(int i10) {
        this.f12810h = i10;
        return this;
    }

    @NonNull
    public a setEdgeType(int i10) {
        this.f12809g = i10;
        return this;
    }

    public a setEnabled(boolean z10) {
        if (this.f12818p && !z10) {
            g();
        }
        this.f12818p = z10;
        return this;
    }

    public a setExclusive(boolean z10) {
        this.f12819q = z10;
        return this;
    }

    @NonNull
    public a setMaximumEdges(float f10, float f11) {
        float[] fArr = this.f12808f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    @NonNull
    public a setMaximumVelocity(float f10, float f11) {
        float[] fArr = this.f12813k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    @NonNull
    public a setMinimumVelocity(float f10, float f11) {
        float[] fArr = this.f12812j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    @NonNull
    public a setRampDownDuration(int i10) {
        this.f12803a.setRampDownDuration(i10);
        return this;
    }

    @NonNull
    public a setRampUpDuration(int i10) {
        this.f12803a.setRampUpDuration(i10);
        return this;
    }

    @NonNull
    public a setRelativeEdges(float f10, float f11) {
        float[] fArr = this.f12807e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    @NonNull
    public a setRelativeVelocity(float f10, float f11) {
        float[] fArr = this.f12811i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }
}
