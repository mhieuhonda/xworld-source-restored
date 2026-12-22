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
import androidx.recyclerview.widget.RecyclerView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class e1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16801a;

    @NonNull
    public final LinearLayout bottomBar;

    @NonNull
    public final ProgressBar circleProgress;

    @NonNull
    public final ImageView ivLike;

    @NonNull
    public final ImageView ivReply;

    @NonNull
    public final LinearLayout like;

    @NonNull
    public final LinearLayout listContainer;

    @NonNull
    public final RecyclerView recyclerview;

    @NonNull
    public final LinearLayout reply;

    @NonNull
    public final TextView tvLikeNum;

    @NonNull
    public final TextView tvReplyEditor;

    @NonNull
    public final TextView tvReplyNum;

    public e1(FrameLayout frameLayout, LinearLayout linearLayout, ProgressBar progressBar, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, LinearLayout linearLayout3, RecyclerView recyclerView, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3) {
        this.f16801a = frameLayout;
        this.bottomBar = linearLayout;
        this.circleProgress = progressBar;
        this.ivLike = imageView;
        this.ivReply = imageView2;
        this.like = linearLayout2;
        this.listContainer = linearLayout3;
        this.recyclerview = recyclerView;
        this.reply = linearLayout4;
        this.tvLikeNum = textView;
        this.tvReplyEditor = textView2;
        this.tvReplyNum = textView3;
    }

    @NonNull
    public static e1 bind(@NonNull View view) {
        int i10 = R$id.bottom_bar;
        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
        if (linearLayout != null) {
            i10 = R$id.circle_progress;
            ProgressBar progressBar = (ProgressBar) i6.b.findChildViewById(view, i10);
            if (progressBar != null) {
                i10 = R$id.iv_like;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.iv_reply;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.like;
                        LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
                        if (linearLayout2 != null) {
                            i10 = R$id.list_container;
                            LinearLayout linearLayout3 = (LinearLayout) i6.b.findChildViewById(view, i10);
                            if (linearLayout3 != null) {
                                i10 = R$id.recyclerview;
                                RecyclerView recyclerView = (RecyclerView) i6.b.findChildViewById(view, i10);
                                if (recyclerView != null) {
                                    i10 = R$id.reply;
                                    LinearLayout linearLayout4 = (LinearLayout) i6.b.findChildViewById(view, i10);
                                    if (linearLayout4 != null) {
                                        i10 = R$id.tv_like_num;
                                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView != null) {
                                            i10 = R$id.tv_reply_editor;
                                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView2 != null) {
                                                i10 = R$id.tv_reply_num;
                                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView3 != null) {
                                                    return new e1((FrameLayout) view, linearLayout, progressBar, imageView, imageView2, linearLayout2, linearLayout3, recyclerView, linearLayout4, textView, textView2, textView3);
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
    public static e1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static e1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_post_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16801a;
    }
}
