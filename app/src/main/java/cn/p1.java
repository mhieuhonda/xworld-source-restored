package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class p1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16858a;

    @NonNull
    public final AppCompatButton btnDisconnect;

    @NonNull
    public final LinearLayout network;

    @NonNull
    public final ImageView networkLogo;

    @NonNull
    public final TextView networkName;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final TextView tvUrl;

    public p1(LinearLayout linearLayout, AppCompatButton appCompatButton, LinearLayout linearLayout2, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.f16858a = linearLayout;
        this.btnDisconnect = appCompatButton;
        this.network = linearLayout2;
        this.networkLogo = imageView;
        this.networkName = textView;
        this.tvTitle = textView2;
        this.tvUrl = textView3;
    }

    @NonNull
    public static p1 bind(@NonNull View view) {
        int i10 = R$id.btn_disconnect;
        AppCompatButton appCompatButton = (AppCompatButton) i6.b.findChildViewById(view, i10);
        if (appCompatButton != null) {
            i10 = R$id.network;
            LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
            if (linearLayout != null) {
                i10 = R$id.network_logo;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.network_name;
                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView != null) {
                        i10 = R$id.tv_title;
                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView2 != null) {
                            i10 = R$id.tv_url;
                            TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView3 != null) {
                                return new p1((LinearLayout) view, appCompatButton, linearLayout, imageView, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static p1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_wallet_connected, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16858a;
    }
}
