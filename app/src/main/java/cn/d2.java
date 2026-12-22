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
public final class d2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcmdImpView f16796a;

    @NonNull
    public final ConstraintLayout clForYou;

    @NonNull
    public final ImageView hot;

    @NonNull
    public final RcmdImpView impview;

    @NonNull
    public final ImageView ivLogo;

    @NonNull
    public final ImageView noInstall;

    @NonNull
    public final TextView tvTitle;

    public d2(RcmdImpView rcmdImpView, ConstraintLayout constraintLayout, ImageView imageView, RcmdImpView rcmdImpView2, ImageView imageView2, ImageView imageView3, TextView textView) {
        this.f16796a = rcmdImpView;
        this.clForYou = constraintLayout;
        this.hot = imageView;
        this.impview = rcmdImpView2;
        this.ivLogo = imageView2;
        this.noInstall = imageView3;
        this.tvTitle = textView;
    }

    @NonNull
    public static d2 bind(@NonNull View view) {
        int i10 = R$id.cl_for_you;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.hot;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                RcmdImpView rcmdImpView = (RcmdImpView) view;
                i10 = R$id.iv_logo;
                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView2 != null) {
                    i10 = R$id.no_install;
                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView3 != null) {
                        i10 = R$id.tv_title;
                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView != null) {
                            return new d2(rcmdImpView, constraintLayout, imageView, rcmdImpView, imageView2, imageView3, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static d2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend1_foryou_v3, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public RcmdImpView getRoot() {
        return this.f16796a;
    }
}
