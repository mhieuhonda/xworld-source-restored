package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class l3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16839a;

    @NonNull
    public final LottieAnimationView ivPanel3;

    public l3(FrameLayout frameLayout, LottieAnimationView lottieAnimationView) {
        this.f16839a = frameLayout;
        this.ivPanel3 = lottieAnimationView;
    }

    @NonNull
    public static l3 bind(@NonNull View view) {
        int i10 = R$id.iv_panel3;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) i6.b.findChildViewById(view, i10);
        if (lottieAnimationView != null) {
            return new l3((FrameLayout) view, lottieAnimationView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static l3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_panel3, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16839a;
    }
}
