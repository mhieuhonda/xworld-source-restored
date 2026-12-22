package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.tabs.TabLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.DefViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class p2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16859a;

    @NonNull
    public final View bottom;

    @NonNull
    public final DefViewPager pager;

    @NonNull
    public final TextView subtitle;

    @NonNull
    public final TextView title;

    @NonNull
    public final TabLayout tlTab;

    public p2(FrameLayout frameLayout, View view, DefViewPager defViewPager, TextView textView, TextView textView2, TabLayout tabLayout) {
        this.f16859a = frameLayout;
        this.bottom = view;
        this.pager = defViewPager;
        this.subtitle = textView;
        this.title = textView2;
        this.tlTab = tabLayout;
    }

    @NonNull
    public static p2 bind(@NonNull View view) {
        int i10 = R$id.bottom;
        View viewFindChildViewById = i6.b.findChildViewById(view, i10);
        if (viewFindChildViewById != null) {
            i10 = R$id.pager;
            DefViewPager defViewPager = (DefViewPager) i6.b.findChildViewById(view, i10);
            if (defViewPager != null) {
                i10 = R$id.subtitle;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null) {
                    i10 = R$id.title;
                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView2 != null) {
                        i10 = R$id.tl_tab;
                        TabLayout tabLayout = (TabLayout) i6.b.findChildViewById(view, i10);
                        if (tabLayout != null) {
                            return new p2((FrameLayout) view, viewFindChildViewById, defViewPager, textView, textView2, tabLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static p2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend_offerwall, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16859a;
    }
}
