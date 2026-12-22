package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.widget.RcmdImpView;

/* JADX INFO: loaded from: classes7.dex */
public final class g2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcmdImpView f16813a;

    @NonNull
    public final ConstraintLayout clRecentlyMul;

    @NonNull
    public final ConstraintLayout clRecentlySin;

    @NonNull
    public final CardView cvRecentlyMul;

    @NonNull
    public final CardView cvRecentlySin;

    @NonNull
    public final FrameLayout flMore;

    @NonNull
    public final RcmdImpView impview;

    @NonNull
    public final ImageView ivBuild1;

    @NonNull
    public final ImageView ivBuild2;

    @NonNull
    public final ImageView ivIcon1;

    @NonNull
    public final ImageView ivIcon1Ver;

    @NonNull
    public final ImageView ivIcon2;

    @NonNull
    public final ImageView ivIcon2Ver;

    @NonNull
    public final ProgressBar pbProgress1;

    @NonNull
    public final ProgressBar pbProgress2;

    @NonNull
    public final TextView tvBuild1;

    @NonNull
    public final TextView tvBuild2;

    @NonNull
    public final TextView tvTitle1;

    @NonNull
    public final TextView tvTitle2;

    public g2(RcmdImpView rcmdImpView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CardView cardView, CardView cardView2, FrameLayout frameLayout, RcmdImpView rcmdImpView2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ProgressBar progressBar, ProgressBar progressBar2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f16813a = rcmdImpView;
        this.clRecentlyMul = constraintLayout;
        this.clRecentlySin = constraintLayout2;
        this.cvRecentlyMul = cardView;
        this.cvRecentlySin = cardView2;
        this.flMore = frameLayout;
        this.impview = rcmdImpView2;
        this.ivBuild1 = imageView;
        this.ivBuild2 = imageView2;
        this.ivIcon1 = imageView3;
        this.ivIcon1Ver = imageView4;
        this.ivIcon2 = imageView5;
        this.ivIcon2Ver = imageView6;
        this.pbProgress1 = progressBar;
        this.pbProgress2 = progressBar2;
        this.tvBuild1 = textView;
        this.tvBuild2 = textView2;
        this.tvTitle1 = textView3;
        this.tvTitle2 = textView4;
    }

    @NonNull
    public static g2 bind(@NonNull View view) {
        int i10 = R$id.cl_recently_mul;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_recently_sin;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.cv_recently_mul;
                CardView cardView = (CardView) i6.b.findChildViewById(view, i10);
                if (cardView != null) {
                    i10 = R$id.cv_recently_sin;
                    CardView cardView2 = (CardView) i6.b.findChildViewById(view, i10);
                    if (cardView2 != null) {
                        i10 = R$id.fl_more;
                        FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
                        if (frameLayout != null) {
                            RcmdImpView rcmdImpView = (RcmdImpView) view;
                            i10 = R$id.iv_build1;
                            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView != null) {
                                i10 = R$id.iv_build2;
                                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView2 != null) {
                                    i10 = R$id.iv_icon1;
                                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView3 != null) {
                                        i10 = R$id.iv_icon1_ver;
                                        ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                        if (imageView4 != null) {
                                            i10 = R$id.iv_icon2;
                                            ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                            if (imageView5 != null) {
                                                i10 = R$id.iv_icon2_ver;
                                                ImageView imageView6 = (ImageView) i6.b.findChildViewById(view, i10);
                                                if (imageView6 != null) {
                                                    i10 = R$id.pb_progress1;
                                                    ProgressBar progressBar = (ProgressBar) i6.b.findChildViewById(view, i10);
                                                    if (progressBar != null) {
                                                        i10 = R$id.pb_progress2;
                                                        ProgressBar progressBar2 = (ProgressBar) i6.b.findChildViewById(view, i10);
                                                        if (progressBar2 != null) {
                                                            i10 = R$id.tv_build1;
                                                            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView != null) {
                                                                i10 = R$id.tv_build2;
                                                                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView2 != null) {
                                                                    i10 = R$id.tv_title1;
                                                                    TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView3 != null) {
                                                                        i10 = R$id.tv_title2;
                                                                        TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView4 != null) {
                                                                            return new g2(rcmdImpView, constraintLayout, constraintLayout2, cardView, cardView2, frameLayout, rcmdImpView, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, progressBar, progressBar2, textView, textView2, textView3, textView4);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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
    public static g2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static g2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend1_recently, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public RcmdImpView getRoot() {
        return this.f16813a;
    }
}
