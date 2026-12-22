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
public final class p3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f16860a;

    @NonNull
    public final ConstraintLayout container1;

    @NonNull
    public final ConstraintLayout container2;

    @NonNull
    public final FrameLayout flGo1;

    @NonNull
    public final FrameLayout flGo2;

    @NonNull
    public final ImageView ivIcon1;

    @NonNull
    public final ImageView ivIcon2;

    @NonNull
    public final TextView tvTitle1;

    @NonNull
    public final TextView tvTitle2;

    public p3(View view, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        this.f16860a = view;
        this.container1 = constraintLayout;
        this.container2 = constraintLayout2;
        this.flGo1 = frameLayout;
        this.flGo2 = frameLayout2;
        this.ivIcon1 = imageView;
        this.ivIcon2 = imageView2;
        this.tvTitle1 = textView;
        this.tvTitle2 = textView2;
    }

    @NonNull
    public static p3 bind(@NonNull View view) {
        int i10 = R$id.container1;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.container2;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.fl_go1;
                FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
                if (frameLayout != null) {
                    i10 = R$id.fl_go2;
                    FrameLayout frameLayout2 = (FrameLayout) i6.b.findChildViewById(view, i10);
                    if (frameLayout2 != null) {
                        i10 = R$id.iv_icon1;
                        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView != null) {
                            i10 = R$id.iv_icon2;
                            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView2 != null) {
                                i10 = R$id.tv_title1;
                                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView != null) {
                                    i10 = R$id.tv_title2;
                                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView2 != null) {
                                        return new p3(view, constraintLayout, constraintLayout2, frameLayout, frameLayout2, imageView, imageView2, textView, textView2);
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
    public static p3 inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.layout_recently_task1, viewGroup);
        return bind(viewGroup);
    }

    @Override // i6.a
    @NonNull
    public View getRoot() {
        return this.f16860a;
    }
}
