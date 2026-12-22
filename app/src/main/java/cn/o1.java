package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class o1 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16852a;

    @NonNull
    public final ImageView appIcon;

    @NonNull
    public final TextView appTitle;

    @NonNull
    public final Barrier barrie;

    @NonNull
    public final Barrier barrier;

    @NonNull
    public final AppCompatButton btnCancel;

    @NonNull
    public final AppCompatButton btnConnect;

    @NonNull
    public final ConstraintLayout content;

    @NonNull
    public final ImageView icon;

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final ImageView line;

    @NonNull
    public final LinearLayout network;

    @NonNull
    public final ImageView networkLogo;

    @NonNull
    public final TextView networkName;

    @NonNull
    public final ProgressBar progress;

    @NonNull
    public final TextView title;

    @NonNull
    public final TextView tvAddr;

    @NonNull
    public final TextView tvSession;

    @NonNull
    public final TextView tvSession1;

    @NonNull
    public final TextView tvSignTitle;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final TextView tvUrl;

    @NonNull
    public final View view;

    public o1(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, Barrier barrier, Barrier barrier2, AppCompatButton appCompatButton, AppCompatButton appCompatButton2, ConstraintLayout constraintLayout2, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, ImageView imageView5, TextView textView2, ProgressBar progressBar, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, View view) {
        this.f16852a = constraintLayout;
        this.appIcon = imageView;
        this.appTitle = textView;
        this.barrie = barrier;
        this.barrier = barrier2;
        this.btnCancel = appCompatButton;
        this.btnConnect = appCompatButton2;
        this.content = constraintLayout2;
        this.icon = imageView2;
        this.ivClose = imageView3;
        this.line = imageView4;
        this.network = linearLayout;
        this.networkLogo = imageView5;
        this.networkName = textView2;
        this.progress = progressBar;
        this.title = textView3;
        this.tvAddr = textView4;
        this.tvSession = textView5;
        this.tvSession1 = textView6;
        this.tvSignTitle = textView7;
        this.tvTitle = textView8;
        this.tvUrl = textView9;
        this.view = view;
    }

    @NonNull
    public static o1 bind(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R$id.app_icon;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView != null) {
            i10 = R$id.app_title;
            TextView textView = (TextView) i6.b.findChildViewById(view, i10);
            if (textView != null) {
                i10 = R$id.barrie;
                Barrier barrier = (Barrier) i6.b.findChildViewById(view, i10);
                if (barrier != null) {
                    i10 = R$id.barrier;
                    Barrier barrier2 = (Barrier) i6.b.findChildViewById(view, i10);
                    if (barrier2 != null) {
                        i10 = R$id.btn_cancel;
                        AppCompatButton appCompatButton = (AppCompatButton) i6.b.findChildViewById(view, i10);
                        if (appCompatButton != null) {
                            i10 = R$id.btn_connect;
                            AppCompatButton appCompatButton2 = (AppCompatButton) i6.b.findChildViewById(view, i10);
                            if (appCompatButton2 != null) {
                                i10 = R$id.content;
                                ConstraintLayout constraintLayout = (ConstraintLayout) i6.b.findChildViewById(view, i10);
                                if (constraintLayout != null) {
                                    i10 = R$id.icon;
                                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                                    if (imageView2 != null) {
                                        i10 = R$id.iv_close;
                                        ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                        if (imageView3 != null) {
                                            i10 = R$id.line;
                                            ImageView imageView4 = (ImageView) i6.b.findChildViewById(view, i10);
                                            if (imageView4 != null) {
                                                i10 = R$id.network;
                                                LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                                                if (linearLayout != null) {
                                                    i10 = R$id.network_logo;
                                                    ImageView imageView5 = (ImageView) i6.b.findChildViewById(view, i10);
                                                    if (imageView5 != null) {
                                                        i10 = R$id.network_name;
                                                        TextView textView2 = (TextView) i6.b.findChildViewById(view, i10);
                                                        if (textView2 != null) {
                                                            i10 = R$id.progress;
                                                            ProgressBar progressBar = (ProgressBar) i6.b.findChildViewById(view, i10);
                                                            if (progressBar != null) {
                                                                i10 = R$id.title;
                                                                TextView textView3 = (TextView) i6.b.findChildViewById(view, i10);
                                                                if (textView3 != null) {
                                                                    i10 = R$id.tv_addr;
                                                                    TextView textView4 = (TextView) i6.b.findChildViewById(view, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = R$id.tv_session;
                                                                        TextView textView5 = (TextView) i6.b.findChildViewById(view, i10);
                                                                        if (textView5 != null) {
                                                                            i10 = R$id.tv_session1;
                                                                            TextView textView6 = (TextView) i6.b.findChildViewById(view, i10);
                                                                            if (textView6 != null) {
                                                                                i10 = R$id.tv_sign_title;
                                                                                TextView textView7 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                if (textView7 != null) {
                                                                                    i10 = R$id.tv_title;
                                                                                    TextView textView8 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                    if (textView8 != null) {
                                                                                        i10 = R$id.tv_url;
                                                                                        TextView textView9 = (TextView) i6.b.findChildViewById(view, i10);
                                                                                        if (textView9 != null && (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.view))) != null) {
                                                                                            return new o1((ConstraintLayout) view, imageView, textView, barrier, barrier2, appCompatButton, appCompatButton2, constraintLayout, imageView2, imageView3, imageView4, linearLayout, imageView5, textView2, progressBar, textView3, textView4, textView5, textView6, textView7, textView8, textView9, viewFindChildViewById);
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
    public static o1 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static o1 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_wallet_connect, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16852a;
    }
}
