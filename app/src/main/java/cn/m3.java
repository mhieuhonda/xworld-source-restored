package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class m3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16844a;

    @NonNull
    public final LottieAnimationView lavLoading;

    @NonNull
    public final ConstraintLayout rootLly;

    @NonNull
    public final TextView tvText;

    public m3(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, TextView textView) {
        this.f16844a = constraintLayout;
        this.lavLoading = lottieAnimationView;
        this.rootLly = constraintLayout2;
        this.tvText = textView;
    }

    @NonNull
    public static m3 bind(@NonNull View view) {
        int i10 = R$id.lav_loading;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) i6.b.findChildViewById(view, i10);
        if (lottieAnimationView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i11 = R$id.tv_text;
            TextView textView = (TextView) i6.b.findChildViewById(view, i11);
            if (textView != null) {
                return new m3(constraintLayout, lottieAnimationView, constraintLayout, textView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static m3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_progress_dialog1, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16844a;
    }
}
