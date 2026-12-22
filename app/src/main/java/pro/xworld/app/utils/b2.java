package pro.xworld.app.utils;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f41424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a2 f41425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f41426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f41427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f41428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f41429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f41430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f41431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView.o f41432i;

    public static final class a extends RecyclerView.t {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i10);
            if (b2.this.getLayoutManager() == null) {
                b2.this.setLayoutManager(recyclerView.getLayoutManager());
            }
            if (i10 == 0 || i10 == 1) {
                if (b2.this.getLayoutManager() != null) {
                    if (b2.this.getLayoutManager() instanceof LinearLayoutManager) {
                        RecyclerView.o layoutManager = b2.this.getLayoutManager();
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        b2.this.f41428e = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition()) : null;
                        b2.this.f41429f = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition()) : null;
                    } else if (b2.this.getLayoutManager() instanceof StaggeredGridLayoutManager) {
                        RecyclerView.o layoutManager2 = b2.this.getLayoutManager();
                        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager2 instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager2 : null;
                        int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager != null ? staggeredGridLayoutManager.findLastVisibleItemPositions(new int[staggeredGridLayoutManager != null ? staggeredGridLayoutManager.getSpanCount() : 2]) : null;
                        if (iArrFindLastVisibleItemPositions != null) {
                            b2.this.f41429f = Integer.valueOf(iArrFindLastVisibleItemPositions[iArrFindLastVisibleItemPositions.length - 1]);
                        }
                    }
                }
                b2.this.f41431h = false;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            a2 a2Var;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (b2.this.getLayoutManager() == null) {
                b2.this.setLayoutManager(recyclerView.getLayoutManager());
            }
            if (b2.this.getLayoutManager() == null) {
                return;
            }
            if (b2.this.getLayoutManager() instanceof LinearLayoutManager) {
                b2 b2Var = b2.this;
                RecyclerView.o layoutManager = b2Var.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                b2Var.f41429f = Integer.valueOf(((LinearLayoutManager) layoutManager).findLastVisibleItemPosition());
            } else if (b2.this.getLayoutManager() instanceof StaggeredGridLayoutManager) {
                RecyclerView.o layoutManager2 = b2.this.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                RecyclerView.o layoutManager3 = b2.this.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager3, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                int[] iArrFindLastVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager2).findLastVisibleItemPositions(new int[((StaggeredGridLayoutManager) layoutManager3).getSpanCount()]);
                if (iArrFindLastVisibleItemPositions != null) {
                    b2.this.f41429f = Integer.valueOf(iArrFindLastVisibleItemPositions[iArrFindLastVisibleItemPositions.length - 1]);
                }
            }
            if (b2.this.f41429f == null) {
                return;
            }
            Integer num = b2.this.f41429f;
            Intrinsics.checkNotNull(num);
            if (num.intValue() >= b2.this.f41426c) {
                if (b2.this.f41430g) {
                    return;
                }
                b2.this.f41430g = true;
                if (b2.this.f41431h || (a2Var = b2.this.f41425b) == null) {
                    return;
                }
                a2Var.onScrollBottom();
                return;
            }
            if (b2.this.f41430g) {
                b2.this.f41430g = false;
                a2 a2Var2 = b2.this.f41425b;
                if (a2Var2 != null) {
                    a2Var2.onScrollTop();
                }
            }
        }
    }

    public b2() {
        this(null, null, 0, 0, 15, null);
    }

    public final Integer getFirstVisiblePosition() {
        return this.f41428e;
    }

    public final int getLastVisiblePosition() {
        Integer num = this.f41429f;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final RecyclerView.o getLayoutManager() {
        return this.f41432i;
    }

    public final void scrollToTop() {
        this.f41431h = true;
        this.f41430g = false;
        Integer num = this.f41429f;
        if ((num != null ? num.intValue() : 0) > this.f41427d) {
            RecyclerView recyclerView = this.f41424a;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
        } else {
            RecyclerView recyclerView2 = this.f41424a;
            if (recyclerView2 != null) {
                recyclerView2.smoothScrollToPosition(0);
            }
        }
        a2 a2Var = this.f41425b;
        if (a2Var != null) {
            a2Var.onClickScrollTop();
        }
    }

    public final void setLayoutManager(RecyclerView.o oVar) {
        this.f41432i = oVar;
    }

    public b2(RecyclerView recyclerView, a2 a2Var, int i10, int i11) {
        this.f41424a = recyclerView;
        this.f41425b = a2Var;
        this.f41426c = i10;
        this.f41427d = i11;
        this.f41428e = 0;
        this.f41429f = 0;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new a());
        }
    }

    public /* synthetic */ b2(RecyclerView recyclerView, a2 a2Var, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : recyclerView, (i12 & 2) != 0 ? null : a2Var, (i12 & 4) != 0 ? 6 : i10, (i12 & 8) != 0 ? 10 : i11);
    }
}
