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
public final class x3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16900a;

    @NonNull
    public final ConstraintLayout clContent;

    @NonNull
    public final ConstraintLayout clHighlightAgent;

    @NonNull
    public final ImageView ivAgent;

    @NonNull
    public final ImageView ivPercent;

    @NonNull
    public final LinearLayout llHighlight;

    @NonNull
    public final LinearLayout llTag;

    @NonNull
    public final TextView tvAgentT;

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
    public final TextView tvTransfer;

    @NonNull
    public final View vDot;

    public x3(FrameLayout frameLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view) {
        this.f16900a = frameLayout;
        this.clContent = constraintLayout;
        this.clHighlightAgent = constraintLayout2;
        this.ivAgent = imageView;
        this.ivPercent = imageView2;
        this.llHighlight = linearLayout;
        this.llTag = linearLayout2;
        this.tvAgentT = textView;
        this.tvAgentTitle = textView2;
        this.tvDes = textView3;
        this.tvDollar = textView4;
        this.tvPercent = textView5;
        this.tvSymbol = textView6;
        this.tvTransfer = textView7;
        this.vDot = view;
    }

    @NonNull
    public static x3 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.cl_content;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_highlight_agent;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.iv_agent;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.iv_percent;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.ll_highlight;
                        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                        if (linearLayout != null) {
                            i10 = R$id.ll_tag;
                            LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
                            if (linearLayout2 != null) {
                                i10 = R$id.tv_agent_t;
                                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView != null) {
                                    i10 = R$id.tv_agent_title;
                                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView2 != null) {
                                        i10 = R$id.tv_des;
                                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView3 != null) {
                                            i10 = R$id.tv_dollar;
                                            TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView4 != null) {
                                                i10 = R$id.tv_percent;
                                                TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView5 != null) {
                                                    i10 = R$id.tv_symbol;
                                                    TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView6 != null) {
                                                        i10 = R$id.tv_transfer;
                                                        TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView7 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_dot))) != null) {
                                                            return new x3((FrameLayout) view, constraintLayout, constraintLayout2, imageView, imageView2, linearLayout, linearLayout2, textView, textView2, textView3, textView4, textView5, textView6, textView7, viewFindChildViewById);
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
    public static x3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static x3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_wallet_token_header, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16900a;
    }
}
