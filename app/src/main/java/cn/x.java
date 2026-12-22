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

/* JADX INFO: loaded from: classes7.dex */
public final class x implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16896a;

    @NonNull
    public final ConstraintLayout clAccount;

    @NonNull
    public final ImageView ivBack;

    @NonNull
    public final ImageView ivIcon;

    @NonNull
    public final ImageView ivLoading;

    @NonNull
    public final TextView tvAddress;

    @NonNull
    public final TextView tvBindTitle;

    @NonNull
    public final TextView tvNickName;

    @NonNull
    public final TextView tvSure;

    @NonNull
    public final TextView tvUserId;

    @NonNull
    public final View view;

    public x(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view) {
        this.f16896a = constraintLayout;
        this.clAccount = constraintLayout2;
        this.ivBack = imageView;
        this.ivIcon = imageView2;
        this.ivLoading = imageView3;
        this.tvAddress = textView;
        this.tvBindTitle = textView2;
        this.tvNickName = textView3;
        this.tvSure = textView4;
        this.tvUserId = textView5;
        this.view = view;
    }

    @NonNull
    public static x bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.cl_account;
        ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
        if (constraintLayout != null) {
            i10 = R$id.iv_back;
            ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
            if (imageView != null) {
                i10 = R$id.iv_icon;
                ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView2 != null) {
                    i10 = R$id.iv_loading;
                    ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView3 != null) {
                        i10 = R$id.tv_address;
                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView != null) {
                            i10 = R$id.tv_bind_title;
                            TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                            if (textView2 != null) {
                                i10 = R$id.tv_nick_name;
                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                if (textView3 != null) {
                                    i10 = R$id.tv_sure;
                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                    if (textView4 != null) {
                                        i10 = R$id.tv_user_id;
                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                        if (textView5 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null) {
                                            return new x((ConstraintLayout) view, constraintLayout, imageView, imageView2, imageView3, textView, textView2, textView3, textView4, textView5, viewFindChildViewById);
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
    public static x inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static x inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_xworld_bind, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16896a;
    }
}
