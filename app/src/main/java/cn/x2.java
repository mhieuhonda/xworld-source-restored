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
public final class x2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16899a;

    @NonNull
    public final ConstraintLayout clCurrency;

    @NonNull
    public final ImageView ivLogo;

    @NonNull
    public final TextView tvChain;

    @NonNull
    public final TextView tvDes;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvValue;

    @NonNull
    public final View vCurrency;

    public x2(LinearLayout linearLayout, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.f16899a = linearLayout;
        this.clCurrency = constraintLayout;
        this.ivLogo = imageView;
        this.tvChain = textView;
        this.tvDes = textView2;
        this.tvName = textView3;
        this.tvValue = textView4;
        this.vCurrency = view;
    }

    @NonNull
    public static x2 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.cl_currency;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.iv_logo;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.tv_chain;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null) {
                    i10 = R$id.tv_des;
                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView2 != null) {
                        i10 = R$id.tv_name;
                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView3 != null) {
                            i10 = R$id.tv_value;
                            TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView4 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_currency))) != null) {
                                return new x2((LinearLayout) view, constraintLayout, imageView, textView, textView2, textView3, textView4, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static x2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_token_currency, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16899a;
    }
}
