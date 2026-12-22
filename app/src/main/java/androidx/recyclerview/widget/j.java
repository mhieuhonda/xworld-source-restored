package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f14915e = new ThreadLocal();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Comparator f14916f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14919c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f14917a = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f14920d = new ArrayList();

    public class a implements Comparator {
        @Override // java.util.Comparator
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.view;
            if ((recyclerView == null) != (cVar2.view == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.immediate;
            if (z10 != cVar2.immediate) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.viewVelocity - cVar.viewVelocity;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.distanceToItem - cVar2.distanceToItem;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    public static class b implements RecyclerView.o.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f14923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14924d;

        public void a() {
            int[] iArr = this.f14923c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f14924d = 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void addPosition(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f14924d;
            int i13 = i12 * 2;
            int[] iArr = this.f14923c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f14923c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f14923c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f14923c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f14924d++;
        }

        public void b(RecyclerView recyclerView, boolean z10) {
            this.f14924d = 0;
            int[] iArr = this.f14923c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || oVar == null || !oVar.isItemPrefetchEnabled()) {
                return;
            }
            if (z10) {
                if (!recyclerView.mAdapterHelper.m()) {
                    oVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                oVar.collectAdjacentPrefetchPositions(this.f14921a, this.f14922b, recyclerView.mState, this);
            }
            int i10 = this.f14924d;
            if (i10 > oVar.mPrefetchMaxCountObserved) {
                oVar.mPrefetchMaxCountObserved = i10;
                oVar.mPrefetchMaxObservedInInitialPrefetch = z10;
                recyclerView.mRecycler.E();
            }
        }

        public boolean c(int i10) {
            if (this.f14923c != null) {
                int i11 = this.f14924d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f14923c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void d(int i10, int i11) {
            this.f14921a = i10;
            this.f14922b = i11;
        }
    }

    public static class c {
        public int distanceToItem;
        public boolean immediate;
        public int position;
        public RecyclerView view;
        public int viewVelocity;

        public void clear() {
            this.immediate = false;
            this.viewVelocity = 0;
            this.distanceToItem = 0;
            this.view = null;
            this.position = 0;
        }
    }

    public static boolean d(RecyclerView recyclerView, int i10) {
        int iJ = recyclerView.mChildHelper.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            RecyclerView.c0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.i(i11));
            if (childViewHolderInt.mPosition == i10 && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        c cVar;
        int size = this.f14917a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = (RecyclerView) this.f14917a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.b(recyclerView, false);
                i10 += recyclerView.mPrefetchRegistry.f14924d;
            }
        }
        this.f14920d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f14917a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int iAbs = Math.abs(bVar.f14921a) + Math.abs(bVar.f14922b);
                for (int i14 = 0; i14 < bVar.f14924d * 2; i14 += 2) {
                    if (i12 >= this.f14920d.size()) {
                        cVar = new c();
                        this.f14920d.add(cVar);
                    } else {
                        cVar = (c) this.f14920d.get(i12);
                    }
                    int[] iArr = bVar.f14923c;
                    int i15 = iArr[i14 + 1];
                    cVar.immediate = i15 <= iAbs;
                    cVar.viewVelocity = iAbs;
                    cVar.distanceToItem = i15;
                    cVar.view = recyclerView2;
                    cVar.position = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f14920d, f14916f);
    }

    public void add(RecyclerView recyclerView) {
        this.f14917a.add(recyclerView);
    }

    public final void b(c cVar, long j10) {
        RecyclerView.c0 c0VarH = h(cVar.view, cVar.position, cVar.immediate ? LongCompanionObject.MAX_VALUE : j10);
        if (c0VarH == null || c0VarH.mNestedRecyclerView == null || !c0VarH.isBound() || c0VarH.isInvalid()) {
            return;
        }
        g(c0VarH.mNestedRecyclerView.get(), j10);
    }

    public final void c(long j10) {
        for (int i10 = 0; i10 < this.f14920d.size(); i10++) {
            c cVar = (c) this.f14920d.get(i10);
            if (cVar.view == null) {
                return;
            }
            b(cVar, j10);
            cVar.clear();
        }
    }

    public void e(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f14918b == 0) {
            this.f14918b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.d(i10, i11);
    }

    public void f(long j10) {
        a();
        c(j10);
    }

    public final void g(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.j() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        b bVar = recyclerView.mPrefetchRegistry;
        bVar.b(recyclerView, true);
        if (bVar.f14924d != 0) {
            try {
                androidx.core.os.v.beginSection("RV Nested Prefetch");
                recyclerView.mState.b(recyclerView.mAdapter);
                for (int i10 = 0; i10 < bVar.f14924d * 2; i10 += 2) {
                    h(recyclerView, bVar.f14923c[i10], j10);
                }
            } finally {
                androidx.core.os.v.endSection();
            }
        }
    }

    public final RecyclerView.c0 h(RecyclerView recyclerView, int i10, long j10) {
        if (d(recyclerView, i10)) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.c0 c0VarC = vVar.C(i10, false, j10);
            if (c0VarC != null) {
                if (!c0VarC.isBound() || c0VarC.isInvalid()) {
                    vVar.a(c0VarC, false);
                } else {
                    vVar.recycleView(c0VarC.itemView);
                }
            }
            recyclerView.onExitLayoutOrScroll(false);
            return c0VarC;
        } catch (Throwable th2) {
            recyclerView.onExitLayoutOrScroll(false);
            throw th2;
        }
    }

    public void remove(RecyclerView recyclerView) {
        this.f14917a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.os.v.beginSection("RV Prefetch");
            if (!this.f14917a.isEmpty()) {
                int size = this.f14917a.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = (RecyclerView) this.f14917a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    f(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f14919c);
                }
            }
        } finally {
            this.f14918b = 0L;
            androidx.core.os.v.endSection();
        }
    }
}
