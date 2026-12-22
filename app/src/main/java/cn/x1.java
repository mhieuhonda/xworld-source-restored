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
public final class x1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16898a;

    @NonNull
    public final ImageView ivFans;

    @NonNull
    public final ImageView ivUserLogo;

    @NonNull
    public final LinearLayout llAttention;

    @NonNull
    public final TextView tvAttention;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvSub;

    @NonNull
    public final View viewBg;

    public x1(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, View view) {
        this.f16898a = linearLayout;
        this.ivFans = imageView;
        this.ivUserLogo = imageView2;
        this.llAttention = linearLayout2;
        this.tvAttention = textView;
        this.tvName = textView2;
        this.tvSub = textView3;
        this.viewBg = view;
    }

    @NonNull
    public static x1 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.iv_fans;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.iv_user_logo;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i10 = R$id.tv_attention;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null) {
                    i10 = R$id.tv_name;
                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView2 != null) {
                        i10 = R$id.tv_sub;
                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView3 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view_bg))) != null) {
                            return new x1(linearLayout, imageView, imageView2, linearLayout, textView, textView2, textView3, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static x1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_attention_user, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16898a;
    }
}
