package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class n1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16847a;

    @NonNull
    public final FrameLayout clContainer;

    @NonNull
    public final ImageView create;

    @NonNull
    public final ImageView exchangeHistory;

    @NonNull
    public final ImageView scan;

    @NonNull
    public final ImageView settings;

    @NonNull
    public final TabLayout tlTab;

    @NonNull
    public final FrameLayout vote;

    @NonNull
    public final ViewPager vpPager;

    public n1(FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TabLayout tabLayout, FrameLayout frameLayout3, ViewPager viewPager) {
        this.f16847a = frameLayout;
        this.clContainer = frameLayout2;
        this.create = imageView;
        this.exchangeHistory = imageView2;
        this.scan = imageView3;
        this.settings = imageView4;
        this.tlTab = tabLayout;
        this.vote = frameLayout3;
        this.vpPager = viewPager;
    }

    @NonNull
    public static n1 bind(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i10 = R$id.create;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.exchange_history;
            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView2 != null) {
                i10 = R$id.scan;
                ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView3 != null) {
                    i10 = R$id.settings;
                    ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView4 != null) {
                        i10 = R$id.tl_tab;
                        TabLayout tabLayout = (TabLayout) i6.b.findChildViewById(view, i10);
                        if (tabLayout != null) {
                            i10 = R$id.vote;
                            FrameLayout frameLayout2 = (FrameLayout) i6.b.findChildViewById(view, i10);
                            if (frameLayout2 != null) {
                                i10 = R$id.vp_pager;
                                ViewPager viewPager = (ViewPager) i6.b.findChildViewById(view, i10);
                                if (viewPager != null) {
                                    return new n1(frameLayout, frameLayout, imageView, imageView2, imageView3, imageView4, tabLayout, frameLayout2, viewPager);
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
    public static n1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static n1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_wallet, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16847a;
    }
}
