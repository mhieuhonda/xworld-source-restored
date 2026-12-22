package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alphawallet.app.web3.Web3View;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class w0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16892a;

    @NonNull
    public final Web3View webview;

    public w0(ConstraintLayout constraintLayout, Web3View web3View) {
        this.f16892a = constraintLayout;
        this.webview = web3View;
    }

    @NonNull
    public static w0 bind(@NonNull View view) {
        int i10 = R$id.webview;
        Web3View web3View = (Web3View) i6.b.findChildViewById(view, i10);
        if (web3View != null) {
            return new w0((ConstraintLayout) view, web3View);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static w0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_dapp_webview, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16892a;
    }
}
