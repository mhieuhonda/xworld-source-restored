package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class y2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f16904a;

    @NonNull
    public final ImageView ivAppLogo;

    public y2(ImageView imageView, ImageView imageView2) {
        this.f16904a = imageView;
        this.ivAppLogo = imageView2;
    }

    @NonNull
    public static y2 bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ImageView imageView = (ImageView) view;
        return new y2(imageView, imageView);
    }

    @NonNull
    public static y2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static y2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_web3_airdrop, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ImageView getRoot() {
        return this.f16904a;
    }
}
