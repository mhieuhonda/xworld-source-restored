package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16825a;

    @NonNull
    public final ConstraintLayout clBg;

    @NonNull
    public final ConstraintLayout clGuide;

    @NonNull
    public final FrameLayout flLogin;

    @NonNull
    public final ImageView ivBg;

    @NonNull
    public final ImageView ivLogo1;

    @NonNull
    public final ImageView ivLogo2;

    @NonNull
    public final ImageView ivLogo3;

    @NonNull
    public final ImageView ivLogo4;

    @NonNull
    public final ImageView ivLogo5;

    @NonNull
    public final TextView tvLogin;

    @NonNull
    public final TextView tvPrivacy;

    @NonNull
    public final ViewStub vsLoginNormal;

    @NonNull
    public final ViewStub vsLoginRu;

    public j(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, TextView textView, TextView textView2, ViewStub viewStub, ViewStub viewStub2) {
        this.f16825a = constraintLayout;
        this.clBg = constraintLayout2;
        this.clGuide = constraintLayout3;
        this.flLogin = frameLayout;
        this.ivBg = imageView;
        this.ivLogo1 = imageView2;
        this.ivLogo2 = imageView3;
        this.ivLogo3 = imageView4;
        this.ivLogo4 = imageView5;
        this.ivLogo5 = imageView6;
        this.tvLogin = textView;
        this.tvPrivacy = textView2;
        this.vsLoginNormal = viewStub;
        this.vsLoginRu = viewStub2;
    }

    @NonNull
    public static j bind(@NonNull View view) {
        int i10 = R$id.cl_bg;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_guide;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.fl_login;
                FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
                if (frameLayout != null) {
                    i10 = R$id.iv_bg;
                    ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView != null) {
                        i10 = R$id.iv_logo1;
                        ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView2 != null) {
                            i10 = R$id.iv_logo2;
                            ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView3 != null) {
                                i10 = R$id.iv_logo3;
                                ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView4 != null) {
                                    i10 = R$id.iv_logo4;
                                    ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView5 != null) {
                                        i10 = R$id.iv_logo5;
                                        ImageView imageView6 = (ImageView) i6.b.findChildViewById(view, i10);
                                        if (imageView6 != null) {
                                            i10 = R$id.tv_login;
                                            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView != null) {
                                                i10 = R$id.tv_privacy;
                                                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView2 != null) {
                                                    i10 = R$id.vs_login_normal;
                                                    ViewStub viewStub = (ViewStub) i6.b.findChildViewById(view, i10);
                                                    if (viewStub != null) {
                                                        i10 = R$id.vs_login_ru;
                                                        ViewStub viewStub2 = (ViewStub) i6.b.findChildViewById(view, i10);
                                                        if (viewStub2 != null) {
                                                            return new j((ConstraintLayout) view, constraintLayout, constraintLayout2, frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, textView, textView2, viewStub, viewStub2);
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
    public static j inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static j inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_login, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16825a;
    }
}
