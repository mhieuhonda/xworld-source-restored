package cn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class o3 implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f16854a;

    @NonNull
    public final FrameLayout background;

    @NonNull
    public final ImageView icon;

    @NonNull
    public final View vRedCnt;

    public o3(FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, View view) {
        this.f16854a = frameLayout;
        this.background = frameLayout2;
        this.icon = imageView;
        this.vRedCnt = view;
    }

    @NonNull
    public static o3 bind(@NonNull View view) {
        View viewFindChildViewById;
        FrameLayout frameLayout = (FrameLayout) view;
        int i10 = R$id.icon;
        ImageView imageView = (ImageView) i6.b.findChildViewById(view, i10);
        if (imageView == null || (viewFindChildViewById = i6.b.findChildViewById(view, (i10 = R$id.v_red_cnt))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        return new o3(frameLayout, frameLayout, imageView, viewFindChildViewById);
    }

    @NonNull
    public static o3 inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static o3 inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_recently_app, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f16854a;
    }
}
