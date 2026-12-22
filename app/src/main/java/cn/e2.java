package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.widget.RcmdImpView;

/* JADX INFO: loaded from: classes7.dex */
public final class e2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcmdImpView f16802a;

    @NonNull
    public final ConstraintLayout clH5;

    @NonNull
    public final RcmdImpView impview;

    @NonNull
    public final ImageView ivLogo;

    @NonNull
    public final TextView tvTitle;

    public e2(RcmdImpView rcmdImpView, ConstraintLayout constraintLayout, RcmdImpView rcmdImpView2, ImageView imageView, TextView textView) {
        this.f16802a = rcmdImpView;
        this.clH5 = constraintLayout;
        this.impview = rcmdImpView2;
        this.ivLogo = imageView;
        this.tvTitle = textView;
    }

    @NonNull
    public static e2 bind(@NonNull View view) {
        int i10 = R$id.cl_h5;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            RcmdImpView rcmdImpView = (RcmdImpView) view;
            i10 = R$id.iv_logo;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.tv_title;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null) {
                    return new e2(rcmdImpView, constraintLayout, rcmdImpView, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static e2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend1_h5, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public RcmdImpView getRoot() {
        return this.f16802a;
    }
}
