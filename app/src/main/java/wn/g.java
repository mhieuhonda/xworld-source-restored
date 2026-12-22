package wn;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f47637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f47638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f47639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewGroup f47641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewGroup.LayoutParams f47642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f47644h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public g(@NotNull View sourceView) {
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        this.f47637a = sourceView;
        this.f47640d = -1;
        ViewGroup.LayoutParams layoutParams = sourceView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        this.f47642f = layoutParams;
        this.f47639c = sourceView;
        this.f47644h = sourceView.getId();
    }

    public final boolean a() {
        if (this.f47641e != null) {
            return true;
        }
        ViewParent parent = this.f47637a.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        this.f47641e = viewGroup;
        if (viewGroup == null) {
            Log.e("ViewReplacer", "the source view have not attach to any view");
            return false;
        }
        Intrinsics.checkNotNull(viewGroup);
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View view = this.f47637a;
            ViewGroup viewGroup2 = this.f47641e;
            Intrinsics.checkNotNull(viewGroup2);
            if (view == viewGroup2.getChildAt(i10)) {
                this.f47643g = i10;
                return true;
            }
        }
        return true;
    }

    public final View getTargetView() {
        return this.f47638b;
    }

    public final void replace(int i10) {
        if (this.f47640d != i10 && a()) {
            this.f47640d = i10;
            View viewInflate = LayoutInflater.from(this.f47637a.getContext()).inflate(this.f47640d, this.f47641e, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            replace(viewInflate);
        }
    }

    public final void restore() {
        ViewGroup viewGroup = this.f47641e;
        if (viewGroup != null) {
            Intrinsics.checkNotNull(viewGroup);
            viewGroup.removeView(this.f47639c);
            ViewGroup viewGroup2 = this.f47641e;
            Intrinsics.checkNotNull(viewGroup2);
            viewGroup2.addView(this.f47637a, this.f47643g, this.f47642f);
            this.f47639c = this.f47637a;
            this.f47638b = null;
            this.f47640d = -1;
        }
    }

    public final void replace(@NotNull View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (this.f47639c == targetView) {
            return;
        }
        if (targetView.getParent() != null) {
            ViewParent parent = targetView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(targetView);
        }
        if (a()) {
            this.f47638b = targetView;
            ViewGroup viewGroup = this.f47641e;
            if (viewGroup != null) {
                viewGroup.removeView(this.f47639c);
            }
            View view = this.f47638b;
            if (view != null) {
                view.setId(this.f47644h);
            }
            ViewGroup viewGroup2 = this.f47641e;
            if (viewGroup2 != null) {
                viewGroup2.addView(this.f47638b, this.f47643g, this.f47642f);
            }
            this.f47639c = this.f47638b;
        }
    }
}
