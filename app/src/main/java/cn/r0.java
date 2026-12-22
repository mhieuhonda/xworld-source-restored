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
public final class r0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16867a;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvSubTitle;

    @NonNull
    public final TextView tvSure;

    @NonNull
    public final TextView tvTitle;

    public r0(FrameLayout frameLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f16867a = frameLayout;
        this.tvCancel = textView;
        this.tvSubTitle = textView2;
        this.tvSure = textView3;
        this.tvTitle = textView4;
    }

    @NonNull
    public static r0 bind(@NonNull View view) {
        int i10 = R$id.tv_cancel;
        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
        if (textView != null) {
            i10 = R$id.tv_sub_title;
            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
            if (textView2 != null) {
                i10 = R$id.tv_sure;
                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                if (textView3 != null) {
                    i10 = R$id.tv_title;
                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView4 != null) {
                        return new r0((FrameLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static r0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_update_app, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16867a;
    }
}
