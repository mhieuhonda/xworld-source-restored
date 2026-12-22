package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class u3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16885a;

    @NonNull
    public final TextView msg;

    @NonNull
    public final View oval;

    public u3(FrameLayout frameLayout, TextView textView, View view) {
        this.f16885a = frameLayout;
        this.msg = textView;
        this.oval = view;
    }

    @NonNull
    public static u3 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.msg;
        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
        if (textView == null || (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.oval))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        return new u3((FrameLayout) view, textView, viewFindChildViewById);
    }

    @NonNull
    public static u3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static u3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_round_message, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16885a;
    }
}
