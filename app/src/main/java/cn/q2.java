package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.google.android.material.tabs.TabLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.DefViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class q2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardView f16864a;

    @NonNull
    public final TabLayout tlTab;

    @NonNull
    public final DefViewPager vpPager;

    public q2(CardView cardView, TabLayout tabLayout, DefViewPager defViewPager) {
        this.f16864a = cardView;
        this.tlTab = tabLayout;
        this.vpPager = defViewPager;
    }

    @NonNull
    public static q2 bind(@NonNull View view) {
        int i10 = R$id.tl_tab;
        TabLayout tabLayout = (TabLayout) i6.b.findChildViewById(view, i10);
        if (tabLayout != null) {
            i10 = R$id.vp_pager;
            DefViewPager defViewPager = (DefViewPager) i6.b.findChildViewById(view, i10);
            if (defViewPager != null) {
                return new q2((CardView) view, tabLayout, defViewPager);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static q2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend_pvp, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public CardView getRoot() {
        return this.f16864a;
    }
}
