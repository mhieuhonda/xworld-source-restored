package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class q1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16863a;

    @NonNull
    public final LinearLayout connectionsContainer;

    @NonNull
    public final TextView empty;

    public q1(FrameLayout frameLayout, LinearLayout linearLayout, TextView textView) {
        this.f16863a = frameLayout;
        this.connectionsContainer = linearLayout;
        this.empty = textView;
    }

    @NonNull
    public static q1 bind(@NonNull View view) {
        int i10 = R$id.connections_container;
        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
        if (linearLayout != null) {
            i10 = R$id.empty;
            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
            if (textView != null) {
                return new q1((FrameLayout) view, linearLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static q1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_wallet_connection, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16863a;
    }
}
