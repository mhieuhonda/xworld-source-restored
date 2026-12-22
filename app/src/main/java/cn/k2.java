package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class k2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16833a;

    @NonNull
    public final ConstraintLayout clA;

    @NonNull
    public final ConstraintLayout clAS;

    @NonNull
    public final ImageView ivAgents;

    @NonNull
    public final ImageView ivAgents1;

    @NonNull
    public final ImageView ivAgentsLogo;

    @NonNull
    public final ImageView ivXstocks;

    @NonNull
    public final ImageView ivXstocksLogo;

    @NonNull
    public final TextView tvAgents;

    @NonNull
    public final TextView tvAgents1;

    @NonNull
    public final TextView tvAgentsTitle;

    @NonNull
    public final TextView tvAgentsTitle1;

    @NonNull
    public final TextView tvTokens;

    @NonNull
    public final TextView tvTokensTitle;

    @NonNull
    public final View vAgents;

    @NonNull
    public final View vAgents1;

    @NonNull
    public final Space vB;

    @NonNull
    public final View vXstocks;

    public k2(FrameLayout frameLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view, View view2, Space space, View view3) {
        this.f16833a = frameLayout;
        this.clA = constraintLayout;
        this.clAS = constraintLayout2;
        this.ivAgents = imageView;
        this.ivAgents1 = imageView2;
        this.ivAgentsLogo = imageView3;
        this.ivXstocks = imageView4;
        this.ivXstocksLogo = imageView5;
        this.tvAgents = textView;
        this.tvAgents1 = textView2;
        this.tvAgentsTitle = textView3;
        this.tvAgentsTitle1 = textView4;
        this.tvTokens = textView5;
        this.tvTokensTitle = textView6;
        this.vAgents = view;
        this.vAgents1 = view2;
        this.vB = space;
        this.vXstocks = view3;
    }

    @NonNull
    public static k2 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i10 = R$id.cl_a;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_a_s;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.iv_agents;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.iv_agents1;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.iv_agents_logo;
                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView3 != null) {
                            i10 = R$id.iv_xstocks;
                            ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView4 != null) {
                                i10 = R$id.iv_xstocks_logo;
                                ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView5 != null) {
                                    i10 = R$id.tv_agents;
                                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView != null) {
                                        i10 = R$id.tv_agents1;
                                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView2 != null) {
                                            i10 = R$id.tv_agents_title;
                                            TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView3 != null) {
                                                i10 = R$id.tv_agents_title1;
                                                TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView4 != null) {
                                                    i10 = R$id.tv_tokens;
                                                    TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView5 != null) {
                                                        i10 = R$id.tv_tokens_title;
                                                        TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView6 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_agents))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.v_agents1))) != null) {
                                                            i10 = R$id.v_b;
                                                            Space space = (Space) i6.b.findChildViewById(view, i10);
                                                            if (space != null && (viewFindChildViewById3 = i6.b.findChildViewById(view, (i10 = R$id.v_xstocks))) != null) {
                                                                return new k2((FrameLayout) view, constraintLayout, constraintLayout2, imageView, imageView2, imageView3, imageView4, imageView5, textView, textView2, textView3, textView4, textView5, textView6, viewFindChildViewById, viewFindChildViewById2, space, viewFindChildViewById3);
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
    public static k2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static k2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend_agent, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16833a;
    }
}
