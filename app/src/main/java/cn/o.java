package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16850a;

    @NonNull
    public final CardView cvBg;

    @NonNull
    public final FrameLayout flAppBg;

    @NonNull
    public final FrameLayout flBg;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    public final TextView tvEmptyApp;

    public o(FrameLayout frameLayout, CardView cardView, FrameLayout frameLayout2, FrameLayout frameLayout3, RecyclerView recyclerView, TextView textView) {
        this.f16850a = frameLayout;
        this.cvBg = cardView;
        this.flAppBg = frameLayout2;
        this.flBg = frameLayout3;
        this.recyclerView = recyclerView;
        this.tvEmptyApp = textView;
    }

    @NonNull
    public static o bind(@NonNull View view) {
        int i10 = R$id.cv_bg;
        CardView cardView = (CardView) i6.b.findChildViewById(view, i10);
        if (cardView != null) {
            i10 = R$id.fl_app_bg;
            FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
            if (frameLayout != null) {
                FrameLayout frameLayout2 = (FrameLayout) view;
                i10 = R$id.recycler_view;
                RecyclerView recyclerView = (RecyclerView) i6.b.findChildViewById(view, i10);
                if (recyclerView != null) {
                    i10 = R$id.tv_empty_app;
                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView != null) {
                        return new o(frameLayout2, cardView, frameLayout, frameLayout2, recyclerView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static o inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_recently_app, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16850a;
    }
}
