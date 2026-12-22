package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class c1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16789a;

    @NonNull
    public final ConstraintLayout flTop;

    @NonNull
    public final ImageView ivBack;

    @NonNull
    public final ImageView ivLoading;

    @NonNull
    public final ImageView ivPayBg;

    @NonNull
    public final ImageView ivXusdt;

    @NonNull
    public final ImageView ivXusdt1;

    @NonNull
    public final RelativeLayout rlXusdt;

    @NonNull
    public final TextView tvOrder;

    @NonNull
    public final TextView tvOrderValue;

    @NonNull
    public final TextView tvPayTitle;

    @NonNull
    public final TextView tvRebate;

    @NonNull
    public final TextView tvShop;

    @NonNull
    public final TextView tvShopName;

    @NonNull
    public final TextView tvSubmit;

    @NonNull
    public final TextView tvValue;

    @NonNull
    public final TextView tvXusd;

    @NonNull
    public final TextView tvXusd1;

    @NonNull
    public final TextView tvXusdDo;

    @NonNull
    public final TextView tvXusdtUnit;

    @NonNull
    public final TextView tvXworldAuth;

    public c1(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13) {
        this.f16789a = constraintLayout;
        this.flTop = constraintLayout2;
        this.ivBack = imageView;
        this.ivLoading = imageView2;
        this.ivPayBg = imageView3;
        this.ivXusdt = imageView4;
        this.ivXusdt1 = imageView5;
        this.rlXusdt = relativeLayout;
        this.tvOrder = textView;
        this.tvOrderValue = textView2;
        this.tvPayTitle = textView3;
        this.tvRebate = textView4;
        this.tvShop = textView5;
        this.tvShopName = textView6;
        this.tvSubmit = textView7;
        this.tvValue = textView8;
        this.tvXusd = textView9;
        this.tvXusd1 = textView10;
        this.tvXusdDo = textView11;
        this.tvXusdtUnit = textView12;
        this.tvXworldAuth = textView13;
    }

    @NonNull
    public static c1 bind(@NonNull View view) {
        int i10 = R$id.fl_top;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.iv_back;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.iv_loading;
                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView2 != null) {
                    i10 = R$id.iv_pay_bg;
                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView3 != null) {
                        i10 = R$id.iv_xusdt;
                        ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView4 != null) {
                            i10 = R$id.iv_xusdt1;
                            ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView5 != null) {
                                i10 = R$id.rl_xusdt;
                                RelativeLayout relativeLayout = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                if (relativeLayout != null) {
                                    i10 = R$id.tv_order;
                                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView != null) {
                                        i10 = R$id.tv_order_value;
                                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView2 != null) {
                                            i10 = R$id.tv_pay_title;
                                            TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView3 != null) {
                                                i10 = R$id.tv_rebate;
                                                TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView4 != null) {
                                                    i10 = R$id.tv_shop;
                                                    TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView5 != null) {
                                                        i10 = R$id.tv_shop_name;
                                                        TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView6 != null) {
                                                            i10 = R$id.tv_submit;
                                                            TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView7 != null) {
                                                                i10 = R$id.tv_value;
                                                                TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView8 != null) {
                                                                    i10 = R$id.tv_xusd;
                                                                    TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView9 != null) {
                                                                        i10 = R$id.tv_xusd1;
                                                                        TextView textView10 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView10 != null) {
                                                                            i10 = R$id.tv_xusd_do;
                                                                            TextView textView11 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView11 != null) {
                                                                                i10 = R$id.tv_xusdt_unit;
                                                                                TextView textView12 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                if (textView12 != null) {
                                                                                    i10 = R$id.tv_xworld_auth;
                                                                                    TextView textView13 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                    if (textView13 != null) {
                                                                                        return new c1((ConstraintLayout) view, constraintLayout, imageView, imageView2, imageView3, imageView4, imageView5, relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13);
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
    public static c1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static c1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_pay_pre, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16789a;
    }
}
