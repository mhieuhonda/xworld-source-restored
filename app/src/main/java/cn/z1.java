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
public final class z1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16908a;

    @NonNull
    public final ImageView ivPayLogo;

    @NonNull
    public final TextView tvPayName;

    @NonNull
    public final TextView tvPayValue;

    @NonNull
    public final TextView tvRebate;

    @NonNull
    public final TextView tvTitle;

    public z1(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f16908a = constraintLayout;
        this.ivPayLogo = imageView;
        this.tvPayName = textView;
        this.tvPayValue = textView2;
        this.tvRebate = textView3;
        this.tvTitle = textView4;
    }

    @NonNull
    public static z1 bind(@NonNull View view) {
        int i10 = R$id.iv_pay_logo;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.tv_pay_name;
            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
            if (textView != null) {
                i10 = R$id.tv_pay_value;
                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                if (textView2 != null) {
                    i10 = R$id.tv_rebate;
                    TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView3 != null) {
                        i10 = R$id.tv_title;
                        TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView4 != null) {
                            return new z1((ConstraintLayout) view, imageView, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static z1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_pay_success, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16908a;
    }
}
