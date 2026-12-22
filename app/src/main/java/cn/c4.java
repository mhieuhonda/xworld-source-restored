package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.widget.PostImpView;

/* JADX INFO: loaded from: classes7.dex */
public final class c4 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PostImpView f16792a;

    @NonNull
    public final View bottomLine;

    @NonNull
    public final ConstraintLayout clSocial;

    @NonNull
    public final View dot;

    @NonNull
    public final PostImpView pivCommunity;

    @NonNull
    public final View topLine;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final TextView tvTitle;

    public c4(PostImpView postImpView, View view, ConstraintLayout constraintLayout, View view2, PostImpView postImpView2, View view3, TextView textView, TextView textView2, TextView textView3) {
        this.f16792a = postImpView;
        this.bottomLine = view;
        this.clSocial = constraintLayout;
        this.dot = view2;
        this.pivCommunity = postImpView2;
        this.topLine = view3;
        this.tvContent = textView;
        this.tvTime = textView2;
        this.tvTitle = textView3;
    }

    @NonNull
    public static c4 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.bottom_line;
        View viewFindChildViewById2 = i6.b.findChildViewById(view, i10);
        if (viewFindChildViewById2 != null) {
            i10 = R$id.cl_social;
            ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.dot))) != null) {
                PostImpView postImpView = (PostImpView) view;
                i10 = R$id.top_line;
                View viewFindChildViewById3 = i6.b.findChildViewById(view, i10);
                if (viewFindChildViewById3 != null) {
                    i10 = R$id.tv_content;
                    TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                    if (textView != null) {
                        i10 = R$id.tv_time;
                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView2 != null) {
                            i10 = R$id.tv_title;
                            TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView3 != null) {
                                return new c4(postImpView, viewFindChildViewById2, constraintLayout, viewFindChildViewById, postImpView, viewFindChildViewById3, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c4 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static c4 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.listitem_web3_express, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public PostImpView getRoot() {
        return this.f16792a;
    }
}
