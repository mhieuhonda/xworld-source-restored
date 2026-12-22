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
public final class b4 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16786a;

    @NonNull
    public final TextView balance;

    @NonNull
    public final TextView balanceUsdt;

    @NonNull
    public final TextView changePercent;

    @NonNull
    public final ImageView logo;

    @NonNull
    public final TextView symbol;

    public b4(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, ImageView imageView, TextView textView4) {
        this.f16786a = constraintLayout;
        this.balance = textView;
        this.balanceUsdt = textView2;
        this.changePercent = textView3;
        this.logo = imageView;
        this.symbol = textView4;
    }

    @NonNull
    public static b4 bind(@NonNull View view) {
        int i10 = R$id.balance;
        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
        if (textView != null) {
            i10 = R$id.balance_usdt;
            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
            if (textView2 != null) {
                i10 = R$id.change_percent;
                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                if (textView3 != null) {
                    i10 = R$id.logo;
                    ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView != null) {
                        i10 = R$id.symbol;
                        TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView4 != null) {
                            return new b4((ConstraintLayout) view, textView, textView2, textView3, imageView, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b4 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static b4 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.listitem_wallet_token, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16786a;
    }
}
