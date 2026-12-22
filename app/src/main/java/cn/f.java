package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16805a;

    @NonNull
    public final ImageView ivIcon;

    @NonNull
    public final ImageView ivTip1;

    @NonNull
    public final ImageView ivTip2;

    @NonNull
    public final ImageView ivTip3;

    @NonNull
    public final RelativeLayout rlTip1;

    @NonNull
    public final RelativeLayout rlTip2;

    @NonNull
    public final RelativeLayout rlTip3;

    @NonNull
    public final TextView tvPrivacy;

    @NonNull
    public final TextView tvSubtitle;

    @NonNull
    public final TextView tvSure;

    @NonNull
    public final TextView tvTitle;

    public f(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f16805a = constraintLayout;
        this.ivIcon = imageView;
        this.ivTip1 = imageView2;
        this.ivTip2 = imageView3;
        this.ivTip3 = imageView4;
        this.rlTip1 = relativeLayout;
        this.rlTip2 = relativeLayout2;
        this.rlTip3 = relativeLayout3;
        this.tvPrivacy = textView;
        this.tvSubtitle = textView2;
        this.tvSure = textView3;
        this.tvTitle = textView4;
    }

    @NonNull
    public static f bind(@NonNull View view) {
        int i10 = R$id.iv_icon;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.iv_tip1;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                i10 = R$id.iv_tip2;
                ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView3 != null) {
                    i10 = R$id.iv_tip3;
                    ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView4 != null) {
                        i10 = R$id.rl_tip1;
                        RelativeLayout relativeLayout = (RelativeLayout) i6.b.findChildViewById(view, i10);
                        if (relativeLayout != null) {
                            i10 = R$id.rl_tip2;
                            RelativeLayout relativeLayout2 = (RelativeLayout) i6.b.findChildViewById(view, i10);
                            if (relativeLayout2 != null) {
                                i10 = R$id.rl_tip3;
                                RelativeLayout relativeLayout3 = (RelativeLayout) i6.b.findChildViewById(view, i10);
                                if (relativeLayout3 != null) {
                                    i10 = R$id.tv_privacy;
                                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView != null) {
                                        i10 = R$id.tv_subtitle;
                                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView2 != null) {
                                            i10 = R$id.tv_sure;
                                            TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView3 != null) {
                                                i10 = R$id.tv_title;
                                                TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView4 != null) {
                                                    return new f((ConstraintLayout) view, imageView, imageView2, imageView3, imageView4, relativeLayout, relativeLayout2, relativeLayout3, textView, textView2, textView3, textView4);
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
    public static f inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static f inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_face_prepare, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16805a;
    }
}
