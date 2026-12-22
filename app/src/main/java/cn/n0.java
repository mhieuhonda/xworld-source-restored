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
public final class n0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16846a;

    @NonNull
    public final ImageView ivIndicator;

    @NonNull
    public final ImageView ivIndicator1;

    @NonNull
    public final LinearLayout llApp;

    @NonNull
    public final LinearLayout llExt;

    @NonNull
    public final TextView tvCheckDetail;

    @NonNull
    public final TextView tvCheckDetail1;

    @NonNull
    public final TextView tvOpenApp;

    @NonNull
    public final TextView tvOpenApp1;

    @NonNull
    public final View view;

    public n0(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.f16846a = linearLayout;
        this.ivIndicator = imageView;
        this.ivIndicator1 = imageView2;
        this.llApp = linearLayout2;
        this.llExt = linearLayout3;
        this.tvCheckDetail = textView;
        this.tvCheckDetail1 = textView2;
        this.tvOpenApp = textView3;
        this.tvOpenApp1 = textView4;
        this.view = view;
    }

    @NonNull
    public static n0 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.iv_indicator;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.iv_indicator1;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                i10 = R$id.ll_app;
                LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                if (linearLayout != null) {
                    i10 = R$id.ll_ext;
                    LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
                    if (linearLayout2 != null) {
                        i10 = R$id.tv_check_detail;
                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView != null) {
                            i10 = R$id.tv_check_detail1;
                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView2 != null) {
                                i10 = R$id.tv_open_app;
                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView3 != null) {
                                    i10 = R$id.tv_open_app1;
                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView4 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null) {
                                        return new n0((LinearLayout) view, imageView, imageView2, linearLayout, linearLayout2, textView, textView2, textView3, textView4, viewFindChildViewById);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static n0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_recently_use, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16846a;
    }
}
