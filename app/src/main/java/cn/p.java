package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16855a;

    @NonNull
    public final ImageView ivTop;

    @NonNull
    public final Toolbar toolbar;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final ViewPager vpPager;

    public p(FrameLayout frameLayout, ImageView imageView, Toolbar toolbar, TextView textView, ViewPager viewPager) {
        this.f16855a = frameLayout;
        this.ivTop = imageView;
        this.toolbar = toolbar;
        this.tvTitle = textView;
        this.vpPager = viewPager;
    }

    @NonNull
    public static p bind(@NonNull View view) {
        int i10 = R$id.iv_top;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.toolbar;
            Toolbar toolbar = (Toolbar) i6.b.findChildViewById(view, i10);
            if (toolbar != null) {
                i10 = R$id.tv_title;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null) {
                    i10 = R$id.vp_pager;
                    ViewPager viewPager = (ViewPager) i6.b.findChildViewById(view, i10);
                    if (viewPager != null) {
                        return new p((FrameLayout) view, imageView, toolbar, textView, viewPager);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static p inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_recommend, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16855a;
    }
}
