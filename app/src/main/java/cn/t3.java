package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class t3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16880a;

    @NonNull
    public final LinearLayout container;

    @NonNull
    public final LinearLayout recommend;

    @NonNull
    public final TextView recommendAll;

    @NonNull
    public final TextView tvRecommend;

    public t3(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        this.f16880a = linearLayout;
        this.container = linearLayout2;
        this.recommend = linearLayout3;
        this.recommendAll = textView;
        this.tvRecommend = textView2;
    }

    @NonNull
    public static t3 bind(@NonNull View view) {
        int i10 = R$id.container;
        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
        if (linearLayout != null) {
            i10 = R$id.recommend;
            LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
            if (linearLayout2 != null) {
                i10 = R$id.recommend_all;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null) {
                    i10 = R$id.tv_recommend;
                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView2 != null) {
                        return new t3((LinearLayout) view, linearLayout, linearLayout2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static t3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_recommend_header, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16880a;
    }
}
