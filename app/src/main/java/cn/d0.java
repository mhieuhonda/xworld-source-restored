package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16794a;

    @NonNull
    public final ImageView ivIndicator;

    @NonNull
    public final TextView tvSelectGraphic;

    @NonNull
    public final TextView tvSelectVideo;

    public d0(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.f16794a = linearLayout;
        this.ivIndicator = imageView;
        this.tvSelectGraphic = textView;
        this.tvSelectVideo = textView2;
    }

    @NonNull
    public static d0 bind(@NonNull View view) {
        int i10 = R$id.iv_indicator;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.tv_select_graphic;
            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
            if (textView != null) {
                i10 = R$id.tv_select_video;
                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                if (textView2 != null) {
                    return new d0((LinearLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static d0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_edit_post, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16794a;
    }
}
