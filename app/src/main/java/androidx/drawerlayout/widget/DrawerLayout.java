package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.a0;
import androidx.core.view.a3;
import androidx.core.view.accessibility.m0;
import androidx.core.view.accessibility.v0;
import androidx.core.view.q1;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.d;
import androidx.drawerlayout.R$attr;
import androidx.drawerlayout.R$dimen;
import androidx.drawerlayout.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DrawerLayout extends ViewGroup implements androidx.customview.widget.c {
    public static final int LOCK_MODE_LOCKED_CLOSED = 1;
    public static final int LOCK_MODE_LOCKED_OPEN = 2;
    public static final int LOCK_MODE_UNDEFINED = 3;
    public static final int LOCK_MODE_UNLOCKED = 0;
    public static final boolean N;
    public static final boolean O;
    public static boolean P = false;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    public CharSequence A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Object f13597B;
    public boolean C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Drawable f13598D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Drawable f13599E;
    public Drawable F;
    public Drawable G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final ArrayList f13600H;
    public Rect I;
    public Matrix J;
    public final v0 K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f13601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f13602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f13605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f13606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.customview.widget.d f13607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.customview.widget.d f13608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f13609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f13610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13618r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e f13619s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List f13620t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f13621u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f13622v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f13623w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Drawable f13624x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f13625y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f13626z;
    public static final int[] L = {R.attr.colorPrimaryDark};
    public static final int[] M = {R.attr.layout_gravity};

    public class a implements v0 {
        public a() {
        }

        @Override // androidx.core.view.accessibility.v0
        public boolean perform(@NonNull View view, v0.a aVar) {
            if (!DrawerLayout.this.isDrawerOpen(view) || DrawerLayout.this.getDrawerLockMode(view) == 2) {
                return false;
            }
            DrawerLayout.this.closeDrawer(view);
            return true;
        }
    }

    public class b implements View.OnApplyWindowInsetsListener {
        public b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).setChildInsets(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    public class c extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f13629a = new Rect();

        public c() {
        }

        public final void c(m0 m0Var, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (DrawerLayout.r(childAt)) {
                    m0Var.addChild(childAt);
                }
            }
        }

        public final void d(m0 m0Var, m0 m0Var2) {
            Rect rect = this.f13629a;
            m0Var2.getBoundsInScreen(rect);
            m0Var.setBoundsInScreen(rect);
            m0Var.setVisibleToUser(m0Var2.isVisibleToUser());
            m0Var.setPackageName(m0Var2.getPackageName());
            m0Var.setClassName(m0Var2.getClassName());
            m0Var.setContentDescription(m0Var2.getContentDescription());
            m0Var.setEnabled(m0Var2.isEnabled());
            m0Var.setFocused(m0Var2.isFocused());
            m0Var.setAccessibilityFocused(m0Var2.isAccessibilityFocused());
            m0Var.setSelected(m0Var2.isSelected());
            m0Var.addAction(m0Var2.getActions());
        }

        @Override // androidx.core.view.a
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewJ = DrawerLayout.this.j();
            if (viewJ == null) {
                return true;
            }
            CharSequence drawerTitle = DrawerLayout.this.getDrawerTitle(DrawerLayout.this.k(viewJ));
            if (drawerTitle == null) {
                return true;
            }
            text.add(drawerTitle);
            return true;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, m0 m0Var) {
            if (DrawerLayout.N) {
                super.onInitializeAccessibilityNodeInfo(view, m0Var);
            } else {
                m0 m0VarObtain = m0.obtain(m0Var);
                super.onInitializeAccessibilityNodeInfo(view, m0VarObtain);
                m0Var.setSource(view);
                Object parentForAccessibility = q1.getParentForAccessibility(view);
                if (parentForAccessibility instanceof View) {
                    m0Var.setParent((View) parentForAccessibility);
                }
                d(m0Var, m0VarObtain);
                m0VarObtain.recycle();
                c(m0Var, (ViewGroup) view);
            }
            m0Var.setClassName("androidx.drawerlayout.widget.DrawerLayout");
            m0Var.setFocusable(false);
            m0Var.setFocused(false);
            m0Var.removeAction(m0.a.ACTION_FOCUS);
            m0Var.removeAction(m0.a.ACTION_CLEAR_FOCUS);
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.N || DrawerLayout.r(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    public static final class d extends androidx.core.view.a {
        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, m0 m0Var) {
            super.onInitializeAccessibilityNodeInfo(view, m0Var);
            if (DrawerLayout.r(view)) {
                return;
            }
            m0Var.setParent(null);
        }
    }

    public interface e {
        void onDrawerClosed(@NonNull View view);

        void onDrawerOpened(@NonNull View view);

        void onDrawerSlide(@NonNull View view, float f10);

        void onDrawerStateChanged(int i10);
    }

    public static abstract class g implements e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void onDrawerClosed(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void onDrawerOpened(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void onDrawerSlide(View view, float f10) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void onDrawerStateChanged(int i10) {
        }
    }

    public class h extends d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.customview.widget.d f13635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Runnable f13636c = new a();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.b();
            }
        }

        public h(int i10) {
            this.f13634a = i10;
        }

        public final void a() {
            View viewH = DrawerLayout.this.h(this.f13634a == 3 ? 5 : 3);
            if (viewH != null) {
                DrawerLayout.this.closeDrawer(viewH);
            }
        }

        public void b() {
            View viewH;
            int width;
            int edgeSize = this.f13635b.getEdgeSize();
            boolean z10 = this.f13634a == 3;
            if (z10) {
                viewH = DrawerLayout.this.h(3);
                width = (viewH != null ? -viewH.getWidth() : 0) + edgeSize;
            } else {
                viewH = DrawerLayout.this.h(5);
                width = DrawerLayout.this.getWidth() - edgeSize;
            }
            if (viewH != null) {
                if (((!z10 || viewH.getLeft() >= width) && (z10 || viewH.getLeft() <= width)) || DrawerLayout.this.getDrawerLockMode(viewH) != 0) {
                    return;
                }
                f fVar = (f) viewH.getLayoutParams();
                this.f13635b.smoothSlideViewTo(viewH, width, viewH.getTop());
                fVar.f13632b = true;
                DrawerLayout.this.invalidate();
                a();
                DrawerLayout.this.a();
            }
        }

        @Override // androidx.customview.widget.d.c
        public int clampViewPositionHorizontal(View view, int i10, int i11) {
            if (DrawerLayout.this.b(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // androidx.customview.widget.d.c
        public int clampViewPositionVertical(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.d.c
        public int getViewHorizontalDragRange(View view) {
            if (DrawerLayout.this.t(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.widget.d.c
        public void onEdgeDragStarted(int i10, int i11) {
            View viewH = (i10 & 1) == 1 ? DrawerLayout.this.h(3) : DrawerLayout.this.h(5);
            if (viewH == null || DrawerLayout.this.getDrawerLockMode(viewH) != 0) {
                return;
            }
            this.f13635b.captureChildView(viewH, i11);
        }

        @Override // androidx.customview.widget.d.c
        public boolean onEdgeLock(int i10) {
            return false;
        }

        @Override // androidx.customview.widget.d.c
        public void onEdgeTouched(int i10, int i11) {
            DrawerLayout.this.postDelayed(this.f13636c, 160L);
        }

        @Override // androidx.customview.widget.d.c
        public void onViewCaptured(View view, int i10) {
            ((f) view.getLayoutParams()).f13632b = false;
            a();
        }

        @Override // androidx.customview.widget.d.c
        public void onViewDragStateChanged(int i10) {
            DrawerLayout.this.D(i10, this.f13635b.getCapturedView());
        }

        @Override // androidx.customview.widget.d.c
        public void onViewPositionChanged(View view, int i10, int i11, int i12, int i13) {
            float width = (DrawerLayout.this.b(view, 3) ? i10 + r3 : DrawerLayout.this.getWidth() - i10) / view.getWidth();
            DrawerLayout.this.A(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.d.c
        public void onViewReleased(View view, float f10, float f11) {
            int i10;
            float fL = DrawerLayout.this.l(view);
            int width = view.getWidth();
            if (DrawerLayout.this.b(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && fL > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && fL > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f13635b.settleCapturedViewAt(i10, view.getTop());
            DrawerLayout.this.invalidate();
        }

        public void removeCallbacks() {
            DrawerLayout.this.removeCallbacks(this.f13636c);
        }

        public void setDragger(androidx.customview.widget.d dVar) {
            this.f13635b = dVar;
        }

        @Override // androidx.customview.widget.d.c
        public boolean tryCaptureView(View view, int i10) {
            return DrawerLayout.this.t(view) && DrawerLayout.this.b(view, this.f13634a) && DrawerLayout.this.getDrawerLockMode(view) == 0;
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        N = true;
        O = true;
        P = i10 >= 29;
    }

    public DrawerLayout(@NonNull Context context) {
        this(context, null);
    }

    public static String n(int i10) {
        return (i10 & 3) == 3 ? "LEFT" : (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    public static boolean o(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    public static boolean r(View view) {
        return (q1.getImportantForAccessibility(view) == 4 || q1.getImportantForAccessibility(view) == 2) ? false : true;
    }

    public void A(View view, float f10) {
        f fVar = (f) view.getLayoutParams();
        if (f10 == fVar.f13631a) {
            return;
        }
        fVar.f13631a = f10;
        f(view, f10);
    }

    public final void B(View view) {
        m0.a aVar = m0.a.ACTION_DISMISS;
        q1.removeAccessibilityAction(view, aVar.getId());
        if (!isDrawerOpen(view) || getDrawerLockMode(view) == 2) {
            return;
        }
        q1.replaceAccessibilityAction(view, aVar, null, this.K);
    }

    public final void C(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || t(childAt)) && !(z10 && childAt == view)) {
                q1.setImportantForAccessibility(childAt, 4);
            } else {
                q1.setImportantForAccessibility(childAt, 1);
            }
        }
    }

    public void D(int i10, View view) {
        int i11;
        int viewDragState = this.f13607g.getViewDragState();
        int viewDragState2 = this.f13608h.getViewDragState();
        if (viewDragState == 1 || viewDragState2 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (viewDragState != 2 && viewDragState2 != 2) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((f) view.getLayoutParams()).f13631a;
            if (f10 == 0.0f) {
                d(view);
            } else if (f10 == 1.0f) {
                e(view);
            }
        }
        if (i11 != this.f13611k) {
            this.f13611k = i11;
            List list = this.f13620t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.f13620t.get(size)).onDrawerStateChanged(i11);
                }
            }
        }
    }

    public void a() {
        if (this.f13618r) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f13618r = true;
    }

    public void addDrawerListener(@NonNull e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f13620t == null) {
            this.f13620t = new ArrayList();
        }
        this.f13620t.add(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (!t(childAt)) {
                this.f13600H.add(childAt);
            } else if (isDrawerOpen(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
        }
        if (!z10) {
            int size = this.f13600H.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = (View) this.f13600H.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        this.f13600H.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (i() != null || t(view)) {
            q1.setImportantForAccessibility(view, 4);
        } else {
            q1.setImportantForAccessibility(view, 1);
        }
        if (N) {
            return;
        }
        q1.setAccessibilityDelegate(view, this.f13601a);
    }

    public boolean b(View view, int i10) {
        return (k(view) & i10) == i10;
    }

    public void c(boolean z10) {
        int childCount = getChildCount();
        boolean zSmoothSlideViewTo = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            if (t(childAt) && (!z10 || fVar.f13632b)) {
                zSmoothSlideViewTo |= b(childAt, 3) ? this.f13607g.smoothSlideViewTo(childAt, -childAt.getWidth(), childAt.getTop()) : this.f13608h.smoothSlideViewTo(childAt, getWidth(), childAt.getTop());
                fVar.f13632b = false;
            }
        }
        this.f13609i.removeCallbacks();
        this.f13610j.removeCallbacks();
        if (zSmoothSlideViewTo) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // androidx.customview.widget.c
    public void close() {
        closeDrawer(a0.START);
    }

    public void closeDrawer(@NonNull View view) {
        closeDrawer(view, true);
    }

    public void closeDrawers() {
        c(false);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((f) getChildAt(i10).getLayoutParams()).f13631a);
        }
        this.f13605e = fMax;
        boolean zContinueSettling = this.f13607g.continueSettling(true);
        boolean zContinueSettling2 = this.f13608h.continueSettling(true);
        if (zContinueSettling || zContinueSettling2) {
            q1.postInvalidateOnAnimation(this);
        }
    }

    public void d(View view) {
        View rootView;
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f13633c & 1) == 1) {
            fVar.f13633c = 0;
            List list = this.f13620t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.f13620t.get(size)).onDrawerClosed(view);
                }
            }
            C(view, false);
            B(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f13605e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (u(x10, y10, childAt) && !s(childAt) && g(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        int height = getHeight();
        boolean zS = s(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zS) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && o(childAt) && t(childAt) && childAt.getHeight() >= height) {
                    if (b(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.f13605e;
        if (f10 > 0.0f && zS) {
            this.f13606f.setColor((this.f13604d & q1.MEASURED_SIZE_MASK) | (((int) ((((-16777216) & r14) >>> 24) * f10)) << 24));
            canvas.drawRect(i10, 0.0f, width, getHeight(), this.f13606f);
            return zDrawChild;
        }
        if (this.f13624x != null && b(view, 3)) {
            int intrinsicWidth = this.f13624x.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f13607g.getEdgeSize(), 1.0f));
            this.f13624x.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f13624x.setAlpha((int) (fMax * 255.0f));
            this.f13624x.draw(canvas);
            return zDrawChild;
        }
        if (this.f13625y != null && b(view, 5)) {
            int intrinsicWidth2 = this.f13625y.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f13608h.getEdgeSize(), 1.0f));
            this.f13625y.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f13625y.setAlpha((int) (fMax2 * 255.0f));
            this.f13625y.draw(canvas);
        }
        return zDrawChild;
    }

    public void e(View view) {
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f13633c & 1) == 0) {
            fVar.f13633c = 1;
            List list = this.f13620t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.f13620t.get(size)).onDrawerOpened(view);
                }
            }
            C(view, true);
            B(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public void f(View view, float f10) {
        List list = this.f13620t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((e) this.f13620t.get(size)).onDrawerSlide(view, f10);
            }
        }
    }

    public final boolean g(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventM = m(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventM);
            motionEventM.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public float getDrawerElevation() {
        if (O) {
            return this.f13602b;
        }
        return 0.0f;
    }

    public int getDrawerLockMode(int i10) {
        int layoutDirection = q1.getLayoutDirection(this);
        if (i10 == 3) {
            int i11 = this.f13614n;
            if (i11 != 3) {
                return i11;
            }
            int i12 = layoutDirection == 0 ? this.f13616p : this.f13617q;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f13615o;
            if (i13 != 3) {
                return i13;
            }
            int i14 = layoutDirection == 0 ? this.f13617q : this.f13616p;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f13616p;
            if (i15 != 3) {
                return i15;
            }
            int i16 = layoutDirection == 0 ? this.f13614n : this.f13615o;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f13617q;
        if (i17 != 3) {
            return i17;
        }
        int i18 = layoutDirection == 0 ? this.f13615o : this.f13614n;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    public CharSequence getDrawerTitle(int i10) {
        int absoluteGravity = a0.getAbsoluteGravity(i10, q1.getLayoutDirection(this));
        if (absoluteGravity == 3) {
            return this.f13626z;
        }
        if (absoluteGravity == 5) {
            return this.A;
        }
        return null;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f13623w;
    }

    public View h(int i10) {
        int absoluteGravity = a0.getAbsoluteGravity(i10, q1.getLayoutDirection(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((k(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public View i() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((f) childAt.getLayoutParams()).f13633c & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public boolean isDrawerOpen(@NonNull View view) {
        if (t(view)) {
            return (((f) view.getLayoutParams()).f13633c & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean isDrawerVisible(@NonNull View view) {
        if (t(view)) {
            return ((f) view.getLayoutParams()).f13631a > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // androidx.customview.widget.c
    public boolean isOpen() {
        return isDrawerOpen(a0.START);
    }

    public View j() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (t(childAt) && isDrawerVisible(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int k(View view) {
        return a0.getAbsoluteGravity(((f) view.getLayoutParams()).gravity, q1.getLayoutDirection(this));
    }

    public float l(View view) {
        return ((f) view.getLayoutParams()).f13631a;
    }

    public final MotionEvent m(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.J == null) {
                this.J = new Matrix();
            }
            matrix.invert(this.J);
            motionEventObtain.transform(this.J);
        }
        return motionEventObtain;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f13613m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f13613m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.C || this.f13623w == null) {
            return;
        }
        Object obj = this.f13597B;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f13623w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f13623w.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            androidx.customview.widget.d r1 = r6.f13607g
            boolean r1 = r1.shouldInterceptTouchEvent(r7)
            androidx.customview.widget.d r2 = r6.f13608h
            boolean r2 = r2.shouldInterceptTouchEvent(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L38
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L36
        L1e:
            androidx.customview.widget.d r7 = r6.f13607g
            boolean r7 = r7.checkTouchSlop(r4)
            if (r7 == 0) goto L36
            androidx.drawerlayout.widget.DrawerLayout$h r7 = r6.f13609i
            r7.removeCallbacks()
            androidx.drawerlayout.widget.DrawerLayout$h r7 = r6.f13610j
            r7.removeCallbacks()
            goto L36
        L31:
            r6.c(r2)
            r6.f13618r = r3
        L36:
            r7 = r3
            goto L60
        L38:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f13621u = r0
            r6.f13622v = r7
            float r4 = r6.f13605e
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5d
            androidx.customview.widget.d r4 = r6.f13607g
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.findTopChildUnder(r0, r7)
            if (r7 == 0) goto L5d
            boolean r7 = r6.s(r7)
            if (r7 == 0) goto L5d
            r7 = r2
            goto L5e
        L5d:
            r7 = r3
        L5e:
            r6.f13618r = r3
        L60:
            if (r1 != 0) goto L70
            if (r7 != 0) goto L70
            boolean r7 = r6.p()
            if (r7 != 0) goto L70
            boolean r7 = r6.f13618r
            if (r7 == 0) goto L6f
            goto L70
        L6f:
            return r3
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !q()) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewJ = j();
        if (viewJ != null && getDrawerLockMode(viewJ) == 0) {
            closeDrawers();
        }
        return viewJ != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WindowInsets rootWindowInsets;
        float f10;
        int i14;
        boolean z11 = true;
        this.f13612l = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (s(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) fVar).topMargin, childAt.getMeasuredWidth() + i17, ((ViewGroup.MarginLayoutParams) fVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (fVar.f13631a * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        f10 = (i15 - r11) / f12;
                        i14 = i15 - ((int) (fVar.f13631a * f12));
                    }
                    boolean z12 = f10 != fVar.f13631a ? z11 : false;
                    int i18 = fVar.gravity & 112;
                    if (i18 == 16) {
                        int i19 = i13 - i11;
                        int i20 = (i19 - measuredHeight) / 2;
                        int i21 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        if (i20 < i21) {
                            i20 = i21;
                        } else {
                            int i22 = i20 + measuredHeight;
                            int i23 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                            if (i22 > i19 - i23) {
                                i20 = (i19 - i23) - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i20, measuredWidth + i14, measuredHeight + i20);
                    } else if (i18 != 80) {
                        int i24 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        childAt.layout(i14, i24, measuredWidth + i14, measuredHeight + i24);
                    } else {
                        int i25 = i13 - i11;
                        childAt.layout(i14, (i25 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i25 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    }
                    if (z12) {
                        A(childAt, f10);
                    }
                    int i26 = fVar.f13631a > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i26) {
                        childAt.setVisibility(i26);
                    }
                }
            }
            i16++;
            z11 = true;
        }
        if (P && (rootWindowInsets = getRootWindowInsets()) != null) {
            androidx.core.graphics.d systemGestureInsets = a3.toWindowInsetsCompat(rootWindowInsets).getSystemGestureInsets();
            androidx.customview.widget.d dVar = this.f13607g;
            dVar.setEdgeSize(Math.max(dVar.getDefaultEdgeSize(), systemGestureInsets.left));
            androidx.customview.widget.d dVar2 = this.f13608h;
            dVar2.setEdgeSize(Math.max(dVar2.getDefaultEdgeSize(), systemGestureInsets.right));
        }
        this.f13612l = false;
        this.f13613m = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z10 = this.f13597B != null && q1.getFitsSystemWindows(this);
        int layoutDirection = q1.getLayoutDirection(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z10) {
                    int absoluteGravity = a0.getAbsoluteGravity(fVar.gravity, layoutDirection);
                    if (q1.getFitsSystemWindows(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f13597B;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f13597B;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) fVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (s(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, 1073741824));
                } else {
                    if (!t(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (O) {
                        float elevation = q1.getElevation(childAt);
                        float f10 = this.f13602b;
                        if (elevation != f10) {
                            q1.setElevation(childAt, f10);
                        }
                    }
                    int iK = k(childAt) & 7;
                    boolean z13 = iK == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + n(iK) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f13603c + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((ViewGroup.MarginLayoutParams) fVar).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, ((ViewGroup.MarginLayoutParams) fVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewH;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.openDrawerGravity;
        if (i10 != 0 && (viewH = h(i10)) != null) {
            openDrawer(viewH);
        }
        int i11 = savedState.lockModeLeft;
        if (i11 != 3) {
            setDrawerLockMode(i11, 3);
        }
        int i12 = savedState.lockModeRight;
        if (i12 != 3) {
            setDrawerLockMode(i12, 5);
        }
        int i13 = savedState.lockModeStart;
        if (i13 != 3) {
            setDrawerLockMode(i13, a0.START);
        }
        int i14 = savedState.lockModeEnd;
        if (i14 != 3) {
            setDrawerLockMode(i14, a0.END);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        z();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            f fVar = (f) getChildAt(i10).getLayoutParams();
            int i11 = fVar.f13633c;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                savedState.openDrawerGravity = fVar.gravity;
                break;
            }
        }
        savedState.lockModeLeft = this.f13614n;
        savedState.lockModeRight = this.f13615o;
        savedState.lockModeStart = this.f13616p;
        savedState.lockModeEnd = this.f13617q;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            androidx.customview.widget.d r0 = r6.f13607g
            r0.processTouchEvent(r7)
            androidx.customview.widget.d r0 = r6.f13608h
            r0.processTouchEvent(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5f
            if (r0 == r2) goto L20
            r7 = 3
            if (r0 == r7) goto L1a
            goto L6d
        L1a:
            r6.c(r2)
            r6.f13618r = r1
            goto L6d
        L20:
            float r0 = r7.getX()
            float r7 = r7.getY()
            androidx.customview.widget.d r3 = r6.f13607g
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.findTopChildUnder(r4, r5)
            if (r3 == 0) goto L5a
            boolean r3 = r6.s(r3)
            if (r3 == 0) goto L5a
            float r3 = r6.f13621u
            float r0 = r0 - r3
            float r3 = r6.f13622v
            float r7 = r7 - r3
            androidx.customview.widget.d r3 = r6.f13607g
            int r3 = r3.getTouchSlop()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5a
            android.view.View r7 = r6.i()
            if (r7 == 0) goto L5a
            int r7 = r6.getDrawerLockMode(r7)
            r0 = 2
            if (r7 != r0) goto L5b
        L5a:
            r1 = r2
        L5b:
            r6.c(r1)
            goto L6d
        L5f:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f13621u = r0
            r6.f13622v = r7
            r6.f13618r = r1
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.customview.widget.c
    public void open() {
        openDrawer(a0.START);
    }

    public void openDrawer(@NonNull View view) {
        openDrawer(view, true);
    }

    public final boolean p() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((f) getChildAt(i10).getLayoutParams()).f13632b) {
                return true;
            }
        }
        return false;
    }

    public final boolean q() {
        return j() != null;
    }

    public void removeDrawerListener(@NonNull e eVar) {
        List list;
        if (eVar == null || (list = this.f13620t) == null) {
            return;
        }
        list.remove(eVar);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f13612l) {
            return;
        }
        super.requestLayout();
    }

    public boolean s(View view) {
        return ((f) view.getLayoutParams()).gravity == 0;
    }

    public void setChildInsets(Object obj, boolean z10) {
        this.f13597B = obj;
        this.C = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f10) {
        this.f13602b = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (t(childAt)) {
                q1.setElevation(childAt, this.f13602b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        e eVar2 = this.f13619s;
        if (eVar2 != null) {
            removeDrawerListener(eVar2);
        }
        if (eVar != null) {
            addDrawerListener(eVar);
        }
        this.f13619s = eVar;
    }

    public void setDrawerLockMode(int i10) {
        setDrawerLockMode(i10, 3);
        setDrawerLockMode(i10, 5);
    }

    public void setDrawerShadow(Drawable drawable, int i10) {
        if (O) {
            return;
        }
        if ((i10 & a0.START) == 8388611) {
            this.f13598D = drawable;
        } else if ((i10 & a0.END) == 8388613) {
            this.f13599E = drawable;
        } else if ((i10 & 3) == 3) {
            this.F = drawable;
        } else if ((i10 & 5) != 5) {
            return;
        } else {
            this.G = drawable;
        }
        z();
        invalidate();
    }

    public void setDrawerTitle(int i10, CharSequence charSequence) {
        int absoluteGravity = a0.getAbsoluteGravity(i10, q1.getLayoutDirection(this));
        if (absoluteGravity == 3) {
            this.f13626z = charSequence;
        } else if (absoluteGravity == 5) {
            this.A = charSequence;
        }
    }

    public void setScrimColor(int i10) {
        this.f13604d = i10;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f13623w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f13623w = new ColorDrawable(i10);
        invalidate();
    }

    public boolean t(View view) {
        int absoluteGravity = a0.getAbsoluteGravity(((f) view.getLayoutParams()).gravity, q1.getLayoutDirection(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean u(float f10, float f11, View view) {
        if (this.I == null) {
            this.I = new Rect();
        }
        view.getHitRect(this.I);
        return this.I.contains((int) f10, (int) f11);
    }

    public final void v(Drawable drawable, int i10) {
        if (drawable == null || !w4.a.isAutoMirrored(drawable)) {
            return;
        }
        w4.a.setLayoutDirection(drawable, i10);
    }

    public void w(View view, float f10) {
        float fL = l(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (fL * width));
        if (!b(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        A(view, f10);
    }

    public final Drawable x() {
        int layoutDirection = q1.getLayoutDirection(this);
        if (layoutDirection == 0) {
            Drawable drawable = this.f13598D;
            if (drawable != null) {
                v(drawable, layoutDirection);
                return this.f13598D;
            }
        } else {
            Drawable drawable2 = this.f13599E;
            if (drawable2 != null) {
                v(drawable2, layoutDirection);
                return this.f13599E;
            }
        }
        return this.F;
    }

    public final Drawable y() {
        int layoutDirection = q1.getLayoutDirection(this);
        if (layoutDirection == 0) {
            Drawable drawable = this.f13599E;
            if (drawable != null) {
                v(drawable, layoutDirection);
                return this.f13599E;
            }
        } else {
            Drawable drawable2 = this.f13598D;
            if (drawable2 != null) {
                v(drawable2, layoutDirection);
                return this.f13598D;
            }
        }
        return this.G;
    }

    public final void z() {
        if (O) {
            return;
        }
        this.f13624x = x();
        this.f13625y = y();
    }

    public DrawerLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.drawerLayoutStyle);
    }

    public void closeDrawer(@NonNull View view, boolean z10) {
        if (!t(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f13613m) {
            fVar.f13631a = 0.0f;
            fVar.f13633c = 0;
        } else if (z10) {
            fVar.f13633c |= 4;
            if (b(view, 3)) {
                this.f13607g.smoothSlideViewTo(view, -view.getWidth(), view.getTop());
            } else {
                this.f13608h.smoothSlideViewTo(view, getWidth(), view.getTop());
            }
        } else {
            w(view, 0.0f);
            D(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void openDrawer(@NonNull View view, boolean z10) {
        if (!t(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f13613m) {
            fVar.f13631a = 1.0f;
            fVar.f13633c = 1;
            C(view, true);
            B(view);
        } else if (z10) {
            fVar.f13633c |= 2;
            if (b(view, 3)) {
                this.f13607g.smoothSlideViewTo(view, 0, view.getTop());
            } else {
                this.f13608h.smoothSlideViewTo(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            w(view, 1.0f);
            D(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public DrawerLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f13601a = new d();
        this.f13604d = -1728053248;
        this.f13606f = new Paint();
        this.f13613m = true;
        this.f13614n = 3;
        this.f13615o = 3;
        this.f13616p = 3;
        this.f13617q = 3;
        this.f13598D = null;
        this.f13599E = null;
        this.F = null;
        this.G = null;
        this.K = new a();
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f13603c = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        h hVar = new h(3);
        this.f13609i = hVar;
        h hVar2 = new h(5);
        this.f13610j = hVar2;
        androidx.customview.widget.d dVarCreate = androidx.customview.widget.d.create(this, 1.0f, hVar);
        this.f13607g = dVarCreate;
        dVarCreate.setEdgeTrackingEnabled(1);
        dVarCreate.setMinVelocity(f11);
        hVar.setDragger(dVarCreate);
        androidx.customview.widget.d dVarCreate2 = androidx.customview.widget.d.create(this, 1.0f, hVar2);
        this.f13608h = dVarCreate2;
        dVarCreate2.setEdgeTrackingEnabled(2);
        dVarCreate2.setMinVelocity(f11);
        hVar2.setDragger(dVarCreate2);
        setFocusableInTouchMode(true);
        q1.setImportantForAccessibility(this, 1);
        q1.setAccessibilityDelegate(this, new c());
        setMotionEventSplittingEnabled(false);
        if (q1.getFitsSystemWindows(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(L);
            try {
                this.f13623w = typedArrayObtainStyledAttributes.getDrawable(0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.DrawerLayout, i10, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(R$styleable.DrawerLayout_elevation)) {
                this.f13602b = typedArrayObtainStyledAttributes2.getDimension(R$styleable.DrawerLayout_elevation, 0.0f);
            } else {
                this.f13602b = getResources().getDimension(R$dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f13600H = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setDrawerLockMode(int i10, int i11) {
        View viewH;
        int absoluteGravity = a0.getAbsoluteGravity(i11, q1.getLayoutDirection(this));
        if (i11 == 3) {
            this.f13614n = i10;
        } else if (i11 == 5) {
            this.f13615o = i10;
        } else if (i11 == 8388611) {
            this.f13616p = i10;
        } else if (i11 == 8388613) {
            this.f13617q = i10;
        }
        if (i10 != 0) {
            (absoluteGravity == 3 ? this.f13607g : this.f13608h).cancel();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewH = h(absoluteGravity)) != null) {
                openDrawer(viewH);
                return;
            }
            return;
        }
        View viewH2 = h(absoluteGravity);
        if (viewH2 != null) {
            closeDrawer(viewH2);
        }
    }

    public void setStatusBarBackground(int i10) {
        this.f13623w = i10 != 0 ? ContextCompat.getDrawable(getContext(), i10) : null;
        invalidate();
    }

    public boolean isDrawerVisible(int i10) {
        View viewH = h(i10);
        if (viewH != null) {
            return isDrawerVisible(viewH);
        }
        return false;
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f13631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13633c;
        public int gravity;

        public f(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.gravity = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.M);
            this.gravity = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public f(int i10, int i11) {
            super(i10, i11);
            this.gravity = 0;
        }

        public f(int i10, int i11, int i12) {
            this(i10, i11);
            this.gravity = i12;
        }

        public f(@NonNull f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.gravity = 0;
            this.gravity = fVar.gravity;
        }

        public f(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.gravity = 0;
        }

        public f(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.gravity = 0;
        }
    }

    public boolean isDrawerOpen(int i10) {
        View viewH = h(i10);
        if (viewH != null) {
            return isDrawerOpen(viewH);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int lockModeEnd;
        int lockModeLeft;
        int lockModeRight;
        int lockModeStart;
        int openDrawerGravity;

        public class a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.openDrawerGravity = 0;
            this.openDrawerGravity = parcel.readInt();
            this.lockModeLeft = parcel.readInt();
            this.lockModeRight = parcel.readInt();
            this.lockModeStart = parcel.readInt();
            this.lockModeEnd = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.openDrawerGravity);
            parcel.writeInt(this.lockModeLeft);
            parcel.writeInt(this.lockModeRight);
            parcel.writeInt(this.lockModeStart);
            parcel.writeInt(this.lockModeEnd);
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
            this.openDrawerGravity = 0;
        }
    }

    public void setDrawerShadow(int i10, int i11) {
        setDrawerShadow(ContextCompat.getDrawable(getContext(), i10), i11);
    }

    public int getDrawerLockMode(@NonNull View view) {
        if (t(view)) {
            return getDrawerLockMode(((f) view.getLayoutParams()).gravity);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void setDrawerLockMode(int i10, @NonNull View view) {
        if (t(view)) {
            setDrawerLockMode(i10, ((f) view.getLayoutParams()).gravity);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void closeDrawer(int i10) {
        closeDrawer(i10, true);
    }

    public void closeDrawer(int i10, boolean z10) {
        View viewH = h(i10);
        if (viewH != null) {
            closeDrawer(viewH, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + n(i10));
    }

    public void openDrawer(int i10) {
        openDrawer(i10, true);
    }

    public void openDrawer(int i10, boolean z10) {
        View viewH = h(i10);
        if (viewH != null) {
            openDrawer(viewH, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + n(i10));
    }
}
