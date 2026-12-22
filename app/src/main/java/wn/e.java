package wn;

import android.graphics.Color;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f47609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView.Adapter f47610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f47611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47612d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclerView f47613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.Adapter f47614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f47615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47616d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f47617e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f47618f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f47619g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f47620h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f47621i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f47622j;

        public a(@NotNull RecyclerView recyclerView) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            this.f47613a = recyclerView;
            this.f47615c = true;
            this.f47616d = 10;
            this.f47617e = R$layout.layout_default_item_skeleton;
            this.f47620h = 1000;
            this.f47621i = 20;
            this.f47622j = true;
            this.f47619g = Color.parseColor("#FAFAFA");
        }

        @NotNull
        public final a adapter(RecyclerView.Adapter adapter) {
            this.f47614b = adapter;
            return this;
        }

        @NotNull
        public final a angle(int i10) {
            this.f47621i = i10;
            return this;
        }

        @NotNull
        public final a color(int i10) {
            this.f47619g = ContextCompat.getColor(this.f47613a.getContext(), i10);
            return this;
        }

        @NotNull
        public final a count(int i10) {
            this.f47616d = i10;
            return this;
        }

        @NotNull
        public final a duration(int i10) {
            this.f47620h = i10;
            return this;
        }

        @NotNull
        public final a frozen(boolean z10) {
            this.f47622j = z10;
            return this;
        }

        public final RecyclerView.Adapter getActualAdapter() {
            return this.f47614b;
        }

        public final int getItemCount() {
            return this.f47616d;
        }

        public final int getItemResID() {
            return this.f47617e;
        }

        public final int[] getItemsResIDArray() {
            return this.f47618f;
        }

        @NotNull
        public final RecyclerView getRecyclerView() {
            return this.f47613a;
        }

        public final int getShimmerAngle() {
            return this.f47621i;
        }

        public final int getShimmerColor() {
            return this.f47619g;
        }

        public final int getShimmerDuration() {
            return this.f47620h;
        }

        public final boolean isFrozen() {
            return this.f47622j;
        }

        public final boolean isShimmer() {
            return this.f47615c;
        }

        @NotNull
        public final a load(int i10) {
            this.f47617e = i10;
            return this;
        }

        @NotNull
        public final a loadArrayOfLayouts(@NotNull int[] skeletonLayoutResIDs) {
            Intrinsics.checkNotNullParameter(skeletonLayoutResIDs, "skeletonLayoutResIDs");
            this.f47618f = skeletonLayoutResIDs;
            return this;
        }

        public final void setActualAdapter(RecyclerView.Adapter adapter) {
            this.f47614b = adapter;
        }

        public final void setFrozen(boolean z10) {
            this.f47622j = z10;
        }

        public final void setItemCount(int i10) {
            this.f47616d = i10;
        }

        public final void setItemResID(int i10) {
            this.f47617e = i10;
        }

        public final void setItemsResIDArray(int[] iArr) {
            this.f47618f = iArr;
        }

        public final void setShimmer(boolean z10) {
            this.f47615c = z10;
        }

        public final void setShimmerAngle(int i10) {
            this.f47621i = i10;
        }

        public final void setShimmerColor(int i10) {
            this.f47619g = i10;
        }

        public final void setShimmerDuration(int i10) {
            this.f47620h = i10;
        }

        @NotNull
        public final a shimmer(boolean z10) {
            this.f47615c = z10;
            return this;
        }

        @NotNull
        public final e show() {
            e eVar = new e(this, null);
            eVar.show();
            return eVar;
        }
    }

    public /* synthetic */ e(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // wn.d
    public void hide() {
        this.f47609a.setAdapter(this.f47610b);
    }

    @Override // wn.d
    public void show() {
        this.f47609a.setAdapter(this.f47611c);
        if (this.f47609a.isComputingLayout() || !this.f47612d) {
            return;
        }
        this.f47609a.suppressLayout(true);
    }

    public e(a aVar) {
        this.f47609a = aVar.getRecyclerView();
        this.f47610b = aVar.getActualAdapter();
        c cVar = new c();
        this.f47611c = cVar;
        cVar.setItemCount(aVar.getItemCount());
        cVar.setLayoutReference(aVar.getItemResID());
        cVar.setArrayOfLayoutReferences(aVar.getItemsResIDArray());
        cVar.shimmer(aVar.isShimmer());
        cVar.setShimmerColor(aVar.getShimmerColor());
        cVar.setShimmerAngle(aVar.getShimmerAngle());
        cVar.setShimmerDuration(aVar.getShimmerDuration());
        this.f47612d = aVar.isFrozen();
    }
}
