package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.core.view.q1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static final int DIRECTION_ALL = 3;
    public static final int DIRECTION_HORIZONTAL = 1;
    public static final int DIRECTION_VERTICAL = 2;
    public static final int EDGE_ALL = 15;
    public static final int EDGE_BOTTOM = 8;
    public static final int EDGE_LEFT = 1;
    public static final int EDGE_RIGHT = 2;
    public static final int EDGE_TOP = 4;
    public static final int INVALID_POINTER = -1;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Interpolator f13083x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13085b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f13087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f13088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f13089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f13090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f13091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f13092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f13093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f13095l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f13096m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f13097n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13098o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f13099p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13100q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public OverScroller f13101r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f13102s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f13103t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f13104u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ViewGroup f13105v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13086c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Runnable f13106w = new b();

    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.t(0);
        }
    }

    public static abstract class c {
        public int clampViewPositionHorizontal(@NonNull View view, int i10, int i11) {
            return 0;
        }

        public int clampViewPositionVertical(@NonNull View view, int i10, int i11) {
            return 0;
        }

        public int getOrderedChildIndex(int i10) {
            return i10;
        }

        public int getViewHorizontalDragRange(@NonNull View view) {
            return 0;
        }

        public int getViewVerticalDragRange(@NonNull View view) {
            return 0;
        }

        public void onEdgeDragStarted(int i10, int i11) {
        }

        public boolean onEdgeLock(int i10) {
            return false;
        }

        public void onEdgeTouched(int i10, int i11) {
        }

        public void onViewCaptured(@NonNull View view, int i10) {
        }

        public void onViewDragStateChanged(int i10) {
        }

        public void onViewPositionChanged(@NonNull View view, int i10, int i11, int i12, int i13) {
        }

        public void onViewReleased(@NonNull View view, float f10, float f11) {
        }

        public abstract boolean tryCaptureView(@NonNull View view, int i10);
    }

    public d(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f13105v = viewGroup;
        this.f13102s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f13099p = i10;
        this.f13098o = i10;
        this.f13085b = viewConfiguration.getScaledTouchSlop();
        this.f13096m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f13097n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f13101r = new OverScroller(context, f13083x);
    }

    public static d create(@NonNull ViewGroup viewGroup, @NonNull c cVar) {
        return new d(viewGroup.getContext(), viewGroup, cVar);
    }

    public final boolean a(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f13091h[i10] & i11) == i11 && (this.f13100q & i11) != 0 && (this.f13093j[i10] & i11) != i11 && (this.f13092i[i10] & i11) != i11) {
            int i12 = this.f13085b;
            if (fAbs > i12 || fAbs2 > i12) {
                if (fAbs < fAbs2 * 0.5f && this.f13102s.onEdgeLock(i11)) {
                    int[] iArr = this.f13093j;
                    iArr[i10] = iArr[i10] | i11;
                    return false;
                }
                if ((this.f13092i[i10] & i11) == 0 && fAbs > this.f13085b) {
                    return true;
                }
            }
        }
        return false;
    }

    public void abort() {
        cancel();
        if (this.f13084a == 2) {
            int currX = this.f13101r.getCurrX();
            int currY = this.f13101r.getCurrY();
            this.f13101r.abortAnimation();
            int currX2 = this.f13101r.getCurrX();
            int currY2 = this.f13101r.getCurrY();
            this.f13102s.onViewPositionChanged(this.f13103t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        t(0);
    }

    public final boolean b(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f13102s.getViewHorizontalDragRange(view) > 0;
        boolean z11 = this.f13102s.getViewVerticalDragRange(view) > 0;
        if (!z10 || !z11) {
            return z10 ? Math.abs(f10) > ((float) this.f13085b) : z11 && Math.abs(f11) > ((float) this.f13085b);
        }
        float f12 = (f10 * f10) + (f11 * f11);
        int i10 = this.f13085b;
        return f12 > ((float) (i10 * i10));
    }

    public final float c(float f10, float f11, float f12) {
        float fAbs = Math.abs(f10);
        if (fAbs < f11) {
            return 0.0f;
        }
        return fAbs > f12 ? f10 > 0.0f ? f12 : -f12 : f10;
    }

    public boolean canScroll(@NonNull View view, boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i15 = i12 + scrollX;
                if (i15 >= childAt.getLeft() && i15 < childAt.getRight() && (i14 = i13 + scrollY) >= childAt.getTop() && i14 < childAt.getBottom() && canScroll(childAt, true, i10, i11, i15 - childAt.getLeft(), i14 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z10) {
            return view.canScrollHorizontally(-i10) || view.canScrollVertically(-i11);
        }
        return false;
    }

    public void cancel() {
        this.f13086c = -1;
        e();
        VelocityTracker velocityTracker = this.f13095l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f13095l = null;
        }
    }

    public void captureChildView(@NonNull View view, int i10) {
        if (view.getParent() == this.f13105v) {
            this.f13103t = view;
            this.f13086c = i10;
            this.f13102s.onViewCaptured(view, i10);
            t(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f13105v + ")");
    }

    public boolean checkTouchSlop(int i10) {
        int length = this.f13087d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (checkTouchSlop(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean continueSettling(boolean z10) {
        if (this.f13084a == 2) {
            boolean zComputeScrollOffset = this.f13101r.computeScrollOffset();
            int currX = this.f13101r.getCurrX();
            int currY = this.f13101r.getCurrY();
            int left = currX - this.f13103t.getLeft();
            int top = currY - this.f13103t.getTop();
            if (left != 0) {
                q1.offsetLeftAndRight(this.f13103t, left);
            }
            if (top != 0) {
                q1.offsetTopAndBottom(this.f13103t, top);
            }
            if (left != 0 || top != 0) {
                this.f13102s.onViewPositionChanged(this.f13103t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f13101r.getFinalX() && currY == this.f13101r.getFinalY()) {
                this.f13101r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.f13105v.post(this.f13106w);
                } else {
                    t(0);
                }
            }
        }
        return this.f13084a == 2;
    }

    public final int d(int i10, int i11, int i12) {
        int iAbs = Math.abs(i10);
        if (iAbs < i11) {
            return 0;
        }
        return iAbs > i12 ? i10 > 0 ? i12 : -i12 : i10;
    }

    public final void e() {
        float[] fArr = this.f13087d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f13088e, 0.0f);
        Arrays.fill(this.f13089f, 0.0f);
        Arrays.fill(this.f13090g, 0.0f);
        Arrays.fill(this.f13091h, 0);
        Arrays.fill(this.f13092i, 0);
        Arrays.fill(this.f13093j, 0);
        this.f13094k = 0;
    }

    public final void f(int i10) {
        if (this.f13087d == null || !isPointerDown(i10)) {
            return;
        }
        this.f13087d[i10] = 0.0f;
        this.f13088e[i10] = 0.0f;
        this.f13089f[i10] = 0.0f;
        this.f13090g[i10] = 0.0f;
        this.f13091h[i10] = 0;
        this.f13092i[i10] = 0;
        this.f13093j[i10] = 0;
        this.f13094k = (~(1 << i10)) & this.f13094k;
    }

    public View findTopChildUnder(int i10, int i11) {
        for (int childCount = this.f13105v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f13105v.getChildAt(this.f13102s.getOrderedChildIndex(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public void flingCapturedView(int i10, int i11, int i12, int i13) {
        if (!this.f13104u) {
            throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
        }
        this.f13101r.fling(this.f13103t.getLeft(), this.f13103t.getTop(), (int) this.f13095l.getXVelocity(this.f13086c), (int) this.f13095l.getYVelocity(this.f13086c), i10, i12, i11, i13);
        t(2);
    }

    public final int g(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f13105v.getWidth();
        float f10 = width / 2;
        float fJ = f10 + (j(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fJ / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    public int getActivePointerId() {
        return this.f13086c;
    }

    public View getCapturedView() {
        return this.f13103t;
    }

    public int getDefaultEdgeSize() {
        return this.f13099p;
    }

    public int getEdgeSize() {
        return this.f13098o;
    }

    public float getMinVelocity() {
        return this.f13097n;
    }

    public int getTouchSlop() {
        return this.f13085b;
    }

    public int getViewDragState() {
        return this.f13084a;
    }

    public final int h(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int iD = d(i12, (int) this.f13097n, (int) this.f13096m);
        int iD2 = d(i13, (int) this.f13097n, (int) this.f13096m);
        int iAbs = Math.abs(i10);
        int iAbs2 = Math.abs(i11);
        int iAbs3 = Math.abs(iD);
        int iAbs4 = Math.abs(iD2);
        int i14 = iAbs3 + iAbs4;
        int i15 = iAbs + iAbs2;
        if (iD != 0) {
            f10 = iAbs3;
            f11 = i14;
        } else {
            f10 = iAbs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (iD2 != 0) {
            f12 = iAbs4;
            f13 = i14;
        } else {
            f12 = iAbs2;
            f13 = i15;
        }
        return (int) ((g(i10, iD, this.f13102s.getViewHorizontalDragRange(view)) * f14) + (g(i11, iD2, this.f13102s.getViewVerticalDragRange(view)) * (f12 / f13)));
    }

    public final void i(float f10, float f11) {
        this.f13104u = true;
        this.f13102s.onViewReleased(this.f13103t, f10, f11);
        this.f13104u = false;
        if (this.f13084a == 1) {
            t(0);
        }
    }

    public boolean isCapturedViewUnder(int i10, int i11) {
        return isViewUnder(this.f13103t, i10, i11);
    }

    public boolean isEdgeTouched(int i10) {
        int length = this.f13091h.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (isEdgeTouched(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean isPointerDown(int i10) {
        return ((1 << i10) & this.f13094k) != 0;
    }

    public boolean isViewUnder(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    public final float j(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    public final void k(int i10, int i11, int i12, int i13) {
        int left = this.f13103t.getLeft();
        int top = this.f13103t.getTop();
        if (i12 != 0) {
            i10 = this.f13102s.clampViewPositionHorizontal(this.f13103t, i10, i12);
            q1.offsetLeftAndRight(this.f13103t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f13102s.clampViewPositionVertical(this.f13103t, i11, i13);
            q1.offsetTopAndBottom(this.f13103t, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f13102s.onViewPositionChanged(this.f13103t, i14, i15, i14 - left, i15 - top);
    }

    public final void l(int i10) {
        float[] fArr = this.f13087d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f13088e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f13089f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f13090g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f13091h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f13092i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f13093j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f13087d = fArr2;
            this.f13088e = fArr3;
            this.f13089f = fArr4;
            this.f13090g = fArr5;
            this.f13091h = iArr;
            this.f13092i = iArr2;
            this.f13093j = iArr3;
        }
    }

    public final boolean m(int i10, int i11, int i12, int i13) {
        int left = this.f13103t.getLeft();
        int top = this.f13103t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f13101r.abortAnimation();
            t(0);
            return false;
        }
        this.f13101r.startScroll(left, top, i14, i15, h(this.f13103t, i14, i15, i12, i13));
        t(2);
        return true;
    }

    public final int n(int i10, int i11) {
        int i12 = i10 < this.f13105v.getLeft() + this.f13098o ? 1 : 0;
        if (i11 < this.f13105v.getTop() + this.f13098o) {
            i12 |= 4;
        }
        if (i10 > this.f13105v.getRight() - this.f13098o) {
            i12 |= 2;
        }
        return i11 > this.f13105v.getBottom() - this.f13098o ? i12 | 8 : i12;
    }

    public final boolean o(int i10) {
        if (isPointerDown(i10)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void p() {
        this.f13095l.computeCurrentVelocity(1000, this.f13096m);
        i(c(this.f13095l.getXVelocity(this.f13086c), this.f13097n, this.f13096m), c(this.f13095l.getYVelocity(this.f13086c), this.f13097n, this.f13096m));
    }

    public void processTouchEvent(@NonNull MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            cancel();
        }
        if (this.f13095l == null) {
            this.f13095l = VelocityTracker.obtain();
        }
        this.f13095l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewFindTopChildUnder = findTopChildUnder((int) x10, (int) y10);
            r(x10, y10, pointerId);
            u(viewFindTopChildUnder, pointerId);
            int i12 = this.f13091h[pointerId];
            int i13 = this.f13100q;
            if ((i12 & i13) != 0) {
                this.f13102s.onEdgeTouched(i12 & i13, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f13084a == 1) {
                p();
            }
            cancel();
            return;
        }
        if (actionMasked == 2) {
            if (this.f13084a == 1) {
                if (o(this.f13086c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f13086c);
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f13089f;
                    int i14 = this.f13086c;
                    int i15 = (int) (x11 - fArr[i14]);
                    int i16 = (int) (y11 - this.f13090g[i14]);
                    k(this.f13103t.getLeft() + i15, this.f13103t.getTop() + i16, i15, i16);
                    s(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i11 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i11);
                if (o(pointerId2)) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f13087d[pointerId2];
                    float f11 = y12 - this.f13088e[pointerId2];
                    q(f10, f11, pointerId2);
                    if (this.f13084a != 1) {
                        View viewFindTopChildUnder2 = findTopChildUnder((int) x12, (int) y12);
                        if (b(viewFindTopChildUnder2, f10, f11) && u(viewFindTopChildUnder2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i11++;
            }
            s(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f13084a == 1) {
                i(0.0f, 0.0f);
            }
            cancel();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            r(x13, y13, pointerId3);
            if (this.f13084a != 0) {
                if (isCapturedViewUnder((int) x13, (int) y13)) {
                    u(this.f13103t, pointerId3);
                    return;
                }
                return;
            } else {
                u(findTopChildUnder((int) x13, (int) y13), pointerId3);
                int i17 = this.f13091h[pointerId3];
                int i18 = this.f13100q;
                if ((i17 & i18) != 0) {
                    this.f13102s.onEdgeTouched(i17 & i18, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f13084a == 1 && pointerId4 == this.f13086c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f13086c) {
                    View viewFindTopChildUnder3 = findTopChildUnder((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.f13103t;
                    if (viewFindTopChildUnder3 == view && u(view, pointerId5)) {
                        i10 = this.f13086c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                p();
            }
        }
        f(pointerId4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.customview.widget.d$c] */
    public final void q(float f10, float f11, int i10) {
        boolean zA = a(f10, f11, i10, 1);
        ?? r02 = zA;
        if (a(f11, f10, i10, 4)) {
            r02 = (zA ? 1 : 0) | 4;
        }
        ?? r03 = r02;
        if (a(f10, f11, i10, 2)) {
            r03 = (r02 == true ? 1 : 0) | 2;
        }
        ?? r04 = r03;
        if (a(f11, f10, i10, 8)) {
            r04 = (r03 == true ? 1 : 0) | 8;
        }
        if (r04 != 0) {
            int[] iArr = this.f13092i;
            iArr[i10] = iArr[i10] | r04;
            this.f13102s.onEdgeDragStarted(r04, i10);
        }
    }

    public final void r(float f10, float f11, int i10) {
        l(i10);
        float[] fArr = this.f13087d;
        this.f13089f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f13088e;
        this.f13090g[i10] = f11;
        fArr2[i10] = f11;
        this.f13091h[i10] = n((int) f10, (int) f11);
        this.f13094k |= 1 << i10;
    }

    public final void s(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (o(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f13089f[pointerId] = x10;
                this.f13090g[pointerId] = y10;
            }
        }
    }

    public void setEdgeSize(int i10) {
        this.f13098o = i10;
    }

    public void setEdgeTrackingEnabled(int i10) {
        this.f13100q = i10;
    }

    public void setMinVelocity(float f10) {
        this.f13097n = f10;
    }

    public boolean settleCapturedViewAt(int i10, int i11) {
        if (this.f13104u) {
            return m(i10, i11, (int) this.f13095l.getXVelocity(this.f13086c), (int) this.f13095l.getYVelocity(this.f13086c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean shouldInterceptTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.d.shouldInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean smoothSlideViewTo(@NonNull View view, int i10, int i11) {
        this.f13103t = view;
        this.f13086c = -1;
        boolean zM = m(i10, i11, 0, 0);
        if (!zM && this.f13084a == 0 && this.f13103t != null) {
            this.f13103t = null;
        }
        return zM;
    }

    public void t(int i10) {
        this.f13105v.removeCallbacks(this.f13106w);
        if (this.f13084a != i10) {
            this.f13084a = i10;
            this.f13102s.onViewDragStateChanged(i10);
            if (this.f13084a == 0) {
                this.f13103t = null;
            }
        }
    }

    public boolean u(View view, int i10) {
        if (view == this.f13103t && this.f13086c == i10) {
            return true;
        }
        if (view == null || !this.f13102s.tryCaptureView(view, i10)) {
            return false;
        }
        this.f13086c = i10;
        captureChildView(view, i10);
        return true;
    }

    public static d create(@NonNull ViewGroup viewGroup, float f10, @NonNull c cVar) {
        d dVarCreate = create(viewGroup, cVar);
        dVarCreate.f13085b = (int) (dVarCreate.f13085b * (1.0f / f10));
        return dVarCreate;
    }

    public boolean checkTouchSlop(int i10, int i11) {
        if (!isPointerDown(i11)) {
            return false;
        }
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        float f10 = this.f13089f[i11] - this.f13087d[i11];
        float f11 = this.f13090g[i11] - this.f13088e[i11];
        if (!z10 || !z11) {
            return z10 ? Math.abs(f10) > ((float) this.f13085b) : z11 && Math.abs(f11) > ((float) this.f13085b);
        }
        float f12 = (f10 * f10) + (f11 * f11);
        int i12 = this.f13085b;
        return f12 > ((float) (i12 * i12));
    }

    public boolean isEdgeTouched(int i10, int i11) {
        return isPointerDown(i11) && (i10 & this.f13091h[i11]) != 0;
    }
}
