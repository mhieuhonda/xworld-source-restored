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
public final class v3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16890a;

    @NonNull
    public final LinearLayout llSkeleton1;

    @NonNull
    public final LinearLayout llSkeleton2;

    @NonNull
    public final LinearLayout llSkeleton3;

    @NonNull
    public final TextView tvAttentionTitle;

    @NonNull
    public final TextView tvEmptyAttention;

    public v3(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2) {
        this.f16890a = linearLayout;
        this.llSkeleton1 = linearLayout2;
        this.llSkeleton2 = linearLayout3;
        this.llSkeleton3 = linearLayout4;
        this.tvAttentionTitle = textView;
        this.tvEmptyAttention = textView2;
    }

    @NonNull
    public static v3 bind(@NonNull View view) {
        int i10 = R$id.ll_skeleton1;
        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
        if (linearLayout != null) {
            i10 = R$id.ll_skeleton2;
            LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
            if (linearLayout2 != null) {
                i10 = R$id.ll_skeleton3;
                LinearLayout linearLayout3 = (LinearLayout) i6.b.findChildViewById(view, i10);
                if (linearLayout3 != null) {
                    i10 = R$id.tv_attention_title;
                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView != null) {
                        i10 = R$id.tv_empty_attention;
                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView2 != null) {
                            return new v3((LinearLayout) view, linearLayout, linearLayout2, linearLayout3, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static v3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_social_header, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16890a;
    }
}
