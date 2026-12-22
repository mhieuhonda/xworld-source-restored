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
public final class t implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16876a;

    @NonNull
    public final LottieAnimationView lavPer;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvTip;

    @NonNull
    public final TextView tvTitle;

    public t(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2, TextView textView3) {
        this.f16876a = constraintLayout;
        this.lavPer = lottieAnimationView;
        this.tvCancel = textView;
        this.tvTip = textView2;
        this.tvTitle = textView3;
    }

    @NonNull
    public static t bind(@NonNull View view) {
        int i10 = R$id.lav_per;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) i6.b.findChildViewById(view, i10);
        if (lottieAnimationView != null) {
            i10 = R$id.tv_cancel;
            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
            if (textView != null) {
                i10 = R$id.tv_tip;
                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                if (textView2 != null) {
                    i10 = R$id.tv_title;
                    TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView3 != null) {
                        return new t((ConstraintLayout) view, lottieAnimationView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static t inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_transparent_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16876a;
    }
}
