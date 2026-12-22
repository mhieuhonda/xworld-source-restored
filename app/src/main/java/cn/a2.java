package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class a2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16778a;

    @NonNull
    public final ConstraintLayout clRank;

    @NonNull
    public final ImageView ivRank;

    @NonNull
    public final LinearLayout llRank;

    @NonNull
    public final TextView tvRank;

    @NonNull
    public final TextView tvRankName;

    @NonNull
    public final TextView tvRankValue;

    @NonNull
    public final View view;

    public a2(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, View view) {
        this.f16778a = constraintLayout;
        this.clRank = constraintLayout2;
        this.ivRank = imageView;
        this.llRank = linearLayout;
        this.tvRank = textView;
        this.tvRankName = textView2;
        this.tvRankValue = textView3;
        this.view = view;
    }

    @NonNull
    public static a2 bind(@NonNull View view) {
        View viewFindChildViewById;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R$id.iv_rank;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.ll_rank;
            LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
            if (linearLayout != null) {
                i10 = R$id.tv_rank;
                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                if (textView != null) {
                    i10 = R$id.tv_rank_name;
                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView2 != null) {
                        i10 = R$id.tv_rank_value;
                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView3 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null) {
                            return new a2(constraintLayout, constraintLayout, imageView, linearLayout, textView, textView2, textView3, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static a2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_rank, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16778a;
    }
}
