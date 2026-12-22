package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.views.WebProgressView;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16886a;

    @NonNull
    public final ImageButton btnBack;

    @NonNull
    public final ImageButton btnClose;

    @NonNull
    public final FrameLayout flContainer;

    @NonNull
    public final ConstraintLayout llRoot;

    @NonNull
    public final RelativeLayout toobar;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final WebProgressView wpvProgress;

    public v(ConstraintLayout constraintLayout, ImageButton imageButton, ImageButton imageButton2, FrameLayout frameLayout, ConstraintLayout constraintLayout2, RelativeLayout relativeLayout, TextView textView, WebProgressView webProgressView) {
        this.f16886a = constraintLayout;
        this.btnBack = imageButton;
        this.btnClose = imageButton2;
        this.flContainer = frameLayout;
        this.llRoot = constraintLayout2;
        this.toobar = relativeLayout;
        this.tvTitle = textView;
        this.wpvProgress = webProgressView;
    }

    @NonNull
    public static v bind(@NonNull View view) {
        int i10 = R$id.btn_back;
        ImageButton imageButton = (ImageButton) i6.b.findChildViewById(view, i10);
        if (imageButton != null) {
            i10 = R$id.btn_close;
            ImageButton imageButton2 = (ImageButton) i6.b.findChildViewById(view, i10);
            if (imageButton2 != null) {
                i10 = R$id.fl_container;
                FrameLayout frameLayout = (FrameLayout) i6.b.findChildViewById(view, i10);
                if (frameLayout != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = R$id.toobar;
                    RelativeLayout relativeLayout = (RelativeLayout) i6.b.findChildViewById(view, i10);
                    if (relativeLayout != null) {
                        i10 = R$id.tv_title;
                        TextView textView = (TextView) i6.b.findChildViewById(view, i10);
                        if (textView != null) {
                            i10 = R$id.wpv_progress;
                            WebProgressView webProgressView = (WebProgressView) i6.b.findChildViewById(view, i10);
                            if (webProgressView != null) {
                                return new v(constraintLayout, imageButton, imageButton2, frameLayout, constraintLayout, relativeLayout, textView, webProgressView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static v inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_webview, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.f16886a;
    }
}
