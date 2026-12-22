package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class r1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16868a;

    @NonNull
    public final ImageView back;

    @NonNull
    public final ImageView cancel;

    @NonNull
    public final FrameLayout fragmentContainer;

    public r1(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, FrameLayout frameLayout) {
        this.f16868a = linearLayout;
        this.back = imageView;
        this.cancel = imageView2;
        this.fragmentContainer = frameLayout;
    }

    @NonNull
    public static r1 bind(@NonNull View view) {
        int i10 = R$id.back;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.cancel;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                i10 = R$id.fragment_container;
                FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
                if (frameLayout != null) {
                    return new r1((LinearLayout) view, imageView, imageView2, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static r1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_wallet_connection_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16868a;
    }
}
