package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class z implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16906a;

    @NonNull
    public final TextView btnNetSetting;

    @NonNull
    public final LinearLayout btnRetry;

    @NonNull
    public final ImageView ivIcon;

    @NonNull
    public final TextView tvMessage;

    public z(FrameLayout frameLayout, TextView textView, LinearLayout linearLayout, ImageView imageView, TextView textView2) {
        this.f16906a = frameLayout;
        this.btnNetSetting = textView;
        this.btnRetry = linearLayout;
        this.ivIcon = imageView;
        this.tvMessage = textView2;
    }

    @NonNull
    public static z bind(@NonNull View view) {
        int i10 = R$id.btn_net_setting;
        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
        if (textView != null) {
            i10 = R$id.btn_retry;
            LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
            if (linearLayout != null) {
                i10 = R$id.iv_icon;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.tv_message;
                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView2 != null) {
                        return new z((FrameLayout) view, textView, linearLayout, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static z inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.adfly_webview_network_error, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16906a;
    }
}
