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
import pro.xworld.app.views.IndicatorView;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16877a;

    @NonNull
    public final ConstraintLayout clCon1;

    @NonNull
    public final ConstraintLayout clCon2;

    @NonNull
    public final ConstraintLayout clTip1;

    @NonNull
    public final ConstraintLayout clTip2;

    @NonNull
    public final ConstraintLayout clTip3;

    @NonNull
    public final ImageView ivBack;

    @NonNull
    public final ImageView ivBack1;

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final IndicatorView ivIndicator;

    @NonNull
    public final ImageView ivTip1;

    @NonNull
    public final ImageView ivTip2;

    @NonNull
    public final ImageView ivTip3;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvContent1;

    @NonNull
    public final TextView tvContent2;

    @NonNull
    public final TextView tvContent3;

    @NonNull
    public final TextView tvSure;

    @NonNull
    public final TextView tvTip3;

    @NonNull
    public final TextView tvTitle1;

    @NonNull
    public final TextView tvTitle2;

    @NonNull
    public final TextView tvTitle3;

    @NonNull
    public final TextView tvTitleTip;

    @NonNull
    public final View view;

    public t0(FrameLayout frameLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ImageView imageView, ImageView imageView2, ImageView imageView3, IndicatorView indicatorView, ImageView imageView4, ImageView imageView5, ImageView imageView6, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, View view) {
        this.f16877a = frameLayout;
        this.clCon1 = constraintLayout;
        this.clCon2 = constraintLayout2;
        this.clTip1 = constraintLayout3;
        this.clTip2 = constraintLayout4;
        this.clTip3 = constraintLayout5;
        this.ivBack = imageView;
        this.ivBack1 = imageView2;
        this.ivClose = imageView3;
        this.ivIndicator = indicatorView;
        this.ivTip1 = imageView4;
        this.ivTip2 = imageView5;
        this.ivTip3 = imageView6;
        this.tvContent = textView;
        this.tvContent1 = textView2;
        this.tvContent2 = textView3;
        this.tvContent3 = textView4;
        this.tvSure = textView5;
        this.tvTip3 = textView6;
        this.tvTitle1 = textView7;
        this.tvTitle2 = textView8;
        this.tvTitle3 = textView9;
        this.tvTitleTip = textView10;
        this.view = view;
    }

    @NonNull
    public static t0 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.cl_con1;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_con2;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.cl_tip1;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                if (constraintLayout3 != null) {
                    i10 = R$id.cl_tip2;
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                    if (constraintLayout4 != null) {
                        i10 = R$id.cl_tip3;
                        ConstraintLayout constraintLayout5 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                        if (constraintLayout5 != null) {
                            i10 = R$id.iv_back;
                            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView != null) {
                                i10 = R$id.iv_back1;
                                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView2 != null) {
                                    i10 = R$id.iv_close;
                                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView3 != null) {
                                        i10 = R$id.iv_indicator;
                                        IndicatorView indicatorView = (IndicatorView) i6.b.findChildViewById(view, i10);
                                        if (indicatorView != null) {
                                            i10 = R$id.iv_tip1;
                                            ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                            if (imageView4 != null) {
                                                i10 = R$id.iv_tip2;
                                                ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                                if (imageView5 != null) {
                                                    i10 = R$id.iv_tip3;
                                                    ImageView imageView6 = (ImageView) i6.b.findChildViewById(view, i10);
                                                    if (imageView6 != null) {
                                                        i10 = R$id.tv_content;
                                                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView != null) {
                                                            i10 = R$id.tv_content1;
                                                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView2 != null) {
                                                                i10 = R$id.tv_content2;
                                                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView3 != null) {
                                                                    i10 = R$id.tv_content3;
                                                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = R$id.tv_sure;
                                                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView5 != null) {
                                                                            i10 = R$id.tv_tip3;
                                                                            TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView6 != null) {
                                                                                i10 = R$id.tv_title1;
                                                                                TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                if (textView7 != null) {
                                                                                    i10 = R$id.tv_title2;
                                                                                    TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                    if (textView8 != null) {
                                                                                        i10 = R$id.tv_title3;
                                                                                        TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                        if (textView9 != null) {
                                                                                            i10 = R$id.tv_title_tip;
                                                                                            TextView textView10 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                            if (textView10 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null) {
                                                                                                return new t0((FrameLayout) view, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, imageView, imageView2, imageView3, indicatorView, imageView4, imageView5, imageView6, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, viewFindChildViewById);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static t0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_usage_introduce, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16877a;
    }
}
