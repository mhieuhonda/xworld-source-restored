package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class k1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16832a;

    @NonNull
    public final RecyclerView rvRecord;

    @NonNull
    public final TextView searchEmpty;

    public k1(LinearLayout linearLayout, RecyclerView recyclerView, TextView textView) {
        this.f16832a = linearLayout;
        this.rvRecord = recyclerView;
        this.searchEmpty = textView;
    }

    @NonNull
    public static k1 bind(@NonNull View view) {
        int i10 = R$id.rv_record;
        RecyclerView recyclerView = (RecyclerView) i6.b.findChildViewById(view, i10);
        if (recyclerView != null) {
            i10 = R$id.search_empty;
            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
            if (textView != null) {
                return new k1((LinearLayout) view, recyclerView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static k1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_token_record, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16832a;
    }
}
