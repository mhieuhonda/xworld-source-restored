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

/* JADX INFO: loaded from: classes7.dex */
public final class u1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16883a;

    @NonNull
    public final ConstraintLayout clContainer;

    @NonNull
    public final ConstraintLayout clContent;

    @NonNull
    public final FrameLayout flFlipper;

    @NonNull
    public final ImageView ivAgent;

    @NonNull
    public final ImageView ivIcon;

    @NonNull
    public final ImageView ivMore;

    @NonNull
    public final ImageView ivPercent;

    @NonNull
    public final LinearLayout llTag;

    @NonNull
    public final TextView tvAgentTitle;

    @NonNull
    public final TextView tvDes;

    @NonNull
    public final TextView tvDollar;

    @NonNull
    public final TextView tvPercent;

    @NonNull
    public final TextView tvSymbol;

    @NonNull
    public final View vDot;

    @NonNull
    public final View vLine;

    public u1(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view, View view2) {
        this.f16883a = constraintLayout;
        this.clContainer = constraintLayout2;
        this.clContent = constraintLayout3;
        this.flFlipper = frameLayout;
        this.ivAgent = imageView;
        this.ivIcon = imageView2;
        this.ivMore = imageView3;
        this.ivPercent = imageView4;
        this.llTag = linearLayout;
        this.tvAgentTitle = textView;
        this.tvDes = textView2;
        this.tvDollar = textView3;
        this.tvPercent = textView4;
        this.tvSymbol = textView5;
        this.vDot = view;
        this.vLine = view2;
    }

    @NonNull
    public static u1 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R$id.cl_content;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout2 != null) {
            i10 = R$id.fl_flipper;
            FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
            if (frameLayout != null) {
                i10 = R$id.iv_agent;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.iv_icon;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.iv_more;
                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView3 != null) {
                            i10 = R$id.iv_percent;
                            ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView4 != null) {
                                i10 = R$id.ll_tag;
                                LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                                if (linearLayout != null) {
                                    i10 = R$id.tv_agent_title;
                                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView != null) {
                                        i10 = R$id.tv_des;
                                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView2 != null) {
                                            i10 = R$id.tv_dollar;
                                            TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView3 != null) {
                                                i10 = R$id.tv_percent;
                                                TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView4 != null) {
                                                    i10 = R$id.tv_symbol;
                                                    TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView5 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_dot))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.v_line))) != null) {
                                                        return new u1(constraintLayout, constraintLayout, constraintLayout2, frameLayout, imageView, imageView2, imageView3, imageView4, linearLayout, textView, textView2, textView3, textView4, textView5, viewFindChildViewById, viewFindChildViewById2);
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
    public static u1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static u1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_ai_agent, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16883a;
    }
}
