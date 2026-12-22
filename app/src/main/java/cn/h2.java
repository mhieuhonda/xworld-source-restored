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
public final class h2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16818a;

    @NonNull
    public final ImageView all;

    @NonNull
    public final RecyclerView container;

    @NonNull
    public final ImageView ivMore;

    @NonNull
    public final TextView tvTitle;

    public h2(ConstraintLayout constraintLayout, ImageView imageView, RecyclerView recyclerView, ImageView imageView2, TextView textView) {
        this.f16818a = constraintLayout;
        this.all = imageView;
        this.container = recyclerView;
        this.ivMore = imageView2;
        this.tvTitle = textView;
    }

    @NonNull
    public static h2 bind(@NonNull View view) {
        int i10 = R$id.all;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.container;
            RecyclerView recyclerView = (RecyclerView) i6.b.findChildViewById(view, i10);
            if (recyclerView != null) {
                i10 = R$id.iv_more;
                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView2 != null) {
                    i10 = R$id.tv_title;
                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView != null) {
                        return new h2((ConstraintLayout) view, imageView, recyclerView, imageView2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static h2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend1_snapshot, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16818a;
    }
}
