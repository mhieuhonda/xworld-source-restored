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
public final class w3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16895a;

    @NonNull
    public final ConstraintLayout background;

    @NonNull
    public final ImageView ivGo;

    @NonNull
    public final ImageView ivIndicator;

    @NonNull
    public final TextView tvTip;

    @NonNull
    public final View view;

    public w3(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, TextView textView, View view) {
        this.f16895a = constraintLayout;
        this.background = constraintLayout2;
        this.ivGo = imageView;
        this.ivIndicator = imageView2;
        this.tvTip = textView;
        this.view = view;
    }

    @NonNull
    public static w3 bind(@NonNull View view) {
        View viewFindChildViewById;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R$id.iv_go;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.iv_indicator;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                i10 = R$id.tv_tip;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null) {
                    return new w3(constraintLayout, constraintLayout, imageView, imageView2, textView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static w3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_sprite_panel_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16895a;
    }
}
