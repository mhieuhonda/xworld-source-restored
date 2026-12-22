package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16781a;

    @NonNull
    public final AppCompatButton btnPlaying;

    @NonNull
    public final AppCompatButton btnUpload;

    @NonNull
    public final FrameLayout content;

    @NonNull
    public final ImageView image;

    @NonNull
    public final ImageView imagePreview;

    @NonNull
    public final LinearLayout inputs;

    @NonNull
    public final FrameLayout preview;

    @NonNull
    public final ImageView zoomOut;

    public b(FrameLayout frameLayout, AppCompatButton appCompatButton, AppCompatButton appCompatButton2, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, FrameLayout frameLayout3, ImageView imageView3) {
        this.f16781a = frameLayout;
        this.btnPlaying = appCompatButton;
        this.btnUpload = appCompatButton2;
        this.content = frameLayout2;
        this.image = imageView;
        this.imagePreview = imageView2;
        this.inputs = linearLayout;
        this.preview = frameLayout3;
        this.zoomOut = imageView3;
    }

    @NonNull
    public static b bind(@NonNull View view) {
        int i10 = R$id.btn_playing;
        AppCompatButton appCompatButton = (AppCompatButton) i6.b.findChildViewById(view, i10);
        if (appCompatButton != null) {
            i10 = R$id.btn_upload;
            AppCompatButton appCompatButton2 = (AppCompatButton) i6.b.findChildViewById(view, i10);
            if (appCompatButton2 != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i10 = R$id.image;
                ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
                if (imageView != null) {
                    i10 = R$id.image_preview;
                    ImageView imageView2 = (ImageView) i6.b.findChildViewById(view, i10);
                    if (imageView2 != null) {
                        i10 = R$id.inputs;
                        LinearLayout linearLayout = (LinearLayout) i6.b.findChildViewById(view, i10);
                        if (linearLayout != null) {
                            i10 = R$id.preview;
                            FrameLayout frameLayout2 = (FrameLayout) i6.b.findChildViewById(view, i10);
                            if (frameLayout2 != null) {
                                i10 = R$id.zoom_out;
                                ImageView imageView3 = (ImageView) i6.b.findChildViewById(view, i10);
                                if (imageView3 != null) {
                                    return new b(frameLayout, appCompatButton, appCompatButton2, frameLayout, imageView, imageView2, linearLayout, frameLayout2, imageView3);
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
    public static b inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static b inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_capture_report, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16781a;
    }
}
