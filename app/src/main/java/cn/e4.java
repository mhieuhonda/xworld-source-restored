package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.CircleProgressView;

/* JADX INFO: loaded from: classes7.dex */
public final class e4 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16804a;

    @NonNull
    public final CircleProgressView cpvProgress;

    @NonNull
    public final FrameLayout flProgress;

    @NonNull
    public final ImageView ivI;

    @NonNull
    public final ImageView ivProgress;

    @NonNull
    public final ImageView ivSweep;

    @NonNull
    public final ConstraintLayout llGuide;

    @NonNull
    public final TextView tvGuide;

    @NonNull
    public final TextView tvProgress;

    public e4(ConstraintLayout constraintLayout, CircleProgressView circleProgressView, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout2, TextView textView, TextView textView2) {
        this.f16804a = constraintLayout;
        this.cpvProgress = circleProgressView;
        this.flProgress = frameLayout;
        this.ivI = imageView;
        this.ivProgress = imageView2;
        this.ivSweep = imageView3;
        this.llGuide = constraintLayout2;
        this.tvGuide = textView;
        this.tvProgress = textView2;
    }

    @NonNull
    public static e4 bind(@NonNull View view) {
        int i10 = R$id.cpv_progress;
        CircleProgressView circleProgressView = (CircleProgressView) i6.b.findChildViewById(view, i10);
        if (circleProgressView != null) {
            i10 = R$id.fl_progress;
            FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
            if (frameLayout != null) {
                i10 = R$id.iv_i;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.iv_progress;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.iv_sweep;
                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView3 != null) {
                            i10 = R$id.ll_guide;
                            ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                            if (constraintLayout != null) {
                                i10 = R$id.tv_guide;
                                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView != null) {
                                    i10 = R$id.tv_progress;
                                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView2 != null) {
                                        return new e4((ConstraintLayout) view, circleProgressView, frameLayout, imageView, imageView2, imageView3, constraintLayout, textView, textView2);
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
    public static e4 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static e4 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.view_web_progress, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16804a;
    }
}
