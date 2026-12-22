package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.bottomtab.RoundMessageView;

/* JADX INFO: loaded from: classes7.dex */
public final class a3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16779a;

    @NonNull
    public final FrameLayout background;

    @NonNull
    public final FrameLayout flIcon;

    @NonNull
    public final ImageView icon;

    @NonNull
    public final ImageView iconBg;

    @NonNull
    public final ImageView iconBg1;

    @NonNull
    public final LottieAnimationView lavIcon;

    @NonNull
    public final RoundMessageView messages;

    @NonNull
    public final TextView title;

    @NonNull
    public final TextView tvTip;

    public a3(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, ImageView imageView, ImageView imageView2, ImageView imageView3, LottieAnimationView lottieAnimationView, RoundMessageView roundMessageView, TextView textView, TextView textView2) {
        this.f16779a = frameLayout;
        this.background = frameLayout2;
        this.flIcon = frameLayout3;
        this.icon = imageView;
        this.iconBg = imageView2;
        this.iconBg1 = imageView3;
        this.lavIcon = lottieAnimationView;
        this.messages = roundMessageView;
        this.title = textView;
        this.tvTip = textView2;
    }

    @NonNull
    public static a3 bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i10 = R$id.fl_icon;
        FrameLayout frameLayout2 = (FrameLayout) i6.b.findChildViewById(view, i10);
        if (frameLayout2 != null) {
            i10 = R$id.icon;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.icon_bg;
                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView2 != null) {
                    i10 = R$id.icon_bg1;
                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView3 != null) {
                        i10 = R$id.lav_icon;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) i6.b.findChildViewById(view, i10);
                        if (lottieAnimationView != null) {
                            i10 = R$id.messages;
                            RoundMessageView roundMessageView = (RoundMessageView) i6.b.findChildViewById(view, i10);
                            if (roundMessageView != null) {
                                i10 = R$id.title;
                                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView != null) {
                                    i10 = R$id.tv_tip;
                                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView2 != null) {
                                        return new a3(frameLayout, frameLayout, frameLayout2, imageView, imageView2, imageView3, lottieAnimationView, roundMessageView, textView, textView2);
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
    public static a3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static a3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_bottom_tab, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16779a;
    }
}
