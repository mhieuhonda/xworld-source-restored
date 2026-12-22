package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.widget.ProductImpView;

/* JADX INFO: loaded from: classes7.dex */
public final class v1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProductImpView f16888a;

    @NonNull
    public final ConstraintLayout clRecentlyContent;

    @NonNull
    public final ProductImpView impview;

    @NonNull
    public final ImageView ivAppLogo;

    @NonNull
    public final View ivLogoBg;

    @NonNull
    public final ProgressBar pbProgress;

    @NonNull
    public final TextView tvStatus;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final View viewPro;

    public v1(ProductImpView productImpView, ConstraintLayout constraintLayout, ProductImpView productImpView2, ImageView imageView, View view, ProgressBar progressBar, TextView textView, TextView textView2, View view2) {
        this.f16888a = productImpView;
        this.clRecentlyContent = constraintLayout;
        this.impview = productImpView2;
        this.ivAppLogo = imageView;
        this.ivLogoBg = view;
        this.pbProgress = progressBar;
        this.tvStatus = textView;
        this.tvTitle = textView2;
        this.viewPro = view2;
    }

    @NonNull
    public static v1 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i10 = R$id.cl_recently_content;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            ProductImpView productImpView = (ProductImpView) view;
            i10 = R$id.iv_app_logo;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.iv_logo_bg))) != null) {
                i10 = R$id.pb_progress;
                ProgressBar progressBar = (ProgressBar) i6.b.findChildViewById(view, i10);
                if (progressBar != null) {
                    i10 = R$id.tv_status;
                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView != null) {
                        i10 = R$id.tv_title;
                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView2 != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.view_pro))) != null) {
                            return new v1(productImpView, constraintLayout, productImpView, imageView, viewFindChildViewById, progressBar, textView, textView2, viewFindChildViewById2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static v1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_app_recently_use, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ProductImpView getRoot() {
        return this.f16888a;
    }
}
