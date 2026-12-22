package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class l0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16836a;

    @NonNull
    public final ConstraintLayout clDisplay;

    @NonNull
    public final ConstraintLayout clUsage;

    @NonNull
    public final ImageView close;

    @NonNull
    public final ImageView ivDisplay;

    @NonNull
    public final ImageView ivDisplayDone;

    @NonNull
    public final LottieAnimationView ivPermission;

    @NonNull
    public final ImageView ivUsage;

    @NonNull
    public final ImageView ivUsageDone;

    @NonNull
    public final TextView tvDisplayContent;

    @NonNull
    public final TextView tvDisplayTitle;

    @NonNull
    public final TextView tvSetting;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final TextView tvUsageContent;

    @NonNull
    public final TextView tvUsageTitle;

    public l0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView, ImageView imageView2, ImageView imageView3, LottieAnimationView lottieAnimationView, ImageView imageView4, ImageView imageView5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.f16836a = constraintLayout;
        this.clDisplay = constraintLayout2;
        this.clUsage = constraintLayout3;
        this.close = imageView;
        this.ivDisplay = imageView2;
        this.ivDisplayDone = imageView3;
        this.ivPermission = lottieAnimationView;
        this.ivUsage = imageView4;
        this.ivUsageDone = imageView5;
        this.tvDisplayContent = textView;
        this.tvDisplayTitle = textView2;
        this.tvSetting = textView3;
        this.tvTitle = textView4;
        this.tvUsageContent = textView5;
        this.tvUsageTitle = textView6;
    }

    @NonNull
    public static l0 bind(@NonNull View view) {
        int i10 = R$id.cl_display;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_usage;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.close;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.iv_display;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.iv_display_done;
                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView3 != null) {
                            i10 = R$id.iv_permission;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) i6.b.findChildViewById(view, i10);
                            if (lottieAnimationView != null) {
                                i10 = R$id.iv_usage;
                                ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView4 != null) {
                                    i10 = R$id.iv_usage_done;
                                    ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView5 != null) {
                                        i10 = R$id.tv_display_content;
                                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView != null) {
                                            i10 = R$id.tv_display_title;
                                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView2 != null) {
                                                i10 = R$id.tv_setting;
                                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView3 != null) {
                                                    i10 = R$id.tv_title;
                                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView4 != null) {
                                                        i10 = R$id.tv_usage_content;
                                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView5 != null) {
                                                            i10 = R$id.tv_usage_title;
                                                            TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView6 != null) {
                                                                return new l0((ConstraintLayout) view, constraintLayout, constraintLayout2, imageView, imageView2, imageView3, lottieAnimationView, imageView4, imageView5, textView, textView2, textView3, textView4, textView5, textView6);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
    public static l0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static l0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_permission_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16836a;
    }
}
