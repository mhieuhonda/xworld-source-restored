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
import androidx.recyclerview.widget.RecyclerView;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class r2 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16869a;

    @NonNull
    public final ConstraintLayout clRank1;

    @NonNull
    public final ConstraintLayout clRank2;

    @NonNull
    public final ConstraintLayout clRank3;

    @NonNull
    public final ConstraintLayout clRankMe;

    @NonNull
    public final FrameLayout flRankGo;

    @NonNull
    public final ImageView ivRank1;

    @NonNull
    public final ImageView ivRank2;

    @NonNull
    public final ImageView ivRank3;

    @NonNull
    public final ImageView ivRankMe;

    @NonNull
    public final LinearLayout llRank1;

    @NonNull
    public final LinearLayout llRank2;

    @NonNull
    public final LinearLayout llRank3;

    @NonNull
    public final LinearLayout llRankMe;

    @NonNull
    public final RecyclerView rvRank;

    @NonNull
    public final TextView tvRank1Name;

    @NonNull
    public final TextView tvRank1Value;

    @NonNull
    public final TextView tvRank2Name;

    @NonNull
    public final TextView tvRank2Value;

    @NonNull
    public final TextView tvRank3Name;

    @NonNull
    public final TextView tvRank3Value;

    @NonNull
    public final TextView tvRankMe;

    @NonNull
    public final TextView tvRankMeName;

    @NonNull
    public final TextView tvRankMeValue;

    @NonNull
    public final TextView tvRankToast;

    @NonNull
    public final View view1;

    @NonNull
    public final View view2;

    @NonNull
    public final View view3;

    public r2(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, View view, View view2, View view3) {
        this.f16869a = constraintLayout;
        this.clRank1 = constraintLayout2;
        this.clRank2 = constraintLayout3;
        this.clRank3 = constraintLayout4;
        this.clRankMe = constraintLayout5;
        this.flRankGo = frameLayout;
        this.ivRank1 = imageView;
        this.ivRank2 = imageView2;
        this.ivRank3 = imageView3;
        this.ivRankMe = imageView4;
        this.llRank1 = linearLayout;
        this.llRank2 = linearLayout2;
        this.llRank3 = linearLayout3;
        this.llRankMe = linearLayout4;
        this.rvRank = recyclerView;
        this.tvRank1Name = textView;
        this.tvRank1Value = textView2;
        this.tvRank2Name = textView3;
        this.tvRank2Value = textView4;
        this.tvRank3Name = textView5;
        this.tvRank3Value = textView6;
        this.tvRankMe = textView7;
        this.tvRankMeName = textView8;
        this.tvRankMeValue = textView9;
        this.tvRankToast = textView10;
        this.view1 = view;
        this.view2 = view2;
        this.view3 = view3;
    }

    @NonNull
    public static r2 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i10 = R$id.cl_rank1;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.cl_rank2;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
            if (constraintLayout2 != null) {
                i10 = R$id.cl_rank3;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                if (constraintLayout3 != null) {
                    i10 = R$id.cl_rank_me;
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                    if (constraintLayout4 != null) {
                        i10 = R$id.fl_rank_go;
                        FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
                        if (frameLayout != null) {
                            i10 = R$id.iv_rank1;
                            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                            if (imageView != null) {
                                i10 = R$id.iv_rank2;
                                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView2 != null) {
                                    i10 = R$id.iv_rank3;
                                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView3 != null) {
                                        i10 = R$id.iv_rank_me;
                                        ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                        if (imageView4 != null) {
                                            i10 = R$id.ll_rank1;
                                            LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                                            if (linearLayout != null) {
                                                i10 = R$id.ll_rank2;
                                                LinearLayout linearLayout2 = (LinearLayout) i6.b.findChildViewById(view, i10);
                                                if (linearLayout2 != null) {
                                                    i10 = R$id.ll_rank3;
                                                    LinearLayout linearLayout3 = (LinearLayout) i6.b.findChildViewById(view, i10);
                                                    if (linearLayout3 != null) {
                                                        i10 = R$id.ll_rank_me;
                                                        LinearLayout linearLayout4 = (LinearLayout) i6.b.findChildViewById(view, i10);
                                                        if (linearLayout4 != null) {
                                                            i10 = R$id.rv_rank;
                                                            RecyclerView recyclerView = (RecyclerView) i6.b.findChildViewById(view, i10);
                                                            if (recyclerView != null) {
                                                                i10 = R$id.tv_rank1_name;
                                                                TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView != null) {
                                                                    i10 = R$id.tv_rank1_value;
                                                                    TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView2 != null) {
                                                                        i10 = R$id.tv_rank2_name;
                                                                        TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView3 != null) {
                                                                            i10 = R$id.tv_rank2_value;
                                                                            TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView4 != null) {
                                                                                i10 = R$id.tv_rank3_name;
                                                                                TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                if (textView5 != null) {
                                                                                    i10 = R$id.tv_rank3_value;
                                                                                    TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                    if (textView6 != null) {
                                                                                        i10 = R$id.tv_rank_me;
                                                                                        TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                        if (textView7 != null) {
                                                                                            i10 = R$id.tv_rank_me_name;
                                                                                            TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                            if (textView8 != null) {
                                                                                                i10 = R$id.tv_rank_me_value;
                                                                                                TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                if (textView9 != null) {
                                                                                                    i10 = R$id.tv_rank_toast;
                                                                                                    TextView textView10 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                                    if (textView10 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view1))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.view2))) != null && (viewFindChildViewById3 = i6.b.findChildViewById(view, (i10 = R$id.view3))) != null) {
                                                                                                        return new r2((ConstraintLayout) view, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, frameLayout, imageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, linearLayout3, linearLayout4, recyclerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3);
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
    public static r2 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static r2 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.item_recommend_rank, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16869a;
    }
}
