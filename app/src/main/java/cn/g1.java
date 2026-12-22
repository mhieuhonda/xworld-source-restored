package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.google.android.material.tabs.TabLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class g1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16812a;

    @NonNull
    public final r2 inRank;

    @NonNull
    public final LinearLayout recyclerView;

    @NonNull
    public final TabLayout tlTab;

    public g1(LinearLayout linearLayout, r2 r2Var, LinearLayout linearLayout2, TabLayout tabLayout) {
        this.f16812a = linearLayout;
        this.inRank = r2Var;
        this.recyclerView = linearLayout2;
        this.tlTab = tabLayout;
    }

    @NonNull
    public static g1 bind(@NonNull View view) {
        int i10 = R$id.in_rank;
        View viewFindChildViewById = i6.b.findChildViewById(view, i10);
        if (viewFindChildViewById != null) {
            r2 r2VarBind = r2.bind(viewFindChildViewById);
            LinearLayout linearLayout = (LinearLayout) view;
            int i11 = R$id.tl_tab;
            TabLayout tabLayout = (TabLayout) i6.b.findChildViewById(view, i11);
            if (tabLayout != null) {
                return new g1(linearLayout, r2VarBind, linearLayout, tabLayout);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static g1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_rank, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16812a;
    }
}
