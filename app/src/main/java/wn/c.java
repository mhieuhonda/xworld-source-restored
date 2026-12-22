package wn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.skeleton.ShimmerLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f47603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f47605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47607g;

    public final class a extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f47608a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull c cVar, LayoutInflater inflater, ViewGroup viewGroup, int i10) {
            super(inflater.inflate(R$layout.layout_shimmer, viewGroup, false));
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            this.f47608a = cVar;
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) view;
            View viewInflate = inflater.inflate(i10, viewGroup2, false);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            if (layoutParams != null) {
                viewGroup2.setLayoutParams(layoutParams);
            }
            viewGroup2.addView(viewInflate);
        }
    }

    public static final class b extends RecyclerView.c0 {
        public b(View view) {
            super(view);
        }
    }

    public final boolean a() {
        int[] iArr = this.f47603c;
        if (iArr != null) {
            if (!(iArr.length == 0)) {
                return true;
            }
        }
        return false;
    }

    public final int b(int i10) {
        if (!a()) {
            return this.f47602b;
        }
        int[] iArr = this.f47603c;
        Intrinsics.checkNotNull(iArr);
        int[] iArr2 = this.f47603c;
        Intrinsics.checkNotNull(iArr2);
        return iArr[i10 % iArr2.length];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f47601a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return a() ? b(i10) : super.getItemViewType(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.c0 holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.f47605e) {
            View view = holder.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type pro.xworld.app.views.skeleton.ShimmerLayout");
            ShimmerLayout shimmerLayout = (ShimmerLayout) view;
            shimmerLayout.setShimmerAnimationDuration(this.f47606f);
            shimmerLayout.setShimmerAngle(this.f47607g);
            shimmerLayout.setShimmerColor(this.f47604d);
            shimmerLayout.startShimmerAnimation();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.c0 onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (a()) {
            this.f47602b = i10;
        }
        if (!this.f47605e) {
            return new b(layoutInflaterFrom.inflate(this.f47602b, parent, false));
        }
        Intrinsics.checkNotNull(layoutInflaterFrom);
        return new a(this, layoutInflaterFrom, parent, this.f47602b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NotNull RecyclerView.c0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        try {
            View view = holder.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type pro.xworld.app.views.skeleton.ShimmerLayout");
            ((ShimmerLayout) view).stopShimmerAnimation();
        } catch (Exception unused) {
        }
    }

    public final void setArrayOfLayoutReferences(int[] iArr) {
        this.f47603c = iArr;
    }

    public final void setItemCount(int i10) {
        this.f47601a = i10;
    }

    public final void setLayoutReference(int i10) {
        this.f47602b = i10;
    }

    public final void setShimmerAngle(int i10) {
        this.f47607g = i10;
    }

    public final void setShimmerColor(int i10) {
        this.f47604d = i10;
    }

    public final void setShimmerDuration(int i10) {
        this.f47606f = i10;
    }

    public final void shimmer(boolean z10) {
        this.f47605e = z10;
    }
}
