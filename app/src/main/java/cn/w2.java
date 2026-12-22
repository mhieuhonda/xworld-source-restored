package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.widget.PostImpView;

/* JADX INFO: loaded from: classes7.dex */
public final class w2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PostImpView f16894a;

    @NonNull
    public final ConstraintLayout clSocial;

    @NonNull
    public final FrameLayout flMedia;

    @NonNull
    public final ImageView ivSocialAdd;

    @NonNull
    public final ImageView ivSocialComment;

    @NonNull
    public final ImageView ivSocialImage;

    @NonNull
    public final ImageView ivSocialLike;

    @NonNull
    public final ImageView ivSocialLogo;

    @NonNull
    public final ImageView ivSocialVideoPlay;

    @NonNull
    public final PostImpView pivCommunity;

    @NonNull
    public final RelativeLayout rlSocialComment;

    @NonNull
    public final RelativeLayout rlSocialLike;

    @NonNull
    public final TextView tvSocialComment;

    @NonNull
    public final TextView tvSocialContent;

    @NonNull
    public final TextView tvSocialLike;

    @NonNull
    public final TextView tvSocialName;

    @NonNull
    public final TextView tvSocialTime;

    @NonNull
    public final View vFooter;

    @NonNull
    public final View vHeader;

    public w2(PostImpView postImpView, ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, PostImpView postImpView2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view, View view2) {
        this.f16894a = postImpView;
        this.clSocial = constraintLayout;
        this.flMedia = frameLayout;
        this.ivSocialAdd = imageView;
        this.ivSocialComment = imageView2;
        this.ivSocialImage = imageView3;
        this.ivSocialLike = imageView4;
        this.ivSocialLogo = imageView5;
        this.ivSocialVideoPlay = imageView6;
        this.pivCommunity = postImpView2;
        this.rlSocialComment = relativeLayout;
        this.rlSocialLike = relativeLayout2;
        this.tvSocialComment = textView;
        this.tvSocialContent = textView2;
        this.tvSocialLike = textView3;
        this.tvSocialName = textView4;
        this.tvSocialTime = textView5;
        this.vFooter = view;
        this.vHeader = view2;
    }

    @NonNull
    public static w2 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i10 = R$id.cl_social;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.fl_media;
            FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
            if (frameLayout != null) {
                i10 = R$id.iv_social_add;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.iv_social_comment;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.iv_social_image;
                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView3 != null) {
                            i10 = R$id.iv_social_like;
                            ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView4 != null) {
                                i10 = R$id.iv_social_logo;
                                ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView5 != null) {
                                    i10 = R$id.iv_social_video_play;
                                    ImageView imageView6 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView6 != null) {
                                        PostImpView postImpView = (PostImpView) view;
                                        i10 = R$id.rl_social_comment;
                                        RelativeLayout relativeLayout = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                        if (relativeLayout != null) {
                                            i10 = R$id.rl_social_like;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                            if (relativeLayout2 != null) {
                                                i10 = R$id.tv_social_comment;
                                                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView != null) {
                                                    i10 = R$id.tv_social_content;
                                                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView2 != null) {
                                                        i10 = R$id.tv_social_like;
                                                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView3 != null) {
                                                            i10 = R$id.tv_social_name;
                                                            TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView4 != null) {
                                                                i10 = R$id.tv_social_time;
                                                                TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView5 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_footer))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.v_header))) != null) {
                                                                    return new w2(postImpView, constraintLayout, frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, postImpView, relativeLayout, relativeLayout2, textView, textView2, textView3, textView4, textView5, viewFindChildViewById, viewFindChildViewById2);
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
    public static w2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static w2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_social_web3, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public PostImpView getRoot() {
        return this.f16894a;
    }
}
