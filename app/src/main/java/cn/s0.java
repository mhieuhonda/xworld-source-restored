package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.BuildSpeedView;

/* JADX INFO: loaded from: classes7.dex */
public final class s0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16872a;

    @NonNull
    public final ConstraintLayout clCon1;

    @NonNull
    public final ConstraintLayout clCon2;

    @NonNull
    public final LinearLayout clTip1;

    @NonNull
    public final TextView getSpeed1;

    @NonNull
    public final TextView getSpeed2;

    @NonNull
    public final ImageView ivBack;

    @NonNull
    public final ImageView ivBack1;

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final ImageView ivTip1;

    @NonNull
    public final TextView learnMore;

    @NonNull
    public final BuildSpeedView speed;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvContent1;

    @NonNull
    public final TextView tvTitle1;

    @NonNull
    public final TextView tvTitleTip;

    @NonNull
    public final View view;

    public s0(FrameLayout frameLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView3, BuildSpeedView buildSpeedView, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view) {
        this.f16872a = frameLayout;
        this.clCon1 = constraintLayout;
        this.clCon2 = constraintLayout2;
        this.clTip1 = linearLayout;
        this.getSpeed1 = textView;
        this.getSpeed2 = textView2;
        this.ivBack = imageView;
        this.ivBack1 = imageView2;
        this.ivClose = imageView3;
        this.ivTip1 = imageView4;
        this.learnMore = textView3;
        this.speed = buildSpeedView;
        this.tvContent = textView4;
        this.tvContent1 = textView5;
        this.tvTitle1 = textView6;
        this.tvTitleTip = textView7;
        this.view = view;
    }

    @NonNull
    public static s0 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.cl_con1;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_con2;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.cl_tip1;
                LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                if (linearLayout != null) {
                    i10 = R$id.get_speed1;
                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView != null) {
                        i10 = R$id.get_speed2;
                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView2 != null) {
                            i10 = R$id.iv_back;
                            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView != null) {
                                i10 = R$id.iv_back1;
                                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView2 != null) {
                                    i10 = R$id.iv_close;
                                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView3 != null) {
                                        i10 = R$id.iv_tip1;
                                        ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                        if (imageView4 != null) {
                                            i10 = R$id.learn_more;
                                            TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView3 != null) {
                                                i10 = R$id.speed;
                                                BuildSpeedView buildSpeedView = (BuildSpeedView) i6.b.findChildViewById(view, i10);
                                                if (buildSpeedView != null) {
                                                    i10 = R$id.tv_content;
                                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView4 != null) {
                                                        i10 = R$id.tv_content1;
                                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView5 != null) {
                                                            i10 = R$id.tv_title1;
                                                            TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView6 != null) {
                                                                i10 = R$id.tv_title_tip;
                                                                TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView7 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null) {
                                                                    return new s0((FrameLayout) view, constraintLayout, constraintLayout2, linearLayout, textView, textView2, imageView, imageView2, imageView3, imageView4, textView3, buildSpeedView, textView4, textView5, textView6, textView7, viewFindChildViewById);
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
    public static s0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static s0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_usage_build_introduce, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16872a;
    }
}
