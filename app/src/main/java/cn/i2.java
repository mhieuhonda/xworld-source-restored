package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class i2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16823a;

    @NonNull
    public final RecyclerView container;

    @NonNull
    public final ImageView ivMore;

    public i2(ConstraintLayout constraintLayout, RecyclerView recyclerView, ImageView imageView) {
        this.f16823a = constraintLayout;
        this.container = recyclerView;
        this.ivMore = imageView;
    }

    @NonNull
    public static i2 bind(@NonNull View view) {
        int i10 = R$id.container;
        RecyclerView recyclerView = (RecyclerView) i6.b.findChildViewById(view, i10);
        if (recyclerView != null) {
            i10 = R$id.iv_more;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                return new i2((ConstraintLayout) view, recyclerView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static i2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend1_stake, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16823a;
    }
}
