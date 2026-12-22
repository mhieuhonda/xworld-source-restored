package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.m0;
import androidx.core.view.accessibility.v0;
import androidx.core.view.q1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import androidx.viewpager2.R$styleable;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewPager2 extends ViewGroup {
    public static final int OFFSCREEN_PAGE_LIMIT_DEFAULT = -1;
    public static final int ORIENTATION_HORIZONTAL = 0;
    public static final int ORIENTATION_VERTICAL = 1;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f15568u = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f15569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f15570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.viewpager2.widget.b f15571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView.i f15574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayoutManager f15575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Parcelable f15577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f15578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r f15579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.viewpager2.widget.e f15580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.viewpager2.widget.b f15581m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.viewpager2.widget.c f15582n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.viewpager2.widget.d f15583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RecyclerView.l f15584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f15585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f15586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f15587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e f15588t;

    public class RecyclerViewImpl extends RecyclerView {
        public RecyclerViewImpl(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f15588t.handlesRvGetAccessibilityClassName() ? ViewPager2.this.f15588t.onRvGetAccessibilityClassName() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f15572d);
            accessibilityEvent.setToIndex(ViewPager2.this.f15572d);
            ViewPager2.this.f15588t.onRvInitializeAccessibilityEvent(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.isUserInputEnabled() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.isUserInputEnabled() && super.onTouchEvent(motionEvent);
        }
    }

    public class a extends g {
        public a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.i
        public void onChanged() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f15573e = true;
            viewPager2.f15580l.l();
        }
    }

    public class b extends i {
        public b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrollStateChanged(int i10) {
            if (i10 == 0) {
                ViewPager2.this.j();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f15572d != i10) {
                viewPager2.f15572d = i10;
                viewPager2.f15588t.onSetNewCurrentItem();
            }
        }
    }

    public class c extends i {
        public c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i10) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f15578j.requestFocus(2);
            }
        }
    }

    public class d implements RecyclerView.q {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onChildViewAttachedToWindow(@NonNull View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) pVar).width != -1 || ((ViewGroup.MarginLayoutParams) pVar).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onChildViewDetachedFromWindow(@NonNull View view) {
        }
    }

    public abstract class e {
        public e() {
        }

        public boolean handlesGetAccessibilityClassName() {
            return false;
        }

        public boolean handlesLmPerformAccessibilityAction(int i10) {
            return false;
        }

        public boolean handlesPerformAccessibilityAction(int i10, Bundle bundle) {
            return false;
        }

        public boolean handlesRvGetAccessibilityClassName() {
            return false;
        }

        public void onAttachAdapter(RecyclerView.Adapter adapter) {
        }

        public void onDetachAdapter(RecyclerView.Adapter adapter) {
        }

        public String onGetAccessibilityClassName() {
            throw new IllegalStateException("Not implemented.");
        }

        public void onInitialize(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
        }

        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        public void onLmInitializeAccessibilityNodeInfo(m0 m0Var) {
        }

        public boolean onLmPerformAccessibilityAction(int i10) {
            throw new IllegalStateException("Not implemented.");
        }

        public boolean onPerformAccessibilityAction(int i10, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        public void onRestorePendingState() {
        }

        public CharSequence onRvGetAccessibilityClassName() {
            throw new IllegalStateException("Not implemented.");
        }

        public void onRvInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        }

        public void onSetLayoutDirection() {
        }

        public void onSetNewCurrentItem() {
        }

        public void onSetOrientation() {
        }

        public void onSetUserInputEnabled() {
        }

        public /* synthetic */ e(ViewPager2 viewPager2, a aVar) {
            this();
        }
    }

    public class f extends e {
        public f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean handlesLmPerformAccessibilityAction(int i10) {
            return (i10 == 8192 || i10 == 4096) && !ViewPager2.this.isUserInputEnabled();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean handlesRvGetAccessibilityClassName() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onLmInitializeAccessibilityNodeInfo(@NonNull m0 m0Var) {
            if (ViewPager2.this.isUserInputEnabled()) {
                return;
            }
            m0Var.removeAction(m0.a.ACTION_SCROLL_BACKWARD);
            m0Var.removeAction(m0.a.ACTION_SCROLL_FORWARD);
            m0Var.setScrollable(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean onLmPerformAccessibilityAction(int i10) {
            if (handlesLmPerformAccessibilityAction(i10)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public CharSequence onRvGetAccessibilityClassName() {
            if (handlesRvGetAccessibilityClassName()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    public static abstract class g extends RecyclerView.i {
        public g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeChanged(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeInserted(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeRemoved(int i10, int i11) {
            onChanged();
        }

        public /* synthetic */ g(a aVar) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void onItemRangeChanged(int i10, int i11, Object obj) {
            onChanged();
        }
    }

    public class h extends LinearLayoutManager {
        public h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(@NonNull RecyclerView.z zVar, @NonNull int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(zVar, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.v vVar, @NonNull RecyclerView.z zVar, @NonNull m0 m0Var) {
            super.onInitializeAccessibilityNodeInfo(vVar, zVar, m0Var);
            ViewPager2.this.f15588t.onLmInitializeAccessibilityNodeInfo(m0Var);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean performAccessibilityAction(@NonNull RecyclerView.v vVar, @NonNull RecyclerView.z zVar, int i10, Bundle bundle) {
            return ViewPager2.this.f15588t.handlesLmPerformAccessibilityAction(i10) ? ViewPager2.this.f15588t.onLmPerformAccessibilityAction(i10) : super.performAccessibilityAction(vVar, zVar, i10, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
            return false;
        }
    }

    public static abstract class i {
        public void onPageScrollStateChanged(int i10) {
        }

        public void onPageScrolled(int i10, float f10, int i11) {
        }

        public void onPageSelected(int i10) {
        }
    }

    public class j extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v0 f15597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final v0 f15598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView.i f15599d;

        public class a implements v0 {
            public a() {
            }

            @Override // androidx.core.view.accessibility.v0
            public boolean perform(@NonNull View view, v0.a aVar) {
                j.this.c(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        public class b implements v0 {
            public b() {
            }

            @Override // androidx.core.view.accessibility.v0
            public boolean perform(@NonNull View view, v0.a aVar) {
                j.this.c(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        public class c extends g {
            public c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.i
            public void onChanged() {
                j.this.d();
            }
        }

        public j() {
            super(ViewPager2.this, null);
            this.f15597b = new a();
            this.f15598c = new b();
        }

        public final void a(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            int itemCount2;
            if (ViewPager2.this.getAdapter() == null) {
                itemCount = 0;
                itemCount2 = 0;
            } else if (ViewPager2.this.getOrientation() == 1) {
                itemCount = ViewPager2.this.getAdapter().getItemCount();
                itemCount2 = 0;
            } else {
                itemCount2 = ViewPager2.this.getAdapter().getItemCount();
                itemCount = 0;
            }
            m0.wrap(accessibilityNodeInfo).setCollectionInfo(m0.e.obtain(itemCount, itemCount2, false, 0));
        }

        public final void b(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            RecyclerView.Adapter adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.isUserInputEnabled()) {
                return;
            }
            if (ViewPager2.this.f15572d > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.f15572d < itemCount - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        public void c(int i10) {
            if (ViewPager2.this.isUserInputEnabled()) {
                ViewPager2.this.f(i10, true);
            }
        }

        public void d() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i10 = R.id.accessibilityActionPageLeft;
            q1.removeAccessibilityAction(viewPager2, R.id.accessibilityActionPageLeft);
            q1.removeAccessibilityAction(viewPager2, R.id.accessibilityActionPageRight);
            q1.removeAccessibilityAction(viewPager2, R.id.accessibilityActionPageUp);
            q1.removeAccessibilityAction(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.isUserInputEnabled()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f15572d < itemCount - 1) {
                    q1.replaceAccessibilityAction(viewPager2, new m0.a(R.id.accessibilityActionPageDown, null), null, this.f15597b);
                }
                if (ViewPager2.this.f15572d > 0) {
                    q1.replaceAccessibilityAction(viewPager2, new m0.a(R.id.accessibilityActionPageUp, null), null, this.f15598c);
                    return;
                }
                return;
            }
            boolean zC = ViewPager2.this.c();
            int i11 = zC ? 16908360 : 16908361;
            if (zC) {
                i10 = 16908361;
            }
            if (ViewPager2.this.f15572d < itemCount - 1) {
                q1.replaceAccessibilityAction(viewPager2, new m0.a(i11, null), null, this.f15597b);
            }
            if (ViewPager2.this.f15572d > 0) {
                q1.replaceAccessibilityAction(viewPager2, new m0.a(i10, null), null, this.f15598c);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean handlesGetAccessibilityClassName() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean handlesPerformAccessibilityAction(int i10, Bundle bundle) {
            return i10 == 8192 || i10 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onAttachAdapter(RecyclerView.Adapter adapter) {
            d();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(this.f15599d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onDetachAdapter(RecyclerView.Adapter adapter) {
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.f15599d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public String onGetAccessibilityClassName() {
            if (handlesGetAccessibilityClassName()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onInitialize(@NonNull androidx.viewpager2.widget.b bVar, @NonNull RecyclerView recyclerView) {
            q1.setImportantForAccessibility(recyclerView, 2);
            this.f15599d = new c();
            if (q1.getImportantForAccessibility(ViewPager2.this) == 0) {
                q1.setImportantForAccessibility(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            a(accessibilityNodeInfo);
            b(accessibilityNodeInfo);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean onPerformAccessibilityAction(int i10, Bundle bundle) {
            if (!handlesPerformAccessibilityAction(i10, bundle)) {
                throw new IllegalStateException();
            }
            c(i10 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onRestorePendingState() {
            d();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onRvInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(onGetAccessibilityClassName());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onSetLayoutDirection() {
            d();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onSetNewCurrentItem() {
            d();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onSetOrientation() {
            d();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void onSetUserInputEnabled() {
            d();
        }
    }

    public interface k {
    }

    public class l extends r {
        public l() {
        }

        @Override // androidx.recyclerview.widget.r, androidx.recyclerview.widget.v
        public View findSnapView(RecyclerView.o oVar) {
            if (ViewPager2.this.isFakeDragging()) {
                return null;
            }
            return super.findSnapView(oVar);
        }
    }

    public static class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RecyclerView f15606b;

        public m(int i10, RecyclerView recyclerView) {
            this.f15605a = i10;
            this.f15606b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15606b.smoothScrollToPosition(this.f15605a);
        }
    }

    public ViewPager2(@NonNull Context context) {
        super(context);
        this.f15569a = new Rect();
        this.f15570b = new Rect();
        this.f15571c = new androidx.viewpager2.widget.b(3);
        this.f15573e = false;
        this.f15574f = new a();
        this.f15576h = -1;
        this.f15584p = null;
        this.f15585q = false;
        this.f15586r = true;
        this.f15587s = -1;
        b(context, null);
    }

    public final RecyclerView.q a() {
        return new d();
    }

    public void addItemDecoration(@NonNull RecyclerView.n nVar) {
        this.f15578j.addItemDecoration(nVar);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        this.f15588t = f15568u ? new j() : new f();
        RecyclerViewImpl recyclerViewImpl = new RecyclerViewImpl(context);
        this.f15578j = recyclerViewImpl;
        recyclerViewImpl.setId(q1.generateViewId());
        this.f15578j.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.f15575g = hVar;
        this.f15578j.setLayoutManager(hVar);
        this.f15578j.setScrollingTouchSlop(1);
        g(context, attributeSet);
        this.f15578j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f15578j.addOnChildAttachStateChangeListener(a());
        androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e(this);
        this.f15580l = eVar;
        this.f15582n = new androidx.viewpager2.widget.c(this, eVar, this.f15578j);
        l lVar = new l();
        this.f15579k = lVar;
        lVar.attachToRecyclerView(this.f15578j);
        this.f15578j.addOnScrollListener(this.f15580l);
        androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(3);
        this.f15581m = bVar;
        this.f15580l.p(bVar);
        b bVar2 = new b();
        c cVar = new c();
        this.f15581m.a(bVar2);
        this.f15581m.a(cVar);
        this.f15588t.onInitialize(this.f15581m, this.f15578j);
        this.f15581m.a(this.f15571c);
        androidx.viewpager2.widget.d dVar = new androidx.viewpager2.widget.d(this.f15575g);
        this.f15583o = dVar;
        this.f15581m.a(dVar);
        RecyclerView recyclerView = this.f15578j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    public boolean beginFakeDrag() {
        return this.f15582n.b();
    }

    public boolean c() {
        return this.f15575g.getLayoutDirection() == 1;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f15578j.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.f15578j.canScrollVertically(i10);
    }

    public final void d(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f15574f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i10 = ((SavedState) parcelable).mRecyclerViewId;
            sparseArray.put(this.f15578j.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        RecyclerView.Adapter adapter;
        if (this.f15576h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f15577i;
        if (parcelable != null) {
            if (adapter instanceof j6.c) {
                ((j6.c) adapter).restoreState(parcelable);
            }
            this.f15577i = null;
        }
        int iMax = Math.max(0, Math.min(this.f15576h, adapter.getItemCount() - 1));
        this.f15572d = iMax;
        this.f15576h = -1;
        this.f15578j.scrollToPosition(iMax);
        this.f15588t.onRestorePendingState();
    }

    public boolean endFakeDrag() {
        return this.f15582n.d();
    }

    public void f(int i10, boolean z10) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f15576h != -1) {
                this.f15576h = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), adapter.getItemCount() - 1);
        if (iMin == this.f15572d && this.f15580l.i()) {
            return;
        }
        int i11 = this.f15572d;
        if (iMin == i11 && z10) {
            return;
        }
        double dE = i11;
        this.f15572d = iMin;
        this.f15588t.onSetNewCurrentItem();
        if (!this.f15580l.i()) {
            dE = this.f15580l.e();
        }
        this.f15580l.n(iMin, z10);
        if (!z10) {
            this.f15578j.scrollToPosition(iMin);
            return;
        }
        double d10 = iMin;
        if (Math.abs(d10 - dE) <= 3.0d) {
            this.f15578j.smoothScrollToPosition(iMin);
            return;
        }
        this.f15578j.scrollToPosition(d10 > dE ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f15578j;
        recyclerView.post(new m(iMin, recyclerView));
    }

    public boolean fakeDragBy(@SuppressLint({"SupportAnnotationUsage"}) float f10) {
        return this.f15582n.e(f10);
    }

    public final void g(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ViewPager2);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, R$styleable.ViewPager2, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(R$styleable.ViewPager2_android_orientation, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f15588t.handlesGetAccessibilityClassName() ? this.f15588t.onGetAccessibilityClassName() : super.getAccessibilityClassName();
    }

    public RecyclerView.Adapter getAdapter() {
        return this.f15578j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f15572d;
    }

    @NonNull
    public RecyclerView.n getItemDecorationAt(int i10) {
        return this.f15578j.getItemDecorationAt(i10);
    }

    public int getItemDecorationCount() {
        return this.f15578j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f15587s;
    }

    public int getOrientation() {
        return this.f15575g.getOrientation();
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f15578j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f15580l.f();
    }

    public void h() {
        View viewFindSnapView = this.f15579k.findSnapView(this.f15575g);
        if (viewFindSnapView == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = this.f15579k.calculateDistanceToFinalSnap(this.f15575g, viewFindSnapView);
        int i10 = iArrCalculateDistanceToFinalSnap[0];
        if (i10 == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
            return;
        }
        this.f15578j.smoothScrollBy(i10, iArrCalculateDistanceToFinalSnap[1]);
    }

    public final void i(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.f15574f);
        }
    }

    public void invalidateItemDecorations() {
        this.f15578j.invalidateItemDecorations();
    }

    public boolean isFakeDragging() {
        return this.f15582n.f();
    }

    public boolean isUserInputEnabled() {
        return this.f15586r;
    }

    public void j() {
        r rVar = this.f15579k;
        if (rVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewFindSnapView = rVar.findSnapView(this.f15575g);
        if (viewFindSnapView == null) {
            return;
        }
        int position = this.f15575g.getPosition(viewFindSnapView);
        if (position != this.f15572d && getScrollState() == 0) {
            this.f15581m.onPageSelected(position);
        }
        this.f15573e = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f15588t.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f15578j.getMeasuredWidth();
        int measuredHeight = this.f15578j.getMeasuredHeight();
        this.f15569a.left = getPaddingLeft();
        this.f15569a.right = (i12 - i10) - getPaddingRight();
        this.f15569a.top = getPaddingTop();
        this.f15569a.bottom = (i13 - i11) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f15569a, this.f15570b);
        RecyclerView recyclerView = this.f15578j;
        Rect rect = this.f15570b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f15573e) {
            j();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        measureChild(this.f15578j, i10, i11);
        int measuredWidth = this.f15578j.getMeasuredWidth();
        int measuredHeight = this.f15578j.getMeasuredHeight();
        int measuredState = this.f15578j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f15576h = savedState.mCurrentItem;
        this.f15577i = savedState.mAdapterState;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mRecyclerViewId = this.f15578j.getId();
        int i10 = this.f15576h;
        if (i10 == -1) {
            i10 = this.f15572d;
        }
        savedState.mCurrentItem = i10;
        Parcelable parcelable = this.f15577i;
        if (parcelable != null) {
            savedState.mAdapterState = parcelable;
            return savedState;
        }
        Object adapter = this.f15578j.getAdapter();
        if (adapter instanceof j6.c) {
            savedState.mAdapterState = ((j6.c) adapter).saveState();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        return this.f15588t.handlesPerformAccessibilityAction(i10, bundle) ? this.f15588t.onPerformAccessibilityAction(i10, bundle) : super.performAccessibilityAction(i10, bundle);
    }

    public void registerOnPageChangeCallback(@NonNull i iVar) {
        this.f15571c.a(iVar);
    }

    public void removeItemDecoration(@NonNull RecyclerView.n nVar) {
        this.f15578j.removeItemDecoration(nVar);
    }

    public void removeItemDecorationAt(int i10) {
        this.f15578j.removeItemDecorationAt(i10);
    }

    public void requestTransform() {
        this.f15583o.a();
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f15578j.getAdapter();
        this.f15588t.onDetachAdapter(adapter2);
        i(adapter2);
        this.f15578j.setAdapter(adapter);
        this.f15572d = 0;
        e();
        this.f15588t.onAttachAdapter(adapter);
        d(adapter);
    }

    public void setCurrentItem(int i10) {
        setCurrentItem(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f15588t.onSetLayoutDirection();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f15587s = i10;
        this.f15578j.requestLayout();
    }

    public void setOrientation(int i10) {
        this.f15575g.setOrientation(i10);
        this.f15588t.onSetOrientation();
    }

    public void setPageTransformer(k kVar) {
        if (kVar != null) {
            if (!this.f15585q) {
                this.f15584p = this.f15578j.getItemAnimator();
                this.f15585q = true;
            }
            this.f15578j.setItemAnimator(null);
        } else if (this.f15585q) {
            this.f15578j.setItemAnimator(this.f15584p);
            this.f15584p = null;
            this.f15585q = false;
        }
        this.f15583o.a();
        if (kVar == null) {
            return;
        }
        this.f15583o.b(kVar);
        requestTransform();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f15586r = z10;
        this.f15588t.onSetUserInputEnabled();
    }

    public void unregisterOnPageChangeCallback(@NonNull i iVar) {
        this.f15571c.b(iVar);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        Parcelable mAdapterState;
        int mCurrentItem;
        int mRecyclerViewId;

        public static class a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new SavedState(parcel, classLoader) : new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, (ClassLoader) null);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            readValues(parcel, classLoader);
        }

        private void readValues(Parcel parcel, ClassLoader classLoader) {
            this.mRecyclerViewId = parcel.readInt();
            this.mCurrentItem = parcel.readInt();
            this.mAdapterState = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.mRecyclerViewId);
            parcel.writeInt(this.mCurrentItem);
            parcel.writeParcelable(this.mAdapterState, i10);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            readValues(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public void addItemDecoration(@NonNull RecyclerView.n nVar, int i10) {
        this.f15578j.addItemDecoration(nVar, i10);
    }

    public void setCurrentItem(int i10, boolean z10) {
        if (isFakeDragging()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        f(i10, z10);
    }

    public ViewPager2(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15569a = new Rect();
        this.f15570b = new Rect();
        this.f15571c = new androidx.viewpager2.widget.b(3);
        this.f15573e = false;
        this.f15574f = new a();
        this.f15576h = -1;
        this.f15584p = null;
        this.f15585q = false;
        this.f15586r = true;
        this.f15587s = -1;
        b(context, attributeSet);
    }

    public ViewPager2(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f15569a = new Rect();
        this.f15570b = new Rect();
        this.f15571c = new androidx.viewpager2.widget.b(3);
        this.f15573e = false;
        this.f15574f = new a();
        this.f15576h = -1;
        this.f15584p = null;
        this.f15585q = false;
        this.f15586r = true;
        this.f15587s = -1;
        b(context, attributeSet);
    }

    public ViewPager2(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f15569a = new Rect();
        this.f15570b = new Rect();
        this.f15571c = new androidx.viewpager2.widget.b(3);
        this.f15573e = false;
        this.f15574f = new a();
        this.f15576h = -1;
        this.f15584p = null;
        this.f15585q = false;
        this.f15586r = true;
        this.f15587s = -1;
        b(context, attributeSet);
    }
}
