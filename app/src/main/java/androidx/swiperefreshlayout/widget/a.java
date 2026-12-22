package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.core.util.i;

/* JADX INFO: loaded from: classes3.dex */
public class a extends Drawable implements Animatable {
    public static final int DEFAULT = 1;
    public static final int LARGE = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Interpolator f15224g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Interpolator f15225h = new q5.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f15226i = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f15227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f15228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Resources f15229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Animator f15230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f15231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15232f;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.a$a, reason: collision with other inner class name */
    public class C0225a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f15233a;

        public C0225a(c cVar) {
            this.f15233a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.g(fFloatValue, this.f15233a);
            a.this.b(fFloatValue, this.f15233a, false);
            a.this.invalidateSelf();
        }
    }

    public class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f15235a;

        public b(c cVar) {
            this.f15235a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            a.this.b(1.0f, this.f15235a, true);
            this.f15235a.M();
            this.f15235a.v();
            a aVar = a.this;
            if (!aVar.f15232f) {
                aVar.f15231e += 1.0f;
                return;
            }
            aVar.f15232f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f15235a.I(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f15231e = 0.0f;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f15237a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Paint f15238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Paint f15239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Paint f15240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f15241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f15242f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f15243g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f15244h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f15245i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f15246j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f15247k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f15248l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f15249m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f15250n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Path f15251o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f15252p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f15253q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f15254r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f15255s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f15256t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f15257u;

        public c() {
            Paint paint = new Paint();
            this.f15238b = paint;
            Paint paint2 = new Paint();
            this.f15239c = paint2;
            Paint paint3 = new Paint();
            this.f15240d = paint3;
            this.f15241e = 0.0f;
            this.f15242f = 0.0f;
            this.f15243g = 0.0f;
            this.f15244h = 5.0f;
            this.f15252p = 1.0f;
            this.f15256t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public void A(int i10) {
            this.f15240d.setColor(i10);
        }

        public void B(float f10) {
            this.f15253q = f10;
        }

        public void C(int i10) {
            this.f15257u = i10;
        }

        public void D(ColorFilter colorFilter) {
            this.f15238b.setColorFilter(colorFilter);
        }

        public void E(int i10) {
            this.f15246j = i10;
            this.f15257u = this.f15245i[i10];
        }

        public void F(int[] iArr) {
            this.f15245i = iArr;
            E(0);
        }

        public void G(float f10) {
            this.f15242f = f10;
        }

        public void H(float f10) {
            this.f15243g = f10;
        }

        public void I(boolean z10) {
            if (this.f15250n != z10) {
                this.f15250n = z10;
            }
        }

        public void J(float f10) {
            this.f15241e = f10;
        }

        public void K(Paint.Cap cap) {
            this.f15238b.setStrokeCap(cap);
        }

        public void L(float f10) {
            this.f15244h = f10;
            this.f15238b.setStrokeWidth(f10);
        }

        public void M() {
            this.f15247k = this.f15241e;
            this.f15248l = this.f15242f;
            this.f15249m = this.f15243g;
        }

        public void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f15237a;
            float f10 = this.f15253q;
            float fMin = (this.f15244h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f15254r * this.f15252p) / 2.0f, this.f15244h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f15241e;
            float f12 = this.f15243g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f15242f + f12) * 360.0f) - f13;
            this.f15238b.setColor(this.f15257u);
            this.f15238b.setAlpha(this.f15256t);
            float f15 = this.f15244h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f15240d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f15238b);
            b(canvas, f13, f14, rectF);
        }

        public void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f15250n) {
                Path path = this.f15251o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f15251o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f15254r * this.f15252p) / 2.0f;
                this.f15251o.moveTo(0.0f, 0.0f);
                this.f15251o.lineTo(this.f15254r * this.f15252p, 0.0f);
                Path path3 = this.f15251o;
                float f13 = this.f15254r;
                float f14 = this.f15252p;
                path3.lineTo((f13 * f14) / 2.0f, this.f15255s * f14);
                this.f15251o.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.f15244h / 2.0f));
                this.f15251o.close();
                this.f15239c.setColor(this.f15257u);
                this.f15239c.setAlpha(this.f15256t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f15251o, this.f15239c);
                canvas.restore();
            }
        }

        public int c() {
            return this.f15256t;
        }

        public float d() {
            return this.f15255s;
        }

        public float e() {
            return this.f15252p;
        }

        public float f() {
            return this.f15254r;
        }

        public int g() {
            return this.f15240d.getColor();
        }

        public float h() {
            return this.f15253q;
        }

        public int[] i() {
            return this.f15245i;
        }

        public float j() {
            return this.f15242f;
        }

        public int k() {
            return this.f15245i[l()];
        }

        public int l() {
            return (this.f15246j + 1) % this.f15245i.length;
        }

        public float m() {
            return this.f15243g;
        }

        public boolean n() {
            return this.f15250n;
        }

        public float o() {
            return this.f15241e;
        }

        public int p() {
            return this.f15245i[this.f15246j];
        }

        public float q() {
            return this.f15248l;
        }

        public float r() {
            return this.f15249m;
        }

        public float s() {
            return this.f15247k;
        }

        public Paint.Cap t() {
            return this.f15238b.getStrokeCap();
        }

        public float u() {
            return this.f15244h;
        }

        public void v() {
            E(l());
        }

        public void w() {
            this.f15247k = 0.0f;
            this.f15248l = 0.0f;
            this.f15249m = 0.0f;
            J(0.0f);
            G(0.0f);
            H(0.0f);
        }

        public void x(int i10) {
            this.f15256t = i10;
        }

        public void y(float f10, float f11) {
            this.f15254r = (int) f10;
            this.f15255s = (int) f11;
        }

        public void z(float f10) {
            if (f10 != this.f15252p) {
                this.f15252p = f10;
            }
        }
    }

    public a(@NonNull Context context) {
        this.f15229c = ((Context) i.checkNotNull(context)).getResources();
        c cVar = new c();
        this.f15227a = cVar;
        cVar.F(f15226i);
        setStrokeWidth(2.5f);
        f();
    }

    public final void a(float f10, c cVar) {
        g(f10, cVar);
        float fFloor = (float) (Math.floor(cVar.r() / 0.8f) + 1.0d);
        cVar.J(cVar.s() + (((cVar.q() - 0.01f) - cVar.s()) * f10));
        cVar.G(cVar.q());
        cVar.H(cVar.r() + ((fFloor - cVar.r()) * f10));
    }

    public void b(float f10, c cVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f15232f) {
            a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fR = cVar.r();
            if (f10 < 0.5f) {
                interpolation = cVar.s();
                interpolation2 = (f15225h.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fS = cVar.s() + 0.79f;
                interpolation = fS - (((1.0f - f15225h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fS;
            }
            float f11 = fR + (0.20999998f * f10);
            float f12 = (f10 + this.f15231e) * 216.0f;
            cVar.J(interpolation);
            cVar.G(interpolation2);
            cVar.H(f11);
            d(f12);
        }
    }

    public final int c(float f10, int i10, int i11) {
        return ((((i10 >> 24) & 255) + ((int) ((((i11 >> 24) & 255) - r0) * f10))) << 24) | ((((i10 >> 16) & 255) + ((int) ((((i11 >> 16) & 255) - r1) * f10))) << 16) | ((((i10 >> 8) & 255) + ((int) ((((i11 >> 8) & 255) - r2) * f10))) << 8) | ((i10 & 255) + ((int) (f10 * ((i11 & 255) - r8))));
    }

    public final void d(float f10) {
        this.f15228b = f10;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f15228b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f15227a.a(canvas, bounds);
        canvas.restore();
    }

    public final void e(float f10, float f11, float f12, float f13) {
        c cVar = this.f15227a;
        float f14 = this.f15229c.getDisplayMetrics().density;
        cVar.L(f11 * f14);
        cVar.B(f10 * f14);
        cVar.E(0);
        cVar.y(f12 * f14, f13 * f14);
    }

    public final void f() {
        c cVar = this.f15227a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C0225a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f15224g);
        valueAnimatorOfFloat.addListener(new b(cVar));
        this.f15230d = valueAnimatorOfFloat;
    }

    public void g(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.C(c((f10 - 0.75f) / 0.25f, cVar.p(), cVar.k()));
        } else {
            cVar.C(cVar.p());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f15227a.c();
    }

    public boolean getArrowEnabled() {
        return this.f15227a.n();
    }

    public float getArrowHeight() {
        return this.f15227a.d();
    }

    public float getArrowScale() {
        return this.f15227a.e();
    }

    public float getArrowWidth() {
        return this.f15227a.f();
    }

    public int getBackgroundColor() {
        return this.f15227a.g();
    }

    public float getCenterRadius() {
        return this.f15227a.h();
    }

    @NonNull
    public int[] getColorSchemeColors() {
        return this.f15227a.i();
    }

    public float getEndTrim() {
        return this.f15227a.j();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getProgressRotation() {
        return this.f15227a.m();
    }

    public float getStartTrim() {
        return this.f15227a.o();
    }

    @NonNull
    public Paint.Cap getStrokeCap() {
        return this.f15227a.t();
    }

    public float getStrokeWidth() {
        return this.f15227a.u();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f15230d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f15227a.x(i10);
        invalidateSelf();
    }

    public void setArrowDimensions(float f10, float f11) {
        this.f15227a.y(f10, f11);
        invalidateSelf();
    }

    public void setArrowEnabled(boolean z10) {
        this.f15227a.I(z10);
        invalidateSelf();
    }

    public void setArrowScale(float f10) {
        this.f15227a.z(f10);
        invalidateSelf();
    }

    public void setBackgroundColor(int i10) {
        this.f15227a.A(i10);
        invalidateSelf();
    }

    public void setCenterRadius(float f10) {
        this.f15227a.B(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15227a.D(colorFilter);
        invalidateSelf();
    }

    public void setColorSchemeColors(@NonNull int... iArr) {
        this.f15227a.F(iArr);
        this.f15227a.E(0);
        invalidateSelf();
    }

    public void setProgressRotation(float f10) {
        this.f15227a.H(f10);
        invalidateSelf();
    }

    public void setStartEndTrim(float f10, float f11) {
        this.f15227a.J(f10);
        this.f15227a.G(f11);
        invalidateSelf();
    }

    public void setStrokeCap(@NonNull Paint.Cap cap) {
        this.f15227a.K(cap);
        invalidateSelf();
    }

    public void setStrokeWidth(float f10) {
        this.f15227a.L(f10);
        invalidateSelf();
    }

    public void setStyle(int i10) {
        if (i10 == 0) {
            e(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            e(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f15230d.cancel();
        this.f15227a.M();
        if (this.f15227a.j() != this.f15227a.o()) {
            this.f15232f = true;
            this.f15230d.setDuration(666L);
            this.f15230d.start();
        } else {
            this.f15227a.E(0);
            this.f15227a.w();
            this.f15230d.setDuration(1332L);
            this.f15230d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f15230d.cancel();
        d(0.0f);
        this.f15227a.I(false);
        this.f15227a.E(0);
        this.f15227a.w();
        invalidateSelf();
    }
}
