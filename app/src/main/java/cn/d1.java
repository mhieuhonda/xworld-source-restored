package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class d1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16795a;

    @NonNull
    public final ConstraintLayout clPay;

    @NonNull
    public final ConstraintLayout clPayment;

    @NonNull
    public final ImageView ivBack;

    @NonNull
    public final RecyclerView rvPay;

    @NonNull
    public final TextView tvApp;

    @NonNull
    public final TextView tvPay;

    @NonNull
    public final TextView tvPayStatus;

    @NonNull
    public final TextView tvPayValue;

    @NonNull
    public final TextView tvShop;

    @NonNull
    public final TextView tvShopName;

    @NonNull
    public final TextView tvXusd1;

    @NonNull
    public final TextView tvXusdDo;

    @NonNull
    public final TextView tvXworld;

    public d1(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        this.f16795a = constraintLayout;
        this.clPay = constraintLayout2;
        this.clPayment = constraintLayout3;
        this.ivBack = imageView;
        this.rvPay = recyclerView;
        this.tvApp = textView;
        this.tvPay = textView2;
        this.tvPayStatus = textView3;
        this.tvPayValue = textView4;
        this.tvShop = textView5;
        this.tvShopName = textView6;
        this.tvXusd1 = textView7;
        this.tvXusdDo = textView8;
        this.tvXworld = textView9;
    }

    @NonNull
    public static d1 bind(@NonNull View view) {
        int i10 = R$id.cl_pay;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_payment;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.iv_back;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.rv_pay;
                    RecyclerView recyclerView = (RecyclerView) i6.b.findChildViewById(view, i10);
                    if (recyclerView != null) {
                        i10 = R$id.tv_app;
                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView != null) {
                            i10 = R$id.tv_pay;
                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView2 != null) {
                                i10 = R$id.tv_pay_status;
                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView3 != null) {
                                    i10 = R$id.tv_pay_value;
                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView4 != null) {
                                        i10 = R$id.tv_shop;
                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView5 != null) {
                                            i10 = R$id.tv_shop_name;
                                            TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView6 != null) {
                                                i10 = R$id.tv_xusd1;
                                                TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView7 != null) {
                                                    i10 = R$id.tv_xusd_do;
                                                    TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView8 != null) {
                                                        i10 = R$id.tv_xworld;
                                                        TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView9 != null) {
                                                            return new d1((ConstraintLayout) view, constraintLayout, constraintLayout2, imageView, recyclerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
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
    public static d1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static d1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_pay_status, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16795a;
    }
}
