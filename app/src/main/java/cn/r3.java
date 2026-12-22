package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.DefRecycleView;

/* JADX INFO: loaded from: classes7.dex */
public final class r3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16870a;

    @NonNull
    public final TextView all;

    @NonNull
    public final DefRecycleView recyclerView;

    @NonNull
    public final TextView tvTitle;

    public r3(ConstraintLayout constraintLayout, TextView textView, DefRecycleView defRecycleView, TextView textView2) {
        this.f16870a = constraintLayout;
        this.all = textView;
        this.recyclerView = defRecycleView;
        this.tvTitle = textView2;
    }

    @NonNull
    public static r3 bind(@NonNull View view) {
        int i10 = R$id.all;
        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
        if (textView != null) {
            i10 = R$id.recycler_view;
            DefRecycleView defRecycleView = (DefRecycleView) i6.b.findChildViewById(view, i10);
            if (defRecycleView != null) {
                i10 = R$id.tv_title;
                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                if (textView2 != null) {
                    return new r3((ConstraintLayout) view, textView, defRecycleView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static r3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_recommend1_h5, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16870a;
    }
}
