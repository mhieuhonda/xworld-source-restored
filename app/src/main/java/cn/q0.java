package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16862a;

    @NonNull
    public final ConstraintLayout clBg;

    @NonNull
    public final ConstraintLayout clTgTitle;

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final ImageView ivFinger;

    @NonNull
    public final ImageView ivTgBack;

    @NonNull
    public final ImageView ivTgContent;

    @NonNull
    public final ImageView ivTgIcon;

    @NonNull
    public final ImageView ivTgMore;

    @NonNull
    public final LinearLayout llTip1;

    @NonNull
    public final LinearLayout llTip2;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvRestart;

    @NonNull
    public final TextView tvTgBot;

    @NonNull
    public final TextView tvTgName;

    @NonNull
    public final TextView tvTgStart;

    @NonNull
    public final TextView tvTip1;

    @NonNull
    public final TextView tvTip2;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final View view;

    @NonNull
    public final View viewTg;

    public q0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, View view, View view2) {
        this.f16862a = constraintLayout;
        this.clBg = constraintLayout2;
        this.clTgTitle = constraintLayout3;
        this.ivClose = imageView;
        this.ivFinger = imageView2;
        this.ivTgBack = imageView3;
        this.ivTgContent = imageView4;
        this.ivTgIcon = imageView5;
        this.ivTgMore = imageView6;
        this.llTip1 = linearLayout;
        this.llTip2 = linearLayout2;
        this.tvCancel = textView;
        this.tvRestart = textView2;
        this.tvTgBot = textView3;
        this.tvTgName = textView4;
        this.tvTgStart = textView5;
        this.tvTip1 = textView6;
        this.tvTip2 = textView7;
        this.tvTitle = textView8;
        this.view = view;
        this.viewTg = view2;
    }

    @NonNull
    public static q0 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i10 = R$id.cl_bg;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_tg_title;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.iv_close;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.iv_finger;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.iv_tg_back;
                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView3 != null) {
                            i10 = R$id.iv_tg_content;
                            ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView4 != null) {
                                i10 = R$id.iv_tg_icon;
                                ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView5 != null) {
                                    i10 = R$id.iv_tg_more;
                                    ImageView imageView6 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView6 != null) {
                                        i10 = R$id.ll_tip1;
                                        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                                        if (linearLayout != null) {
                                            i10 = R$id.ll_tip2;
                                            LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
                                            if (linearLayout2 != null) {
                                                i10 = R$id.tv_cancel;
                                                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView != null) {
                                                    i10 = R$id.tv_restart;
                                                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView2 != null) {
                                                        i10 = R$id.tv_tg_bot;
                                                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView3 != null) {
                                                            i10 = R$id.tv_tg_name;
                                                            TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView4 != null) {
                                                                i10 = R$id.tv_tg_start;
                                                                TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView5 != null) {
                                                                    i10 = R$id.tv_tip1;
                                                                    TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView6 != null) {
                                                                        i10 = R$id.tv_tip2;
                                                                        TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView7 != null) {
                                                                            i10 = R$id.tv_title;
                                                                            TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView8 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.view_tg))) != null) {
                                                                                return new q0((ConstraintLayout) view, constraintLayout, constraintLayout2, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, linearLayout, linearLayout2, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, viewFindChildViewById, viewFindChildViewById2);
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
    public static q0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static q0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_telegram_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16862a;
    }
}
