package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.o0;
import androidx.core.view.p0;
import androidx.core.view.q0;
import androidx.core.view.q1;
import androidx.core.view.r0;
import androidx.core.view.s0;
import androidx.core.view.t0;
import androidx.core.view.u0;
import androidx.core.view.v0;
import androidx.core.widget.l;

/* JADX INFO: loaded from: classes3.dex */
public class SwipeRefreshLayout extends ViewGroup implements t0, s0, p0, o0, u0, q0 {
    public static final int DEFAULT = 1;
    public static final int DEFAULT_SLINGSHOT_DISTANCE = -1;
    public static final int LARGE = 0;
    public static final String N = "SwipeRefreshLayout";
    public static final int[] O = {R.attr.enabled};
    public androidx.swiperefreshlayout.widget.a A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Animation f15184B;
    public Animation C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Animation f15185D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Animation f15186E;
    public Animation F;
    public boolean G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f15187H;
    public boolean I;
    public boolean J;
    public Animation.AnimationListener K;
    public final Animation L;
    public final Animation M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f15188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f15189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f15192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f15193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f15194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r0 f15195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f15196i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f15197j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f15198k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15199l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15200m;
    protected int mFrom;
    protected int mOriginalOffsetTop;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f15201n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f15202o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f15203p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f15204q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f15205r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f15206s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f15207t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final DecelerateInterpolator f15208u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CircleImageView f15209v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f15210w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f15211x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f15212y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f15213z;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f15190c) {
                swipeRefreshLayout.j();
                return;
            }
            swipeRefreshLayout.A.setAlpha(255);
            SwipeRefreshLayout.this.A.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.G && (jVar = swipeRefreshLayout2.f15189b) != null) {
                jVar.onRefresh();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f15201n = swipeRefreshLayout3.f15209v.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class b extends Animation {
        public b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f10);
        }
    }

    public class c extends Animation {
        public c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f10);
        }
    }

    public class d extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f15217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f15218b;

        public d(int i10, int i11) {
            this.f15217a = i10;
            this.f15218b = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.A.setAlpha((int) (this.f15217a + ((this.f15218b - r0) * f10)));
        }
    }

    public class e implements Animation.AnimationListener {
        public e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f15206s) {
                return;
            }
            swipeRefreshLayout.p(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class f extends Animation {
        public f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.I ? swipeRefreshLayout.f15212y - Math.abs(swipeRefreshLayout.mOriginalOffsetTop) : swipeRefreshLayout.f15212y;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((swipeRefreshLayout2.mFrom + ((int) ((iAbs - r1) * f10))) - swipeRefreshLayout2.f15209v.getTop());
            SwipeRefreshLayout.this.A.setArrowScale(1.0f - f10);
        }
    }

    public class g extends Animation {
        public g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.h(f10);
        }
    }

    public class h extends Animation {
        public h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f11 = swipeRefreshLayout.f15211x;
            swipeRefreshLayout.setAnimationProgress(f11 + ((-f11) * f10));
            SwipeRefreshLayout.this.h(f10);
        }
    }

    public interface i {
    }

    public interface j {
        void onRefresh();
    }

    public SwipeRefreshLayout(@NonNull Context context) {
        this(context, null);
    }

    private void i(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f15205r) {
            this.f15205r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i10) {
        this.f15209v.getBackground().setAlpha(i10);
        this.A.setAlpha(i10);
    }

    public final void a(int i10, Animation.AnimationListener animationListener) {
        this.mFrom = i10;
        this.L.reset();
        this.L.setDuration(200L);
        this.L.setInterpolator(this.f15208u);
        if (animationListener != null) {
            this.f15209v.setAnimationListener(animationListener);
        }
        this.f15209v.clearAnimation();
        this.f15209v.startAnimation(this.L);
    }

    public final void b(int i10, Animation.AnimationListener animationListener) {
        if (this.f15206s) {
            q(i10, animationListener);
            return;
        }
        this.mFrom = i10;
        this.M.reset();
        this.M.setDuration(200L);
        this.M.setInterpolator(this.f15208u);
        if (animationListener != null) {
            this.f15209v.setAnimationListener(animationListener);
        }
        this.f15209v.clearAnimation();
        this.f15209v.startAnimation(this.M);
    }

    public final void c() {
        this.f15209v = new CircleImageView(getContext());
        androidx.swiperefreshlayout.widget.a aVar = new androidx.swiperefreshlayout.widget.a(getContext());
        this.A = aVar;
        aVar.setStyle(1);
        this.f15209v.setImageDrawable(this.A);
        this.f15209v.setVisibility(8);
        addView(this.f15209v);
    }

    public boolean canChildScrollUp() {
        View view = this.f15188a;
        return view instanceof ListView ? l.canScrollList((ListView) view, -1) : view.canScrollVertically(-1);
    }

    public final void d() {
        if (this.f15188a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f15209v)) {
                    this.f15188a = childAt;
                    return;
                }
            }
        }
    }

    @Override // android.view.View, androidx.core.view.p0, androidx.core.view.o0, androidx.core.view.q0
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f15195h.dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.View, androidx.core.view.p0, androidx.core.view.o0, androidx.core.view.q0
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f15195h.dispatchNestedPreFling(f10, f11);
    }

    @Override // androidx.core.view.p0, androidx.core.view.o0
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return i12 == 0 && dispatchNestedPreScroll(i10, i11, iArr, iArr2);
    }

    @Override // androidx.core.view.p0
    public void dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14, @NonNull int[] iArr2) {
        if (i14 == 0) {
            this.f15195h.dispatchNestedScroll(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    public final void e(float f10) {
        if (f10 > this.f15192e) {
            k(true, true);
            return;
        }
        this.f15190c = false;
        this.A.setStartEndTrim(0.0f, 0.0f);
        b(this.f15201n, !this.f15206s ? new e() : null);
        this.A.setArrowEnabled(false);
    }

    public final boolean f(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    public final void g(float f10) {
        this.A.setArrowEnabled(true);
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f15192e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, androidx.camera.video.b.AUDIO_AMPLITUDE_NONE)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f15192e;
        int i10 = this.f15213z;
        if (i10 <= 0) {
            i10 = this.I ? this.f15212y - this.mOriginalOffsetTop : this.f15212y;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.mOriginalOffsetTop + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.f15209v.getVisibility() != 0) {
            this.f15209v.setVisibility(0);
        }
        if (!this.f15206s) {
            this.f15209v.setScaleX(1.0f);
            this.f15209v.setScaleY(1.0f);
        }
        if (this.f15206s) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f15192e));
        }
        if (f10 < this.f15192e) {
            if (this.A.getAlpha() > 76 && !f(this.f15185D)) {
                o();
            }
        } else if (this.A.getAlpha() < 255 && !f(this.f15186E)) {
            n();
        }
        this.A.setStartEndTrim(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.A.setArrowScale(Math.min(1.0f, fMax));
        this.A.setProgressRotation((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f15201n);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f15210w;
        return i12 < 0 ? i11 : i11 == i10 + (-1) ? i12 : i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup, androidx.core.view.t0
    public int getNestedScrollAxes() {
        return this.f15194g.getNestedScrollAxes();
    }

    public int getProgressCircleDiameter() {
        return this.f15187H;
    }

    public int getProgressViewEndOffset() {
        return this.f15212y;
    }

    public int getProgressViewStartOffset() {
        return this.mOriginalOffsetTop;
    }

    public void h(float f10) {
        setTargetOffsetTopAndBottom((this.mFrom + ((int) ((this.mOriginalOffsetTop - r0) * f10))) - this.f15209v.getTop());
    }

    @Override // androidx.core.view.p0, androidx.core.view.o0
    public boolean hasNestedScrollingParent(int i10) {
        return i10 == 0 && hasNestedScrollingParent();
    }

    @Override // android.view.View, androidx.core.view.p0, androidx.core.view.o0, androidx.core.view.q0
    public boolean isNestedScrollingEnabled() {
        return this.f15195h.isNestedScrollingEnabled();
    }

    public boolean isRefreshing() {
        return this.f15190c;
    }

    public void j() {
        this.f15209v.clearAnimation();
        this.A.stop();
        this.f15209v.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f15206s) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.mOriginalOffsetTop - this.f15201n);
        }
        this.f15201n = this.f15209v.getTop();
    }

    public final void k(boolean z10, boolean z11) {
        if (this.f15190c != z10) {
            this.G = z11;
            d();
            this.f15190c = z10;
            if (z10) {
                a(this.f15201n, this.K);
            } else {
                p(this.K);
            }
        }
    }

    public final Animation l(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300L);
        this.f15209v.setAnimationListener(null);
        this.f15209v.clearAnimation();
        this.f15209v.startAnimation(dVar);
        return dVar;
    }

    public final void m(float f10) {
        float f11 = this.f15203p;
        float f12 = f10 - f11;
        int i10 = this.f15191d;
        if (f12 <= i10 || this.f15204q) {
            return;
        }
        this.f15202o = f11 + i10;
        this.f15204q = true;
        this.A.setAlpha(76);
    }

    public final void n() {
        this.f15186E = l(this.A.getAlpha(), 255);
    }

    public final void o() {
        this.f15185D = l(this.A.getAlpha(), 76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            r4.d()
            int r0 = r5.getActionMasked()
            boolean r1 = r4.f15207t
            r2 = 0
            if (r1 == 0) goto L10
            if (r0 != 0) goto L10
            r4.f15207t = r2
        L10:
            boolean r1 = r4.isEnabled()
            if (r1 == 0) goto L81
            boolean r1 = r4.f15207t
            if (r1 != 0) goto L81
            boolean r1 = r4.canChildScrollUp()
            if (r1 != 0) goto L81
            boolean r1 = r4.f15190c
            if (r1 != 0) goto L81
            boolean r1 = r4.f15199l
            if (r1 == 0) goto L29
            goto L81
        L29:
            if (r0 == 0) goto L5d
            r1 = 1
            r3 = -1
            if (r0 == r1) goto L58
            r1 = 2
            if (r0 == r1) goto L3d
            r1 = 3
            if (r0 == r1) goto L58
            r1 = 6
            if (r0 == r1) goto L39
            goto L7e
        L39:
            r4.i(r5)
            goto L7e
        L3d:
            int r0 = r4.f15205r
            if (r0 != r3) goto L49
            java.lang.String r5 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.N
            java.lang.String r0 = "Got ACTION_MOVE event but don't have an active pointer id."
            android.util.Log.e(r5, r0)
            return r2
        L49:
            int r0 = r5.findPointerIndex(r0)
            if (r0 >= 0) goto L50
            return r2
        L50:
            float r5 = r5.getY(r0)
            r4.m(r5)
            goto L7e
        L58:
            r4.f15204q = r2
            r4.f15205r = r3
            goto L7e
        L5d:
            int r0 = r4.mOriginalOffsetTop
            androidx.swiperefreshlayout.widget.CircleImageView r1 = r4.f15209v
            int r1 = r1.getTop()
            int r0 = r0 - r1
            r4.setTargetOffsetTopAndBottom(r0)
            int r0 = r5.getPointerId(r2)
            r4.f15205r = r0
            r4.f15204q = r2
            int r0 = r5.findPointerIndex(r0)
            if (r0 >= 0) goto L78
            return r2
        L78:
            float r5 = r5.getY(r0)
            r4.f15203p = r5
        L7e:
            boolean r5 = r4.f15204q
            return r5
        L81:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f15188a == null) {
            d();
        }
        View view = this.f15188a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f15209v.getMeasuredWidth();
        int measuredHeight2 = this.f15209v.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f15201n;
        this.f15209v.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f15188a == null) {
            d();
        }
        View view = this.f15188a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f15209v.measure(View.MeasureSpec.makeMeasureSpec(this.f15187H, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f15187H, 1073741824));
        this.f15210w = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f15209v) {
                this.f15210w = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.t0, androidx.core.view.s0
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.t0, androidx.core.view.s0
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // androidx.core.view.t0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // androidx.core.view.t0
    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        if (i14 != 0) {
            return;
        }
        int i15 = iArr[1];
        dispatchNestedScroll(i10, i11, i12, i13, this.f15197j, i14, iArr);
        int i16 = i13 - (iArr[1] - i15);
        if ((i16 == 0 ? i13 + this.f15197j[1] : i16) >= 0 || canChildScrollUp()) {
            return;
        }
        float fAbs = this.f15193f + Math.abs(r14);
        this.f15193f = fAbs;
        g(fAbs);
        iArr[1] = iArr[1] + i16;
    }

    @Override // androidx.core.view.t0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.mRefreshing);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.f15190c);
    }

    @Override // androidx.core.view.t0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // androidx.core.view.t0
    public void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f15207t && actionMasked == 0) {
            this.f15207t = false;
        }
        if (!isEnabled() || this.f15207t || canChildScrollUp() || this.f15190c || this.f15199l) {
            return false;
        }
        if (actionMasked == 0) {
            this.f15205r = motionEvent.getPointerId(0);
            this.f15204q = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f15205r);
                if (iFindPointerIndex < 0) {
                    Log.e(N, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f15204q) {
                    float y10 = (motionEvent.getY(iFindPointerIndex) - this.f15202o) * 0.5f;
                    this.f15204q = false;
                    e(y10);
                }
                this.f15205r = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f15205r);
                if (iFindPointerIndex2 < 0) {
                    Log.e(N, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y11 = motionEvent.getY(iFindPointerIndex2);
                m(y11);
                if (this.f15204q) {
                    float f10 = (y11 - this.f15202o) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    g(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(N, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f15205r = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    i(motionEvent);
                }
            }
        }
        return true;
    }

    public void p(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.C = cVar;
        cVar.setDuration(150L);
        this.f15209v.setAnimationListener(animationListener);
        this.f15209v.clearAnimation();
        this.f15209v.startAnimation(this.C);
    }

    public final void q(int i10, Animation.AnimationListener animationListener) {
        this.mFrom = i10;
        this.f15211x = this.f15209v.getScaleX();
        h hVar = new h();
        this.F = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f15209v.setAnimationListener(animationListener);
        }
        this.f15209v.clearAnimation();
        this.f15209v.startAnimation(this.F);
    }

    public final void r(Animation.AnimationListener animationListener) {
        this.f15209v.setVisibility(0);
        this.A.setAlpha(255);
        b bVar = new b();
        this.f15184B = bVar;
        bVar.setDuration(this.f15200m);
        if (animationListener != null) {
            this.f15209v.setAnimationListener(animationListener);
        }
        this.f15209v.clearAnimation();
        this.f15209v.startAnimation(this.f15184B);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent;
        View view = this.f15188a;
        if (view == null || q1.isNestedScrollingEnabled(view)) {
            super.requestDisallowInterceptTouchEvent(z10);
        } else {
            if (this.J || (parent = getParent()) == null) {
                return;
            }
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public void setAnimationProgress(float f10) {
        this.f15209v.setScaleX(f10);
        this.f15209v.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        d();
        this.A.setColorSchemeColors(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = ContextCompat.getColor(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f15192e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        j();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.J = z10;
    }

    @Override // android.view.View, androidx.core.view.p0, androidx.core.view.o0, androidx.core.view.q0
    public void setNestedScrollingEnabled(boolean z10) {
        this.f15195h.setNestedScrollingEnabled(z10);
    }

    public void setOnChildScrollUpCallback(i iVar) {
    }

    public void setOnRefreshListener(j jVar) {
        this.f15189b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f15209v.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(ContextCompat.getColor(getContext(), i10));
    }

    public void setProgressViewEndTarget(boolean z10, int i10) {
        this.f15212y = i10;
        this.f15206s = z10;
        this.f15209v.invalidate();
    }

    public void setProgressViewOffset(boolean z10, int i10, int i11) {
        this.f15206s = z10;
        this.mOriginalOffsetTop = i10;
        this.f15212y = i11;
        this.I = true;
        j();
        this.f15190c = false;
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f15190c == z10) {
            k(z10, false);
            return;
        }
        this.f15190c = z10;
        setTargetOffsetTopAndBottom((!this.I ? this.f15212y + this.mOriginalOffsetTop : this.f15212y) - this.f15201n);
        this.G = false;
        r(this.K);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.f15187H = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f15187H = (int) (displayMetrics.density * 40.0f);
            }
            this.f15209v.setImageDrawable(null);
            this.A.setStyle(i10);
            this.f15209v.setImageDrawable(this.A);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.f15213z = i10;
    }

    public void setTargetOffsetTopAndBottom(int i10) {
        this.f15209v.bringToFront();
        q1.offsetTopAndBottom(this.f15209v, i10);
        this.f15201n = this.f15209v.getTop();
    }

    @Override // androidx.core.view.p0, androidx.core.view.o0
    public boolean startNestedScroll(int i10, int i11) {
        return i11 == 0 && startNestedScroll(i10);
    }

    @Override // androidx.core.view.p0, androidx.core.view.o0
    public void stopNestedScroll(int i10) {
        if (i10 == 0) {
            stopNestedScroll();
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        final boolean mRefreshing;

        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.mRefreshing = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.mRefreshing ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.mRefreshing = parcel.readByte() != 0;
        }
    }

    public SwipeRefreshLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15190c = false;
        this.f15192e = -1.0f;
        this.f15196i = new int[2];
        this.f15197j = new int[2];
        this.f15198k = new int[2];
        this.f15205r = -1;
        this.f15210w = -1;
        this.K = new a();
        this.L = new f();
        this.M = new g();
        this.f15191d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f15200m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f15208u = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f15187H = (int) (displayMetrics.density * 40.0f);
        c();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f15212y = i10;
        this.f15192e = i10;
        this.f15194g = new v0(this);
        this.f15195h = new r0(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.f15187H;
        this.f15201n = i11;
        this.mOriginalOffsetTop = i11;
        h(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View, androidx.core.view.p0, androidx.core.view.o0, androidx.core.view.q0
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f15195h.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
    }

    @Override // androidx.core.view.p0, androidx.core.view.o0
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return i14 == 0 && this.f15195h.dispatchNestedScroll(i10, i11, i12, i13, iArr, i14);
    }

    @Override // android.view.View, androidx.core.view.p0, androidx.core.view.o0, androidx.core.view.q0
    public boolean hasNestedScrollingParent() {
        return this.f15195h.hasNestedScrollingParent();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.t0, androidx.core.view.s0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f15193f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f15193f = 0.0f;
                } else {
                    this.f15193f = f10 - f11;
                    iArr[1] = i11;
                }
                g(this.f15193f);
            }
        }
        if (this.I && i11 > 0 && this.f15193f == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f15209v.setVisibility(8);
        }
        int[] iArr2 = this.f15196i;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.t0, androidx.core.view.s0
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f15194g.onNestedScrollAccepted(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f15193f = 0.0f;
        this.f15199l = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.t0, androidx.core.view.s0
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f15207t || this.f15190c || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.t0, androidx.core.view.s0
    public void onStopNestedScroll(View view) {
        this.f15194g.onStopNestedScroll(view);
        this.f15199l = false;
        float f10 = this.f15193f;
        if (f10 > 0.0f) {
            e(f10);
            this.f15193f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View, androidx.core.view.p0, androidx.core.view.o0, androidx.core.view.q0
    public boolean startNestedScroll(int i10) {
        return this.f15195h.startNestedScroll(i10);
    }

    @Override // android.view.View, androidx.core.view.p0, androidx.core.view.o0, androidx.core.view.q0
    public void stopNestedScroll() {
        this.f15195h.stopNestedScroll();
    }

    @Override // android.view.View, androidx.core.view.p0, androidx.core.view.o0, androidx.core.view.q0
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f15195h.dispatchNestedScroll(i10, i11, i12, i13, iArr);
    }

    @Override // androidx.core.view.t0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, i14, this.f15198k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.t0, androidx.core.view.s0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.f15198k);
    }
}
