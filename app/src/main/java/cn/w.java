package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.WelcomeTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16891a;

    @NonNull
    public final LinearLayout btnRetry;

    @NonNull
    public final ConstraintLayout clProgress;

    @NonNull
    public final ConstraintLayout clStart;

    @NonNull
    public final FrameLayout flContainer;

    @NonNull
    public final ImageView ivWelBg;

    @NonNull
    public final ImageView ivX;

    @NonNull
    public final ProgressBar progress;

    @NonNull
    public final WelcomeTextView ttv;

    @NonNull
    public final TextView tvMessage;

    @NonNull
    public final TextView tvProgress;

    @NonNull
    public final TextView tvRetry;

    @NonNull
    public final TextView tvSkip;

    @NonNull
    public final TextView tvStart;

    @NonNull
    public final TextView tvTip;

    @NonNull
    public final FrameLayout videoContainer;

    @NonNull
    public final View view11;

    @NonNull
    public final View view12;

    @NonNull
    public final View view21;

    @NonNull
    public final View view22;

    @NonNull
    public final View viewPbBg;

    public w(ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ProgressBar progressBar, WelcomeTextView welcomeTextView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, FrameLayout frameLayout2, View view, View view2, View view3, View view4, View view5) {
        this.f16891a = constraintLayout;
        this.btnRetry = linearLayout;
        this.clProgress = constraintLayout2;
        this.clStart = constraintLayout3;
        this.flContainer = frameLayout;
        this.ivWelBg = imageView;
        this.ivX = imageView2;
        this.progress = progressBar;
        this.ttv = welcomeTextView;
        this.tvMessage = textView;
        this.tvProgress = textView2;
        this.tvRetry = textView3;
        this.tvSkip = textView4;
        this.tvStart = textView5;
        this.tvTip = textView6;
        this.videoContainer = frameLayout2;
        this.view11 = view;
        this.view12 = view2;
        this.view21 = view3;
        this.view22 = view4;
        this.viewPbBg = view5;
    }

    @NonNull
    public static w bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        int i10 = R$id.btn_retry;
        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
        if (linearLayout != null) {
            i10 = R$id.cl_progress;
            ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout != null) {
                i10 = R$id.cl_start;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                if (constraintLayout2 != null) {
                    i10 = R$id.fl_container;
                    FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
                    if (frameLayout != null) {
                        i10 = R$id.iv_wel_bg;
                        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView != null) {
                            i10 = R$id.iv_x;
                            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView2 != null) {
                                i10 = R$id.progress;
                                ProgressBar progressBar = (ProgressBar) i6.b.findChildViewById(view, i10);
                                if (progressBar != null) {
                                    i10 = R$id.ttv;
                                    WelcomeTextView welcomeTextView = (WelcomeTextView) i6.b.findChildViewById(view, i10);
                                    if (welcomeTextView != null) {
                                        i10 = R$id.tv_message;
                                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView != null) {
                                            i10 = R$id.tv_progress;
                                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView2 != null) {
                                                i10 = R$id.tv_retry;
                                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView3 != null) {
                                                    i10 = R$id.tv_skip;
                                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView4 != null) {
                                                        i10 = R$id.tv_start;
                                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView5 != null) {
                                                            i10 = R$id.tv_tip;
                                                            TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView6 != null) {
                                                                i10 = R$id.video_container;
                                                                FrameLayout frameLayout2 = (FrameLayout) i6.b.findChildViewById(view, i10);
                                                                if (frameLayout2 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view11))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.view12))) != null && (viewFindChildViewById3 = i6.b.findChildViewById(view, (i10 = R$id.view21))) != null && (viewFindChildViewById4 = i6.b.findChildViewById(view, (i10 = R$id.view22))) != null && (viewFindChildViewById5 = i6.b.findChildViewById(view, (i10 = R$id.view_pb_bg))) != null) {
                                                                    return new w((ConstraintLayout) view, linearLayout, constraintLayout, constraintLayout2, frameLayout, imageView, imageView2, progressBar, welcomeTextView, textView, textView2, textView3, textView4, textView5, textView6, frameLayout2, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static w inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_welcome, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16891a;
    }
}
