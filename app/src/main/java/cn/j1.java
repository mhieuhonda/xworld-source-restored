package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class j1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoordinatorLayout f16827a;

    @NonNull
    public final CoordinatorLayout coordinatorLayout;

    @NonNull
    public final FrameLayout framelayout;

    @NonNull
    public final ProgressBar progress;

    @NonNull
    public final z webviewError;

    public j1(CoordinatorLayout coordinatorLayout, CoordinatorLayout coordinatorLayout2, FrameLayout frameLayout, ProgressBar progressBar, z zVar) {
        this.f16827a = coordinatorLayout;
        this.coordinatorLayout = coordinatorLayout2;
        this.framelayout = frameLayout;
        this.progress = progressBar;
        this.webviewError = zVar;
    }

    @NonNull
    public static j1 bind(@NonNull View view) {
        View viewFindChildViewById;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
        int i10 = R$id.framelayout;
        FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
        if (frameLayout != null) {
            i10 = R$id.progress;
            ProgressBar progressBar = (ProgressBar) i6.b.findChildViewById(view, i10);
            if (progressBar != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.webview_error))) != null) {
                return new j1(coordinatorLayout, coordinatorLayout, frameLayout, progressBar, z.bind(viewFindChildViewById));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static j1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_tab_web, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public CoordinatorLayout getRoot() {
        return this.f16827a;
    }
}
