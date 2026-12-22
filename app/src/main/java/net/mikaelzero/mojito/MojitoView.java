package net.mikaelzero.mojito;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.ChangeTransform;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import net.mikaelzero.mojito.interfaces.OnMojitoViewCallback;

/* JADX INFO: loaded from: classes7.dex */
public class MojitoView extends FrameLayout {
    public int A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f33506B;
    public int C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f33507D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f33508E;
    public int F;
    public kd.c G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f33509H;
    public boolean I;
    public boolean J;
    public jd.a K;
    public OnMojitoViewCallback L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f33510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f33511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f33512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f33516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f33517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f33518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f33519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f33520k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f33521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f33522m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33523n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33524o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f33525p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33526q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f33527r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f33528s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f33529t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f33530u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f33531v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f33532w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f33533x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f33534y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f33535z;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MojitoView.this.A(fFloatValue, r0.f33521l, MojitoView.this.f33526q, MojitoView.this.f33520k, MojitoView.this.f33529t, MojitoView.this.f33523n, MojitoView.this.f33527r, MojitoView.this.f33522m, MojitoView.this.f33528s);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MojitoView.this.H();
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MojitoView.this.x(((Float) valueAnimator.getAnimatedValue()).floatValue(), false);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MojitoView.this.I = false;
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MojitoView mojitoView = MojitoView.this;
            float f10 = mojitoView.f33532w;
            float f11 = mojitoView.f33521l;
            MojitoView mojitoView2 = MojitoView.this;
            float f12 = mojitoView2.f33531v;
            float f13 = mojitoView2.f33520k;
            MojitoView mojitoView3 = MojitoView.this;
            float f14 = mojitoView3.f33533x;
            float f15 = mojitoView3.f33523n;
            MojitoView mojitoView4 = MojitoView.this;
            mojitoView.A(fFloatValue, f10, f11, f12, f13, f14, f15, mojitoView4.f33534y, mojitoView4.f33522m);
        }
    }

    public class f implements Runnable {

        public class a extends kd.e {
            public a() {
            }

            @Override // kd.e, android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                if (MojitoView.this.L != null) {
                    MojitoView.this.L.onMojitoViewFinish();
                }
            }
        }

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) MojitoView.this.f33517h.getParent(), new TransitionSet().setDuration(Mojito.mojitoConfig().duration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).addListener((Transition.TransitionListener) new a()));
            MojitoView.this.K.beginBackToMin(true);
            MojitoView.this.f33517h.setTranslationX(0.0f);
            MojitoView.this.f33517h.setTranslationY(0.0f);
            MojitoView.this.G.setWidth(r0.f33523n);
            MojitoView.this.G.setHeight(r0.f33522m);
            MojitoView mojitoView = MojitoView.this;
            mojitoView.G.setMarginTop(mojitoView.f33521l);
            MojitoView mojitoView2 = MojitoView.this;
            mojitoView2.G.setMarginLeft(mojitoView2.f33520k);
            if (MojitoView.this.L != null) {
                MojitoView.this.L.onRelease(false, true);
            }
            MojitoView.this.v(true);
        }
    }

    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (MojitoView.this.L != null) {
                MojitoView.this.L.onMojitoViewFinish();
            }
        }
    }

    public class h implements ValueAnimator.AnimatorUpdateListener {
        public h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MojitoView mojitoView = MojitoView.this;
            mojitoView.I = true;
            mojitoView.f33510a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MojitoView mojitoView2 = MojitoView.this;
            mojitoView2.f33518i.setAlpha(mojitoView2.f33510a);
        }
    }

    public class i extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f33545a;

        public i(boolean z10) {
            this.f33545a = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MojitoView mojitoView = MojitoView.this;
            mojitoView.I = false;
            if (!this.f33545a || mojitoView.L == null) {
                return;
            }
            MojitoView.this.L.onMojitoViewFinish();
        }
    }

    public MojitoView(Context context) {
        this(context, null);
    }

    private void setViewPagerLocking(boolean z10) {
        OnMojitoViewCallback onMojitoViewCallback = this.L;
        if (onMojitoViewCallback != null) {
            onMojitoViewCallback.onLock(z10);
        }
    }

    public final void A(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        B(false, f10, f11, f12, f13, f14, f15, f16, f17, f18);
    }

    public final void B(boolean z10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        if (z10) {
            this.G.setWidth(f16);
            this.G.setHeight(f18);
            this.G.setMarginLeft((int) f14);
            this.G.setMarginTop((int) f12);
            return;
        }
        float f19 = (f14 - f13) * f10;
        float f20 = (f16 - f15) * f10;
        float f21 = (f18 - f17) * f10;
        this.G.setWidth(f15 + f20);
        this.G.setHeight(f17 + f21);
        this.G.setMarginLeft((int) (f13 + f19));
        this.G.setMarginTop((int) (f11 + (f10 * (f12 - f11))));
    }

    public final void C() {
        if (this.K.needReBuildSize()) {
            RectF displayRect = this.K.getDisplayRect();
            int i10 = (int) displayRect.left;
            this.C = i10;
            if (i10 < 0) {
                this.C = 0;
            }
            float f10 = displayRect.top;
            int i11 = (int) f10;
            this.f33507D = i11;
            if (i11 < 0) {
                this.f33507D = 0;
            }
            int i12 = (int) displayRect.right;
            this.f33508E = i12;
            int i13 = this.f33524o;
            if (i12 > i13) {
                this.f33508E = i13;
            }
            int i14 = (int) (displayRect.bottom - f10);
            this.F = i14;
            int i15 = this.f33525p;
            if (i14 > i15) {
                this.F = i15;
            }
        }
    }

    public final void D() {
        if (this.f33517h.getScaleX() != 1.0f) {
            this.f33517h.getGlobalVisibleRect(new Rect());
            RectF rectF = new RectF(0.0f, 0.0f, this.f33524o, this.f33525p);
            this.f33517h.getMatrix().mapRect(rectF);
            this.f33517h.setScaleX(1.0f);
            this.f33517h.setScaleY(1.0f);
            this.G.setWidth(rectF.right - rectF.left);
            this.G.setHeight(rectF.bottom - rectF.top);
            this.G.setMarginLeft((int) (r1.getMarginLeft() + rectF.left));
            this.G.setMarginTop((int) (r1.getMarginTop() + rectF.top));
        }
    }

    public final void E() {
        this.C = this.G.getMarginLeft();
        this.f33507D = this.G.getMarginTop();
        this.f33508E = this.G.getWidth();
        this.F = this.G.getHeight();
    }

    public final void F() {
        this.f33517h.getLocationOnScreen(new int[2]);
        this.f33529t = 0;
        int i10 = this.f33524o;
        int i11 = this.f33525p;
        float f10 = i10 / i11;
        int i12 = this.f33535z;
        int i13 = this.A;
        if (f10 < i12 / i13) {
            this.f33527r = i10;
            int i14 = (int) (i10 * (i13 / i12));
            this.f33528s = i14;
            this.f33526q = (i11 - i14) / 2;
        } else {
            this.f33528s = i11;
            int i15 = (int) (i11 * (i12 / i13));
            this.f33527r = i15;
            this.f33526q = 0;
            this.f33529t = (i10 - i15) / 2;
        }
        this.G.setWidth(this.f33523n);
        this.G.setHeight(this.f33522m);
        this.G.setMarginLeft(this.f33520k);
        this.G.setMarginTop(this.f33521l);
    }

    public final void G() {
        float height = this.G.getHeight() / this.f33525p;
        int height2 = this.G.getHeight();
        int i10 = this.F;
        if (height2 != i10) {
            this.f33534y = (int) (i10 * height);
        } else {
            this.f33534y = this.G.getHeight();
        }
        int width = this.G.getWidth();
        int i11 = this.f33508E;
        if (width != i11) {
            this.f33533x = (int) (i11 * height);
        } else {
            this.f33533x = this.G.getWidth();
        }
        if (this.G.getMarginTop() != this.f33507D) {
            this.f33532w = this.G.getMarginTop() + ((int) (this.f33507D * height));
        } else {
            this.f33532w = this.G.getMarginTop();
        }
        if (this.G.getMarginLeft() != this.C) {
            this.f33531v = this.G.getMarginLeft() + ((int) (height * this.C));
        } else {
            this.f33531v = this.G.getMarginLeft();
        }
        this.G.setWidth(this.f33533x);
        this.G.setHeight(this.f33534y);
        this.G.setMarginTop((int) this.f33532w);
        this.G.setMarginLeft(this.f33531v);
    }

    public final void H() {
        this.I = false;
        E();
        w();
        this.K.loadAnimFinish();
        OnMojitoViewCallback onMojitoViewCallback = this.L;
        if (onMojitoViewCallback != null) {
            onMojitoViewCallback.showFinish(this, false);
        }
    }

    public void backToMin() {
        p(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y10 = (int) motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    boolean z10 = this.J;
                    if (z10 && this.f33514e != 0.0f) {
                        return true;
                    }
                    if (!this.I && !z10) {
                        float x10 = motionEvent.getX();
                        float y11 = motionEvent.getY();
                        this.f33515f = x10 - this.f33511b;
                        float f10 = y11 - this.f33512c;
                        this.f33514e = f10;
                        float fAbs = this.f33513d + Math.abs(f10);
                        this.f33513d = fAbs;
                        if (Math.abs(fAbs) >= this.f33506B || Math.abs(this.f33515f) < Math.abs(this.f33513d) || this.f33509H) {
                            if (this.K.dispatchTouchEvent(this.f33509H, false, this.f33514e < 0.0f, Math.abs(this.f33515f) > Math.abs(this.f33514e))) {
                                setViewPagerLocking(false);
                            } else {
                                handleMove(y10);
                            }
                        } else {
                            this.f33513d = 0.0f;
                            y(this.f33517h, motionEvent);
                        }
                    }
                } else if (actionMasked == 3) {
                    t(true);
                } else if (actionMasked == 5) {
                    this.J = true;
                    setViewPagerLocking(true);
                } else if (actionMasked == 6) {
                    setViewPagerLocking(false);
                }
            } else if (!this.I) {
                this.J = false;
                if (this.K.dispatchTouchEvent(this.f33509H, true, this.f33514e > 0.0f, Math.abs(this.f33515f) > Math.abs(this.f33514e))) {
                    setViewPagerLocking(false);
                } else if (Math.abs(this.f33513d) < this.f33506B || (Math.abs(this.f33513d) > Math.abs(this.f33513d) && !this.f33509H)) {
                    y(this.f33517h, motionEvent);
                } else {
                    if (Math.abs(this.f33514e) > this.f33516g) {
                        p(true);
                    } else {
                        s();
                    }
                    this.f33509H = false;
                    this.f33513d = 0.0f;
                }
            }
        } else if (!this.J) {
            this.f33511b = motionEvent.getX();
            this.f33512c = motionEvent.getY();
            this.f33515f = 0.0f;
            this.f33514e = 0.0f;
            if (!y(this.f33517h, motionEvent)) {
                this.f33530u = y10;
                return true;
            }
        }
        this.f33530u = y10;
        return super.dispatchTouchEvent(motionEvent);
    }

    public void handleMove(int i10) {
        if (this.L != null) {
            this.L.onDrag(this, this.f33515f, Math.abs(this.f33514e));
        }
        this.f33509H = true;
        x(this.G.getMarginTop() + (i10 - this.f33530u), true);
    }

    public boolean isDrag() {
        return this.f33509H;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f33524o = kd.d.getScreenWidth(getContext());
        int screenHeight = Mojito.mojitoConfig().transparentNavigationBar() ? kd.d.getScreenHeight(getContext()) : kd.d.getAppScreenHeight(getContext());
        this.f33525p = screenHeight;
        this.f33516g = screenHeight * Mojito.mojitoConfig().maxTransYRatio();
        Log.e("MojitoView==>2", "screenWidth = " + this.f33524o + " screenHeight = " + this.f33525p + " MAX_TRANSLATE_Y = " + this.f33516g);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final void p(boolean z10) {
        if (this.I) {
            return;
        }
        if (this.f33523n == 0 || this.f33522m == 0) {
            r();
            return;
        }
        this.K.beginBackToMin(false);
        if (!z10 && this.K.useTransitionApi()) {
            q();
            return;
        }
        D();
        C();
        G();
        this.K.beginBackToMin(true);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new e());
        valueAnimatorOfFloat.setDuration(this.f33519j).start();
        OnMojitoViewCallback onMojitoViewCallback = this.L;
        if (onMojitoViewCallback != null) {
            onMojitoViewCallback.onRelease(false, true);
        }
        v(true);
    }

    public void putData(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f33535z = i14;
        this.A = i15;
        this.f33520k = i10;
        this.f33521l = i11;
        this.f33523n = i12;
        this.f33522m = i13;
    }

    public final void q() {
        this.f33517h.post(new f());
    }

    public final void r() {
        this.f33517h.animate().alpha(0.0f).setDuration(this.f33519j).setListener(new g()).start();
        this.f33518i.animate().alpha(0.0f).setDuration(this.f33519j).start();
        OnMojitoViewCallback onMojitoViewCallback = this.L;
        if (onMojitoViewCallback != null) {
            onMojitoViewCallback.onRelease(false, true);
        }
    }

    public void resetSize(int i10, int i11) {
        if (this.f33535z == i10 && this.A == i11) {
            return;
        }
        this.f33535z = i10;
        this.A = i11;
        F();
        u(true);
    }

    public final void s() {
        t(false);
    }

    public void setBackgroundAlpha(float f10) {
        this.f33510a = f10;
        this.f33518i.setAlpha(f10);
    }

    public void setContentLoader(jd.a aVar, String str, String str2) {
        this.K = aVar;
        aVar.init(getContext(), str, str2, this.L);
        this.f33517h.addView(this.K.providerView());
    }

    public void setOnMojitoViewCallback(OnMojitoViewCallback onMojitoViewCallback) {
        this.L = onMojitoViewCallback;
    }

    public void show(boolean z10) {
        float f10;
        if (z10) {
            f10 = 1.0f;
            this.f33510a = 1.0f;
        } else {
            f10 = 0.0f;
        }
        this.f33510a = f10;
        this.f33518i.setAlpha(f10);
        setVisibility(0);
        F();
        u(z10);
    }

    public void showWithoutView(int i10, int i11, boolean z10) {
        this.f33535z = i10;
        this.A = i11;
        this.f33520k = 0;
        this.f33521l = 0;
        this.f33523n = 0;
        this.f33522m = 0;
        setVisibility(0);
        F();
        z(this.f33526q, this.f33529t, this.f33527r, this.f33528s);
        if (z10) {
            this.f33510a = 1.0f;
            this.f33518i.setAlpha(1.0f);
        } else {
            this.f33510a = 0.0f;
            this.f33518i.setAlpha(0.0f);
            this.f33517h.setAlpha(0.0f);
            this.f33517h.animate().alpha(1.0f).setDuration(this.f33519j).start();
            this.f33518i.animate().alpha(1.0f).setDuration(this.f33519j).start();
        }
        H();
    }

    public final void t(boolean z10) {
        this.K.backToNormal();
        this.I = !z10;
        this.f33531v = this.G.getMarginLeft() - ((this.f33524o - this.f33527r) / 2);
        this.f33532w = this.G.getMarginTop();
        if (z10) {
            this.f33518i.setAlpha(1.0f);
            E();
            w();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.G.getMarginTop(), this.f33526q);
        valueAnimatorOfFloat.addUpdateListener(new c());
        valueAnimatorOfFloat.addListener(new d());
        valueAnimatorOfFloat.setDuration(this.f33519j).start();
        OnMojitoViewCallback onMojitoViewCallback = this.L;
        if (onMojitoViewCallback != null) {
            onMojitoViewCallback.onRelease(true, false);
        }
        v(false);
    }

    public final void u(boolean z10) {
        if (z10) {
            this.f33510a = 1.0f;
            this.f33518i.setAlpha(1.0f);
            z(this.f33526q, this.f33529t, this.f33527r, this.f33528s);
            H();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a());
        valueAnimatorOfFloat.addListener(new b());
        valueAnimatorOfFloat.setDuration(this.f33519j).start();
        v(false);
    }

    public final void v(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f33510a, z10 ? 0.0f : 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new h());
        valueAnimatorOfFloat.addListener(new i(z10));
        valueAnimatorOfFloat.setDuration(this.f33519j);
        valueAnimatorOfFloat.start();
    }

    public final void w() {
        int i10 = this.f33525p;
        this.f33528s = i10;
        this.f33527r = this.f33524o;
        this.f33526q = 0;
        this.G.setHeight(i10);
        this.G.setWidth(this.f33524o);
        this.G.setMarginTop(0);
        this.G.setMarginLeft(0);
    }

    public final void x(float f10, boolean z10) {
        float fAbs = Math.abs(this.f33514e);
        int i10 = this.f33525p;
        this.f33510a = 1.0f - (fAbs / i10);
        int i11 = (this.f33524o - this.f33527r) / 2;
        float f11 = (i10 - f10) / i10;
        if (f11 > 1.0f) {
            f11 = 1.0f - (f11 - 1.0f);
        }
        float f12 = this.f33515f;
        this.f33517h.setPivotX(this.f33511b);
        this.f33517h.setPivotY(this.f33512c);
        this.f33517h.setScaleX(f11);
        this.f33517h.setScaleY(f11);
        if (!z10) {
            int i12 = this.f33526q;
            f12 = ((f10 - i12) / (this.f33532w - i12)) * this.f33531v;
        }
        this.f33518i.setAlpha(this.f33510a);
        this.G.setMarginLeft(Math.round(f12 + i11));
        this.G.setMarginTop((int) f10);
        this.K.dragging(this.G.getWidth(), this.G.getHeight(), this.G.getWidth() / this.f33524o);
    }

    public final boolean y(View view, MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        return y10 >= ((float) i11) && y10 <= ((float) (view.getMeasuredHeight() + i11)) && x10 >= ((float) i10) && x10 <= ((float) (view.getMeasuredWidth() + i10));
    }

    public final void z(float f10, float f11, float f12, float f13) {
        B(true, 0.0f, 0.0f, f10, 0.0f, f11, 0.0f, f12, 0.0f, f13);
    }

    public MojitoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MojitoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f33510a = 0.0f;
        this.f33519j = Mojito.mojitoConfig().duration();
        this.f33531v = 0;
        this.f33532w = 0.0f;
        this.f33533x = 0;
        this.f33534y = 0;
        this.f33506B = ViewConfiguration.getTouchSlop();
        this.C = 0;
        this.f33507D = 0;
        this.f33508E = 0;
        this.F = 0;
        this.f33509H = false;
        this.I = false;
        this.J = false;
        this.f33524o = kd.d.getScreenWidth(context);
        int screenHeight = Mojito.mojitoConfig().transparentNavigationBar() ? kd.d.getScreenHeight(context) : kd.d.getAppScreenHeight(context);
        this.f33525p = screenHeight;
        this.f33516g = screenHeight * Mojito.mojitoConfig().maxTransYRatio();
        Log.e("MojitoView", "screenWidth = " + this.f33524o + " screenHeight = " + this.f33525p + " MAX_TRANSLATE_Y = " + this.f33516g);
        addView(LayoutInflater.from(getContext()).inflate(R$layout.layout_content, (ViewGroup) null), 0);
        this.f33517h = (FrameLayout) findViewById(R$id.contentLayout);
        View viewFindViewById = findViewById(R$id.backgroundView);
        this.f33518i = viewFindViewById;
        viewFindViewById.setAlpha(this.f33510a);
        this.G = new kd.c(this.f33517h);
    }
}
