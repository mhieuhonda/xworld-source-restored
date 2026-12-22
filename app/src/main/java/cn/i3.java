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
public final class i3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16824a;

    @NonNull
    public final FrameLayout inviteBox;

    @NonNull
    public final ImageView ivInvite;

    @NonNull
    public final ImageView ivMessage;

    @NonNull
    public final ImageView ivOpenDrawer;

    @NonNull
    public final ImageView ivXbuild;

    @NonNull
    public final ImageView ivXct;

    @NonNull
    public final ImageView ivXusd;

    @NonNull
    public final LinearLayout llWallet;

    @NonNull
    public final FrameLayout messageBox;

    @NonNull
    public final RelativeLayout rlXbuild;

    @NonNull
    public final RelativeLayout rlXct;

    @NonNull
    public final RelativeLayout rlXusd;

    @NonNull
    public final ConstraintLayout topBar;

    @NonNull
    public final TextView tvInviteBox;

    @NonNull
    public final TextView tvUnread;

    @NonNull
    public final TextView tvXbuild;

    @NonNull
    public final TextView tvXct;

    @NonNull
    public final TextView tvXusd;

    public i3(ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, LinearLayout linearLayout, FrameLayout frameLayout2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f16824a = constraintLayout;
        this.inviteBox = frameLayout;
        this.ivInvite = imageView;
        this.ivMessage = imageView2;
        this.ivOpenDrawer = imageView3;
        this.ivXbuild = imageView4;
        this.ivXct = imageView5;
        this.ivXusd = imageView6;
        this.llWallet = linearLayout;
        this.messageBox = frameLayout2;
        this.rlXbuild = relativeLayout;
        this.rlXct = relativeLayout2;
        this.rlXusd = relativeLayout3;
        this.topBar = constraintLayout2;
        this.tvInviteBox = textView;
        this.tvUnread = textView2;
        this.tvXbuild = textView3;
        this.tvXct = textView4;
        this.tvXusd = textView5;
    }

    @NonNull
    public static i3 bind(@NonNull View view) {
        int i10 = R$id.invite_box;
        FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
        if (frameLayout != null) {
            i10 = R$id.iv_invite;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.iv_message;
                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView2 != null) {
                    i10 = R$id.iv_open_drawer;
                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView3 != null) {
                        i10 = R$id.iv_xbuild;
                        ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView4 != null) {
                            i10 = R$id.iv_xct;
                            ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView5 != null) {
                                i10 = R$id.iv_xusd;
                                ImageView imageView6 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView6 != null) {
                                    i10 = R$id.ll_wallet;
                                    LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                                    if (linearLayout != null) {
                                        i10 = R$id.message_box;
                                        FrameLayout frameLayout2 = (FrameLayout) i6.b.findChildViewById(view, i10);
                                        if (frameLayout2 != null) {
                                            i10 = R$id.rl_xbuild;
                                            RelativeLayout relativeLayout = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                            if (relativeLayout != null) {
                                                i10 = R$id.rl_xct;
                                                RelativeLayout relativeLayout2 = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                                if (relativeLayout2 != null) {
                                                    i10 = R$id.rl_xusd;
                                                    RelativeLayout relativeLayout3 = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                                    if (relativeLayout3 != null) {
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                        i10 = R$id.tv_invite_box;
                                                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView != null) {
                                                            i10 = R$id.tv_unread;
                                                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView2 != null) {
                                                                i10 = R$id.tv_xbuild;
                                                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView3 != null) {
                                                                    i10 = R$id.tv_xct;
                                                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = R$id.tv_xusd;
                                                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView5 != null) {
                                                                            return new i3(constraintLayout, frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, linearLayout, frameLayout2, relativeLayout, relativeLayout2, relativeLayout3, constraintLayout, textView, textView2, textView3, textView4, textView5);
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
    public static i3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static i3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_main_header, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16824a;
    }
}
