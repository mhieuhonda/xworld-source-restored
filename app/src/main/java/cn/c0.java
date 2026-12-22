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

/* JADX INFO: loaded from: classes7.dex */
public final class c0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16788a;

    @NonNull
    public final ConstraintLayout clCon1;

    @NonNull
    public final ImageView ivBg;

    @NonNull
    public final ImageView ivBit;

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final ImageView ivCoin;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvReward;

    @NonNull
    public final TextView tvTip1;

    @NonNull
    public final TextView tvTip2;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final TextView tvTry;

    @NonNull
    public final View vBg;

    public c0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view) {
        this.f16788a = constraintLayout;
        this.clCon1 = constraintLayout2;
        this.ivBg = imageView;
        this.ivBit = imageView2;
        this.ivClose = imageView3;
        this.ivCoin = imageView4;
        this.tvCancel = textView;
        this.tvReward = textView2;
        this.tvTip1 = textView3;
        this.tvTip2 = textView4;
        this.tvTitle = textView5;
        this.tvTry = textView6;
        this.vBg = view;
    }

    @NonNull
    public static c0 bind(@NonNull View view) {
        View viewFindChildViewById;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R$id.iv_bg;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.iv_bit;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                i10 = R$id.iv_close;
                ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView3 != null) {
                    i10 = R$id.iv_coin;
                    ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView4 != null) {
                        i10 = R$id.tv_cancel;
                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView != null) {
                            i10 = R$id.tv_reward;
                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView2 != null) {
                                i10 = R$id.tv_tip1;
                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView3 != null) {
                                    i10 = R$id.tv_tip2;
                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView4 != null) {
                                        i10 = R$id.tv_title;
                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView5 != null) {
                                            i10 = R$id.tv_try;
                                            TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView6 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_bg))) != null) {
                                                return new c0(constraintLayout, constraintLayout, imageView, imageView2, imageView3, imageView4, textView, textView2, textView3, textView4, textView5, textView6, viewFindChildViewById);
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
    public static c0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static c0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_create_wallet, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16788a;
    }
}
