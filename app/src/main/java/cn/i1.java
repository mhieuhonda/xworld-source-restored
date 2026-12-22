package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.VerSwipeRefreshLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class i1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VerSwipeRefreshLayout f16822a;

    @NonNull
    public final ImageView ivPost;

    @NonNull
    public final ImageView ivSearch;

    @NonNull
    public final VerSwipeRefreshLayout swipeRefreshLayout;

    @NonNull
    public final TabLayout tlTab;

    @NonNull
    public final View view;

    @NonNull
    public final ViewPager vpPager;

    public i1(VerSwipeRefreshLayout verSwipeRefreshLayout, ImageView imageView, ImageView imageView2, VerSwipeRefreshLayout verSwipeRefreshLayout2, TabLayout tabLayout, View view, ViewPager viewPager) {
        this.f16822a = verSwipeRefreshLayout;
        this.ivPost = imageView;
        this.ivSearch = imageView2;
        this.swipeRefreshLayout = verSwipeRefreshLayout2;
        this.tlTab = tabLayout;
        this.view = view;
        this.vpPager = viewPager;
    }

    @NonNull
    public static i1 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.iv_post;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.iv_search;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                VerSwipeRefreshLayout verSwipeRefreshLayout = (VerSwipeRefreshLayout) view;
                i10 = R$id.tl_tab;
                TabLayout tabLayout = (TabLayout) i6.b.findChildViewById(view, i10);
                if (tabLayout != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null) {
                    i10 = R$id.vp_pager;
                    ViewPager viewPager = (ViewPager) i6.b.findChildViewById(view, i10);
                    if (viewPager != null) {
                        return new i1(verSwipeRefreshLayout, imageView, imageView2, verSwipeRefreshLayout, tabLayout, viewFindChildViewById, viewPager);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static i1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_social_tab, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public VerSwipeRefreshLayout getRoot() {
        return this.f16822a;
    }
}
