package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.widget.RcmdImpView;

/* JADX INFO: loaded from: classes7.dex */
public final class f2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcmdImpView f16808a;

    @NonNull
    public final ConstraintLayout clHighBuild;

    @NonNull
    public final FrameLayout flMore;

    @NonNull
    public final ImageView hot;

    @NonNull
    public final RcmdImpView impview;

    @NonNull
    public final ImageView ivLogo;

    @NonNull
    public final TextView tvBuild;

    @NonNull
    public final TextView tvMore;

    @NonNull
    public final TextView tvTitle;

    public f2(RcmdImpView rcmdImpView, ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, RcmdImpView rcmdImpView2, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        this.f16808a = rcmdImpView;
        this.clHighBuild = constraintLayout;
        this.flMore = frameLayout;
        this.hot = imageView;
        this.impview = rcmdImpView2;
        this.ivLogo = imageView2;
        this.tvBuild = textView;
        this.tvMore = textView2;
        this.tvTitle = textView3;
    }

    @NonNull
    public static f2 bind(@NonNull View view) {
        int i10 = R$id.cl_high_build;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.fl_more;
            FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
            if (frameLayout != null) {
                i10 = R$id.hot;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    RcmdImpView rcmdImpView = (RcmdImpView) view;
                    i10 = R$id.iv_logo;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.tv_build;
                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView != null) {
                            i10 = R$id.tv_more;
                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView2 != null) {
                                i10 = R$id.tv_title;
                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView3 != null) {
                                    return new f2(rcmdImpView, constraintLayout, frameLayout, imageView, rcmdImpView, imageView2, textView, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static f2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend1_high_build, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public RcmdImpView getRoot() {
        return this.f16808a;
    }
}
