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

/* JADX INFO: loaded from: classes7.dex */
public final class g implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16810a;

    @NonNull
    public final ConstraintLayout clGameContainer;

    @NonNull
    public final FrameLayout gameContainer;

    @NonNull
    public final ImageView ivBg;

    @NonNull
    public final ConstraintLayout roomTopView;

    @NonNull
    public final ImageView topIvMore;

    @NonNull
    public final ImageView topIvToken;

    @NonNull
    public final TextView topTvBalance;

    @NonNull
    public final TextView topTvName;

    @NonNull
    public final View vClick;

    public g(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FrameLayout frameLayout, ImageView imageView, ConstraintLayout constraintLayout3, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2, View view) {
        this.f16810a = constraintLayout;
        this.clGameContainer = constraintLayout2;
        this.gameContainer = frameLayout;
        this.ivBg = imageView;
        this.roomTopView = constraintLayout3;
        this.topIvMore = imageView2;
        this.topIvToken = imageView3;
        this.topTvBalance = textView;
        this.topTvName = textView2;
        this.vClick = view;
    }

    @NonNull
    public static g bind(@NonNull View view) {
        View viewFindChildViewById;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R$id.game_container;
        FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
        if (frameLayout != null) {
            i10 = R$id.iv_bg;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.room_top_view;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                if (constraintLayout2 != null) {
                    i10 = R$id.top_iv_more;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.top_iv_token;
                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView3 != null) {
                            i10 = R$id.top_tv_balance;
                            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView != null) {
                                i10 = R$id.top_tv_name;
                                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView2 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_click))) != null) {
                                    return new g(constraintLayout, constraintLayout, frameLayout, imageView, constraintLayout2, imageView2, imageView3, textView, textView2, viewFindChildViewById);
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
    public static g inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static g inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_game, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16810a;
    }
}
