package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class h1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f16817a;

    @NonNull
    public final RecyclerView recyclerView;

    public h1(RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.f16817a = recyclerView;
        this.recyclerView = recyclerView2;
    }

    @NonNull
    public static h1 bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return new h1(recyclerView, recyclerView);
    }

    @NonNull
    public static h1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static h1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_social, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public RecyclerView getRoot() {
        return this.f16817a;
    }
}
