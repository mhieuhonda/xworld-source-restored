package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.pay.CodeInputView;
import pro.xworld.app.pay.DigitBoardView;

/* JADX INFO: loaded from: classes7.dex */
public final class k0 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16831a;

    @NonNull
    public final TextView actPaySubmit;

    @NonNull
    public final CodeInputView civPassword;

    @NonNull
    public final ConstraintLayout clPayContent;

    @NonNull
    public final ConstraintLayout clPayLoading;

    @NonNull
    public final ConstraintLayout clPayValue;

    @NonNull
    public final DigitBoardView dbvBoard;

    @NonNull
    public final ImageView ivPayClose;

    @NonNull
    public final ImageView ivPayLoading;

    @NonNull
    public final ImageView ivPayUsdt;

    @NonNull
    public final ImageView ivUsdtBalanceUn;

    @NonNull
    public final TextView tvPayLoading;

    @NonNull
    public final TextView tvPayTip1;

    @NonNull
    public final TextView tvPayTip2;

    @NonNull
    public final TextView tvPayTitle;

    @NonNull
    public final TextView tvUsdt;

    @NonNull
    public final TextView tvUsdtBalance;

    @NonNull
    public final TextView tvUsdtBalanceName;

    @NonNull
    public final TextView tvValue;

    @NonNull
    public final View view;

    @NonNull
    public final View viewUsdt;

    public k0(ConstraintLayout constraintLayout, TextView textView, CodeInputView codeInputView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, DigitBoardView digitBoardView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, View view, View view2) {
        this.f16831a = constraintLayout;
        this.actPaySubmit = textView;
        this.civPassword = codeInputView;
        this.clPayContent = constraintLayout2;
        this.clPayLoading = constraintLayout3;
        this.clPayValue = constraintLayout4;
        this.dbvBoard = digitBoardView;
        this.ivPayClose = imageView;
        this.ivPayLoading = imageView2;
        this.ivPayUsdt = imageView3;
        this.ivUsdtBalanceUn = imageView4;
        this.tvPayLoading = textView2;
        this.tvPayTip1 = textView3;
        this.tvPayTip2 = textView4;
        this.tvPayTitle = textView5;
        this.tvUsdt = textView6;
        this.tvUsdtBalance = textView7;
        this.tvUsdtBalanceName = textView8;
        this.tvValue = textView9;
        this.view = view;
        this.viewUsdt = view2;
    }

    @NonNull
    public static k0 bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i10 = R$id.act_pay_submit;
        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
        if (textView != null) {
            i10 = R$id.civ_password;
            CodeInputView codeInputView = (CodeInputView) i6.b.findChildViewById(view, i10);
            if (codeInputView != null) {
                i10 = R$id.cl_pay_content;
                ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                if (constraintLayout != null) {
                    i10 = R$id.cl_pay_loading;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                    if (constraintLayout2 != null) {
                        i10 = R$id.cl_pay_value;
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                        if (constraintLayout3 != null) {
                            i10 = R$id.dbv_board;
                            DigitBoardView digitBoardView = (DigitBoardView) i6.b.findChildViewById(view, i10);
                            if (digitBoardView != null) {
                                i10 = R$id.iv_pay_close;
                                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView != null) {
                                    i10 = R$id.iv_pay_loading;
                                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView2 != null) {
                                        i10 = R$id.iv_pay_usdt;
                                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                        if (imageView3 != null) {
                                            i10 = R$id.iv_usdt_balance_un;
                                            ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                            if (imageView4 != null) {
                                                i10 = R$id.tv_pay_loading;
                                                TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                if (textView2 != null) {
                                                    i10 = R$id.tv_pay_tip1;
                                                    TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                    if (textView3 != null) {
                                                        i10 = R$id.tv_pay_tip2;
                                                        TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView4 != null) {
                                                            i10 = R$id.tv_pay_title;
                                                            TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                            if (textView5 != null) {
                                                                i10 = R$id.tv_usdt;
                                                                TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView6 != null) {
                                                                    i10 = R$id.tv_usdt_balance;
                                                                    TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView7 != null) {
                                                                        i10 = R$id.tv_usdt_balance_name;
                                                                        TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView8 != null) {
                                                                            i10 = R$id.tv_value;
                                                                            TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView9 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null && (viewFindChildViewById2 = i6.b.findChildViewById(view, (i10 = R$id.view_usdt))) != null) {
                                                                                return new k0((ConstraintLayout) view, textView, codeInputView, constraintLayout, constraintLayout2, constraintLayout3, digitBoardView, imageView, imageView2, imageView3, imageView4, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, viewFindChildViewById, viewFindChildViewById2);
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
    public static k0 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static k0 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_pay_password, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16831a;
    }
}
