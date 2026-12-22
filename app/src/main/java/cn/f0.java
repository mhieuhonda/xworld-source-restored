package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16806a;

    @NonNull
    public final ConstraintLayout clMyLose;

    @NonNull
    public final ConstraintLayout clMyWin;

    @NonNull
    public final FrameLayout flValue;

    @NonNull
    public final FrameLayout flValue1;

    @NonNull
    public final ImageView ivMyLoseIcon;

    @NonNull
    public final ImageView ivMyWinIcon;

    @NonNull
    public final ImageView ivMyWinValue;

    @NonNull
    public final ImageView ivResultBg;

    @NonNull
    public final ImageView ivResultBg1;

    @NonNull
    public final ImageView ivRivalLoseIcon;

    @NonNull
    public final ImageView ivRivalWinIcon;

    @NonNull
    public final ImageView ivRivalWinValue;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvMyLose;

    @NonNull
    public final TextView tvMyLoseName;

    @NonNull
    public final TextView tvMyWin;

    @NonNull
    public final TextView tvMyWinName;

    @NonNull
    public final TextView tvMyWinValue;

    @NonNull
    public final TextView tvRivalLose;

    @NonNull
    public final TextView tvRivalLoseName;

    @NonNull
    public final TextView tvRivalWin;

    @NonNull
    public final TextView tvRivalWinName;

    @NonNull
    public final TextView tvRivalWinValue;

    @NonNull
    public final TextView tvSure;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final View view;

    @NonNull
    public final View view1;

    public f0(LinearLayout linearLayout, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, View view, View view2) {
        this.f16806a = linearLayout;
        this.clMyLose = constraintLayout;
        this.clMyWin = constraintLayout2;
        this.flValue = frameLayout;
        this.flValue1 = frameLayout2;
        this.ivMyLoseIcon = imageView;
        this.ivMyWinIcon = imageView2;
        this.ivMyWinValue = imageView3;
        this.ivResultBg = imageView4;
        this.ivResultBg1 = imageView5;
        this.ivRivalLoseIcon = imageView6;
        this.ivRivalWinIcon = imageView7;
        this.ivRivalWinValue = imageView8;
        this.tvCancel = textView;
        this.tvMyLose = textView2;
        this.tvMyLoseName = textView3;
        this.tvMyWin = textView4;
        this.tvMyWinName = textView5;
        this.tvMyWinValue = textView6;
        this.tvRivalLose = textView7;
        this.tvRivalLoseName = textView8;
        this.tvRivalWin = textView9;
        this.tvRivalWinName = textView10;
        this.tvRivalWinValue = textView11;
        this.tvSure = textView12;
        this.tvTitle = textView13;
        this.view = view;
        this.view1 = view2;
    }

    @NonNull
    public static f0 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i10 = R$id.cl_my_lose;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_my_win;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.fl_value;
                FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
                if (frameLayout != null) {
                    i10 = R$id.fl_value1;
                    FrameLayout frameLayout2 = (FrameLayout) i6.b.findChildViewById(view, i10);
                    if (frameLayout2 != null) {
                        i10 = R$id.iv_my_lose_icon;
                        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                        if (imageView != null) {
                            i10 = R$id.iv_my_win_icon;
                            ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView2 != null) {
                                i10 = R$id.iv_my_win_value;
                                ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView3 != null) {
                                    i10 = R$id.iv_result_bg;
                                    ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView4 != null) {
                                        i10 = R$id.iv_result_bg1;
                                        ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                        if (imageView5 != null) {
                                            i10 = R$id.iv_rival_lose_icon;
                                            ImageView imageView6 = (ImageView) i6.b.findChildViewById(view, i10);
                                            if (imageView6 != null) {
                                                i10 = R$id.iv_rival_win_icon;
                                                ImageView imageView7 = (ImageView) i6.b.findChildViewById(view, i10);
                                                if (imageView7 != null) {
                                                    i10 = R$id.iv_rival_win_value;
                                                    ImageView imageView8 = (ImageView) i6.b.findChildViewById(view, i10);
                                                    if (imageView8 != null) {
                                                        i10 = R$id.tv_cancel;
                                                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView != null) {
                                                            i10 = R$id.tv_my_lose;
                                                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView2 != null) {
                                                                i10 = R$id.tv_my_lose_name;
                                                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView3 != null) {
                                                                    i10 = R$id.tv_my_win;
                                                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = R$id.tv_my_win_name;
                                                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView5 != null) {
                                                                            i10 = R$id.tv_my_win_value;
                                                                            TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView6 != null) {
                                                                                i10 = R$id.tv_rival_lose;
                                                                                TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                if (textView7 != null) {
                                                                                    i10 = R$id.tv_rival_lose_name;
                                                                                    TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                    if (textView8 != null) {
                                                                                        i10 = R$id.tv_rival_win;
                                                                                        TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                        if (textView9 != null) {
                                                                                            i10 = R$id.tv_rival_win_name;
                                                                                            TextView textView10 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                            if (textView10 != null) {
                                                                                                i10 = R$id.tv_rival_win_value;
                                                                                                TextView textView11 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                if (textView11 != null) {
                                                                                                    i10 = R$id.tv_sure;
                                                                                                    TextView textView12 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                    if (textView12 != null) {
                                                                                                        i10 = R$id.tv_title;
                                                                                                        TextView textView13 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                        if (textView13 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.view1))) != null) {
                                                                                                            return new f0((LinearLayout) view, constraintLayout, constraintLayout2, frameLayout, frameLayout2, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, viewFindChildViewById, viewFindChildViewById2);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static f0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_game_result_two, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public LinearLayout getRoot() {
        return this.f16806a;
    }
}
