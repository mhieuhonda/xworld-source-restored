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
import pro.xworld.app.widget.PostImpView;

/* JADX INFO: loaded from: classes7.dex */
public final class v2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PostImpView f16889a;

    @NonNull
    public final ConstraintLayout clSocial;

    @NonNull
    public final LinearLayout contents;

    @NonNull
    public final FrameLayout flMedia;

    @NonNull
    public final ImageView ivSocialAdd;

    @NonNull
    public final ImageView ivSocialImage;

    @NonNull
    public final ImageView ivSocialLogo;

    @NonNull
    public final ImageView ivSocialVideoPlay;

    @NonNull
    public final PostImpView pivCommunity;

    @NonNull
    public final TextView tvSocialContent;

    @NonNull
    public final TextView tvSocialName;

    @NonNull
    public final TextView tvSocialTime;

    @NonNull
    public final View vFooter;

    @NonNull
    public final View vHeader;

    public v2(PostImpView postImpView, ConstraintLayout constraintLayout, LinearLayout linearLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, PostImpView postImpView2, TextView textView, TextView textView2, TextView textView3, View view, View view2) {
        this.f16889a = postImpView;
        this.clSocial = constraintLayout;
        this.contents = linearLayout;
        this.flMedia = frameLayout;
        this.ivSocialAdd = imageView;
        this.ivSocialImage = imageView2;
        this.ivSocialLogo = imageView3;
        this.ivSocialVideoPlay = imageView4;
        this.pivCommunity = postImpView2;
        this.tvSocialContent = textView;
        this.tvSocialName = textView2;
        this.tvSocialTime = textView3;
        this.vFooter = view;
        this.vHeader = view2;
    }

    @NonNull
    public static v2 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i10 = R$id.cl_social;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.contents;
            LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
            if (linearLayout != null) {
                i10 = R$id.fl_media;
                FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
                if (frameLayout != null) {
                    i10 = R$id.iv_social_add;
                    ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView != null) {
                        i10 = R$id.iv_social_image;
                        ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView2 != null) {
                            i10 = R$id.iv_social_logo;
                            ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView3 != null) {
                                i10 = R$id.iv_social_video_play;
                                ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView4 != null) {
                                    PostImpView postImpView = (PostImpView) view;
                                    i10 = R$id.tv_social_content;
                                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView != null) {
                                        i10 = R$id.tv_social_name;
                                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView2 != null) {
                                            i10 = R$id.tv_social_time;
                                            TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView3 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_footer))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.v_header))) != null) {
                                                return new v2(postImpView, constraintLayout, linearLayout, frameLayout, imageView, imageView2, imageView3, imageView4, postImpView, textView, textView2, textView3, viewFindChildViewById, viewFindChildViewById2);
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
    public static v2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static v2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_social_title_image, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public PostImpView getRoot() {
        return this.f16889a;
    }
}
