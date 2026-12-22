package wn;

import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.skeleton.ShimmerLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements d {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f47623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f47624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f47626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f47627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f47629g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f47630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f47632c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47633d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f47634e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f47635f;

        public a(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f47630a = view;
            this.f47632c = true;
            this.f47634e = 1000;
            this.f47635f = 20;
            this.f47633d = Color.parseColor("#FAFAFA");
        }

        @NotNull
        public final a angle(int i10) {
            this.f47635f = i10;
            return this;
        }

        @NotNull
        public final a color(int i10) {
            this.f47633d = ContextCompat.getColor(this.f47630a.getContext(), i10);
            return this;
        }

        @NotNull
        public final a duration(int i10) {
            this.f47634e = i10;
            return this;
        }

        public final int getShimmerAngle() {
            return this.f47635f;
        }

        public final int getShimmerColor() {
            return this.f47633d;
        }

        public final int getShimmerDuration() {
            return this.f47634e;
        }

        public final int getSkeletonLayoutResID() {
            return this.f47631b;
        }

        @NotNull
        public final View getView() {
            return this.f47630a;
        }

        public final boolean isShimmer() {
            return this.f47632c;
        }

        @NotNull
        public final a load(int i10) {
            this.f47631b = i10;
            return this;
        }

        public final void setShimmer(boolean z10) {
            this.f47632c = z10;
        }

        public final void setShimmerAngle(int i10) {
            this.f47635f = i10;
        }

        public final void setShimmerColor(int i10) {
            this.f47633d = i10;
        }

        public final void setShimmerDuration(int i10) {
            this.f47634e = i10;
        }

        public final void setSkeletonLayoutResID(int i10) {
            this.f47631b = i10;
        }

        @NotNull
        public final a shimmer(boolean z10) {
            this.f47632c = z10;
            return this;
        }

        @NotNull
        public final f show() {
            f fVar = new f(this, null);
            fVar.show();
            return fVar;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    public static final class c implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ShimmerLayout f47636a;

        public c(ShimmerLayout shimmerLayout) {
            this.f47636a = shimmerLayout;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            this.f47636a.startShimmerAnimation();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            this.f47636a.stopShimmerAnimation();
        }
    }

    public /* synthetic */ f(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public final ShimmerLayout a(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f47624b.getContext()).inflate(R$layout.layout_shimmer, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type pro.xworld.app.views.skeleton.ShimmerLayout");
        ShimmerLayout shimmerLayout = (ShimmerLayout) viewInflate;
        shimmerLayout.setShimmerColor(this.f47626d);
        shimmerLayout.setShimmerAngle(this.f47629g);
        shimmerLayout.setShimmerAnimationDuration(this.f47628f);
        View viewInflate2 = LayoutInflater.from(this.f47624b.getContext()).inflate(this.f47625c, (ViewGroup) shimmerLayout, false);
        ViewGroup.LayoutParams layoutParams = viewInflate2.getLayoutParams();
        if (layoutParams != null) {
            shimmerLayout.setLayoutParams(layoutParams);
        }
        shimmerLayout.addView(viewInflate2);
        shimmerLayout.addOnAttachStateChangeListener(new c(shimmerLayout));
        shimmerLayout.startShimmerAnimation();
        return shimmerLayout;
    }

    public final View b() {
        ViewParent parent = this.f47624b.getParent();
        if (parent == null) {
            Log.e("ViewSkeletonScreen", "the source view have not attach to any view");
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        return this.f47627e ? a(viewGroup) : LayoutInflater.from(this.f47624b.getContext()).inflate(this.f47625c, viewGroup, false);
    }

    @Override // wn.d
    public void hide() {
        if (this.f47623a.getTargetView() instanceof ShimmerLayout) {
            ShimmerLayout shimmerLayout = (ShimmerLayout) this.f47623a.getTargetView();
            Intrinsics.checkNotNull(shimmerLayout);
            shimmerLayout.stopShimmerAnimation();
        }
        this.f47623a.restore();
    }

    @Override // wn.d
    public void show() {
        View viewB = b();
        if (viewB != null) {
            this.f47623a.replace(viewB);
        }
    }

    public f(a aVar) {
        this.f47624b = aVar.getView();
        this.f47625c = aVar.getSkeletonLayoutResID();
        this.f47627e = aVar.isShimmer();
        this.f47628f = aVar.getShimmerDuration();
        this.f47629g = aVar.getShimmerAngle();
        this.f47626d = aVar.getShimmerColor();
        this.f47623a = new g(aVar.getView());
    }
}
