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
public final class t1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16878a;

    @NonNull
    public final ImageView image;

    @NonNull
    public final TextView name;

    @NonNull
    public final ImageView network;

    @NonNull
    public final TextView number;

    public t1(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2) {
        this.f16878a = constraintLayout;
        this.image = imageView;
        this.name = textView;
        this.network = imageView2;
        this.number = textView2;
    }

    @NonNull
    public static t1 bind(@NonNull View view) {
        int i10 = R$id.image;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.name;
            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
            if (textView != null) {
                i10 = R$id.network;
                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView2 != null) {
                    i10 = R$id.number;
                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView2 != null) {
                        return new t1((ConstraintLayout) view, imageView, textView, imageView2, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static t1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.griditem_nft, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16878a;
    }
}
