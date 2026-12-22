package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class l1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16837a;

    @NonNull
    public final ConstraintLayout clTask;

    @NonNull
    public final FrameLayout coordinatorLayout;

    @NonNull
    public final ImageView ivComment;

    @NonNull
    public final ImageView ivIcon;

    @NonNull
    public final ImageView ivLike;

    @NonNull
    public final ImageView ivPreview;

    @NonNull
    public final TextView label;

    @NonNull
    public final LinearLayout llContent;

    @NonNull
    public final ImageView logo;

    @NonNull
    public final RelativeLayout rlComment;

    @NonNull
    public final RelativeLayout rlLike;

    @NonNull
    public final TextView score;

    @NonNull
    public final LinearLayout tags;

    @NonNull
    public final TextView title;

    @NonNull
    public final TextView tvComment;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvGo;

    @NonNull
    public final TextView tvLike;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final FrameLayout videoPlayerContainer;

    public l1(FrameLayout frameLayout, ConstraintLayout constraintLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView, LinearLayout linearLayout, ImageView imageView5, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView2, LinearLayout linearLayout2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, FrameLayout frameLayout3) {
        this.f16837a = frameLayout;
        this.clTask = constraintLayout;
        this.coordinatorLayout = frameLayout2;
        this.ivComment = imageView;
        this.ivIcon = imageView2;
        this.ivLike = imageView3;
        this.ivPreview = imageView4;
        this.label = textView;
        this.llContent = linearLayout;
        this.logo = imageView5;
        this.rlComment = relativeLayout;
        this.rlLike = relativeLayout2;
        this.score = textView2;
        this.tags = linearLayout2;
        this.title = textView3;
        this.tvComment = textView4;
        this.tvContent = textView5;
        this.tvGo = textView6;
        this.tvLike = textView7;
        this.tvName = textView8;
        this.videoPlayerContainer = frameLayout3;
    }

    @NonNull
    public static l1 bind(@NonNull View view) {
        int i10 = R$id.cl_task;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i10 = R$id.iv_comment;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.iv_icon;
                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView2 != null) {
                    i10 = R$id.iv_like;
                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView3 != null) {
                        i10 = R$id.iv_preview;
                        ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView4 != null) {
                            i10 = R$id.label;
                            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView != null) {
                                i10 = R$id.ll_content;
                                LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                                if (linearLayout != null) {
                                    i10 = R$id.logo;
                                    ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView5 != null) {
                                        i10 = R$id.rl_comment;
                                        RelativeLayout relativeLayout = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                        if (relativeLayout != null) {
                                            i10 = R$id.rl_like;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                            if (relativeLayout2 != null) {
                                                i10 = R$id.score;
                                                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView2 != null) {
                                                    i10 = R$id.tags;
                                                    LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
                                                    if (linearLayout2 != null) {
                                                        i10 = R$id.title;
                                                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView3 != null) {
                                                            i10 = R$id.tv_comment;
                                                            TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView4 != null) {
                                                                i10 = R$id.tv_content;
                                                                TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView5 != null) {
                                                                    i10 = R$id.tv_go;
                                                                    TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView6 != null) {
                                                                        i10 = R$id.tv_like;
                                                                        TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView7 != null) {
                                                                            i10 = R$id.tv_name;
                                                                            TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView8 != null) {
                                                                                i10 = R$id.video_player_container;
                                                                                FrameLayout frameLayout2 = (FrameLayout) i6.b.findChildViewById(view, i10);
                                                                                if (frameLayout2 != null) {
                                                                                    return new l1(frameLayout, constraintLayout, frameLayout, imageView, imageView2, imageView3, imageView4, textView, linearLayout, imageView5, relativeLayout, relativeLayout2, textView2, linearLayout2, textView3, textView4, textView5, textView6, textView7, textView8, frameLayout2);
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
    public static l1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static l1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_video_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16837a;
    }
}
