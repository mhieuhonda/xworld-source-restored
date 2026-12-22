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
import pro.xworld.app.widget.VcImpView;

/* JADX INFO: loaded from: classes7.dex */
public final class t2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VcImpView f16879a;

    @NonNull
    public final ConstraintLayout clTv;

    @NonNull
    public final VcImpView impview;

    @NonNull
    public final ImageView ivLogo;

    @NonNull
    public final TextView tvTitle;

    public t2(VcImpView vcImpView, ConstraintLayout constraintLayout, VcImpView vcImpView2, ImageView imageView, TextView textView) {
        this.f16879a = vcImpView;
        this.clTv = constraintLayout;
        this.impview = vcImpView2;
        this.ivLogo = imageView;
        this.tvTitle = textView;
    }

    @NonNull
    public static t2 bind(@NonNull View view) {
        int i10 = R$id.cl_tv;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            VcImpView vcImpView = (VcImpView) view;
            i10 = R$id.iv_logo;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.tv_title;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null) {
                    return new t2(vcImpView, constraintLayout, vcImpView, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static t2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend_tv, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public VcImpView getRoot() {
        return this.f16879a;
    }
}
