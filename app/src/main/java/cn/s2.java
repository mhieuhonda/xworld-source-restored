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
public final class s2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16874a;

    @NonNull
    public final TextView index;

    @NonNull
    public final TextView label;

    @NonNull
    public final ImageView logo;

    @NonNull
    public final TextView score;

    @NonNull
    public final TextView title;

    public s2(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4) {
        this.f16874a = constraintLayout;
        this.index = textView;
        this.label = textView2;
        this.logo = imageView;
        this.score = textView3;
        this.title = textView4;
    }

    @NonNull
    public static s2 bind(@NonNull View view) {
        int i10 = R$id.index;
        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
        if (textView != null) {
            i10 = R$id.label;
            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
            if (textView2 != null) {
                i10 = R$id.logo;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.score;
                    TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView3 != null) {
                        i10 = R$id.title;
                        TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView4 != null) {
                            return new s2((ConstraintLayout) view, textView, textView2, imageView, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static s2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend_snapshot_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16874a;
    }
}
