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
public final class a4 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16780a;

    @NonNull
    public final TextView date;

    @NonNull
    public final ImageView logo;

    @NonNull
    public final TextView reason;

    @NonNull
    public final TextView tokenValue;

    @NonNull
    public final TextView usdtValue;

    public a4(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4) {
        this.f16780a = constraintLayout;
        this.date = textView;
        this.logo = imageView;
        this.reason = textView2;
        this.tokenValue = textView3;
        this.usdtValue = textView4;
    }

    @NonNull
    public static a4 bind(@NonNull View view) {
        int i10 = R$id.date;
        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
        if (textView != null) {
            i10 = R$id.logo;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.reason;
                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                if (textView2 != null) {
                    i10 = R$id.token_value;
                    TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView3 != null) {
                        i10 = R$id.usdt_value;
                        TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView4 != null) {
                            return new a4((ConstraintLayout) view, textView, imageView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a4 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static a4 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.listitem_wallet_record, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16780a;
    }
}
