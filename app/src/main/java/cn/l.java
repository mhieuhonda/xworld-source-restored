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
public final class l implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16835a;

    @NonNull
    public final ConstraintLayout clDisplay;

    @NonNull
    public final ConstraintLayout clPermission;

    @NonNull
    public final ConstraintLayout clPrivacy;

    @NonNull
    public final ConstraintLayout clUsage;

    @NonNull
    public final ImageView iv1;

    @NonNull
    public final ImageView ivDisplay;

    @NonNull
    public final ImageView ivDisplayDone;

    @NonNull
    public final ImageView ivLoading;

    @NonNull
    public final LottieAnimationView ivPermission;

    @NonNull
    public final ImageView ivUsage;

    @NonNull
    public final ImageView ivUsageDone;

    @NonNull
    public final TextView tvAgree;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvContent1;

    @NonNull
    public final TextView tvContent11;

    @NonNull
    public final TextView tvContent12;

    @NonNull
    public final TextView tvDisplayContent;

    @NonNull
    public final TextView tvDisplayTitle;

    @NonNull
    public final TextView tvNext3;

    @NonNull
    public final TextView tvPrivacy;

    @NonNull
    public final TextView tvTitle1;

    @NonNull
    public final TextView tvTitle11;

    @NonNull
    public final TextView tvTitle12;

    @NonNull
    public final TextView tvTitle3;

    @NonNull
    public final TextView tvUsageContent;

    @NonNull
    public final TextView tvUsageTitle;

    public l(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LottieAnimationView lottieAnimationView, ImageView imageView5, ImageView imageView6, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15) {
        this.f16835a = constraintLayout;
        this.clDisplay = constraintLayout2;
        this.clPermission = constraintLayout3;
        this.clPrivacy = constraintLayout4;
        this.clUsage = constraintLayout5;
        this.iv1 = imageView;
        this.ivDisplay = imageView2;
        this.ivDisplayDone = imageView3;
        this.ivLoading = imageView4;
        this.ivPermission = lottieAnimationView;
        this.ivUsage = imageView5;
        this.ivUsageDone = imageView6;
        this.tvAgree = textView;
        this.tvCancel = textView2;
        this.tvContent1 = textView3;
        this.tvContent11 = textView4;
        this.tvContent12 = textView5;
        this.tvDisplayContent = textView6;
        this.tvDisplayTitle = textView7;
        this.tvNext3 = textView8;
        this.tvPrivacy = textView9;
        this.tvTitle1 = textView10;
        this.tvTitle11 = textView11;
        this.tvTitle12 = textView12;
        this.tvTitle3 = textView13;
        this.tvUsageContent = textView14;
        this.tvUsageTitle = textView15;
    }

    @NonNull
    public static l bind(@NonNull View view) {
        int i10 = R$id.cl_display;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_permission;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.cl_privacy;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                if (constraintLayout3 != null) {
                    i10 = R$id.cl_usage;
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                    if (constraintLayout4 != null) {
                        i10 = R$id.iv_1;
                        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView != null) {
                            i10 = R$id.iv_display;
                            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView2 != null) {
                                i10 = R$id.iv_display_done;
                                ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView3 != null) {
                                    i10 = R$id.iv_loading;
                                    ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView4 != null) {
                                        i10 = R$id.iv_permission;
                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) i6.b.findChildViewById(view, i10);
                                        if (lottieAnimationView != null) {
                                            i10 = R$id.iv_usage;
                                            ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                            if (imageView5 != null) {
                                                i10 = R$id.iv_usage_done;
                                                ImageView imageView6 = (ImageView) i6.b.findChildViewById(view, i10);
                                                if (imageView6 != null) {
                                                    i10 = R$id.tv_agree;
                                                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView != null) {
                                                        i10 = R$id.tv_cancel;
                                                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView2 != null) {
                                                            i10 = R$id.tv_content1;
                                                            TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView3 != null) {
                                                                i10 = R$id.tv_content11;
                                                                TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView4 != null) {
                                                                    i10 = R$id.tv_content12;
                                                                    TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView5 != null) {
                                                                        i10 = R$id.tv_display_content;
                                                                        TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView6 != null) {
                                                                            i10 = R$id.tv_display_title;
                                                                            TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView7 != null) {
                                                                                i10 = R$id.tv_next3;
                                                                                TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                if (textView8 != null) {
                                                                                    i10 = R$id.tv_privacy;
                                                                                    TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                    if (textView9 != null) {
                                                                                        i10 = R$id.tv_title1;
                                                                                        TextView textView10 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                        if (textView10 != null) {
                                                                                            i10 = R$id.tv_title11;
                                                                                            TextView textView11 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                            if (textView11 != null) {
                                                                                                i10 = R$id.tv_title12;
                                                                                                TextView textView12 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                if (textView12 != null) {
                                                                                                    i10 = R$id.tv_title3;
                                                                                                    TextView textView13 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                    if (textView13 != null) {
                                                                                                        i10 = R$id.tv_usage_content;
                                                                                                        TextView textView14 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                        if (textView14 != null) {
                                                                                                            i10 = R$id.tv_usage_title;
                                                                                                            TextView textView15 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                            if (textView15 != null) {
                                                                                                                return new l((ConstraintLayout) view, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, imageView, imageView2, imageView3, imageView4, lottieAnimationView, imageView5, imageView6, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15);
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
    public static l inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static l inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_permission_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16835a;
    }
}
