package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class y1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16903a;

    @NonNull
    public final ConstraintLayout clResult;

    @NonNull
    public final ConstraintLayout clUserResult;

    @NonNull
    public final ImageView ivCrown;

    @NonNull
    public final ImageView ivUserLogo;

    @NonNull
    public final ImageView ivUserRank;

    @NonNull
    public final ImageView ivWinValue;

    @NonNull
    public final TextView tvUserName;

    @NonNull
    public final TextView tvUserRank;

    @NonNull
    public final TextView tvUserResult;

    @NonNull
    public final TextView tvUserValue;

    @NonNull
    public final TextView tvWin;

    @NonNull
    public final TextView tvWinValue;

    public y1(FrameLayout frameLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.f16903a = frameLayout;
        this.clResult = constraintLayout;
        this.clUserResult = constraintLayout2;
        this.ivCrown = imageView;
        this.ivUserLogo = imageView2;
        this.ivUserRank = imageView3;
        this.ivWinValue = imageView4;
        this.tvUserName = textView;
        this.tvUserRank = textView2;
        this.tvUserResult = textView3;
        this.tvUserValue = textView4;
        this.tvWin = textView5;
        this.tvWinValue = textView6;
    }

    @NonNull
    public static y1 bind(@NonNull View view) {
        int i10 = R$id.cl_result;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_user_result;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.iv_crown;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.iv_user_logo;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.iv_user_rank;
                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView3 != null) {
                            i10 = R$id.iv_win_value;
                            ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView4 != null) {
                                i10 = R$id.tv_user_name;
                                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView != null) {
                                    i10 = R$id.tv_user_rank;
                                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView2 != null) {
                                        i10 = R$id.tv_user_result;
                                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView3 != null) {
                                            i10 = R$id.tv_user_value;
                                            TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                            if (textView4 != null) {
                                                i10 = R$id.tv_win;
                                                TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView5 != null) {
                                                    i10 = R$id.tv_win_value;
                                                    TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView6 != null) {
                                                        return new y1((FrameLayout) view, constraintLayout, constraintLayout2, imageView, imageView2, imageView3, imageView4, textView, textView2, textView3, textView4, textView5, textView6);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static y1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_dialog_game_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16903a;
    }
}
