package hd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.MojitoView;
import net.mikaelzero.mojito.R$id;
import net.mikaelzero.mojito.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f25473a;

    @NonNull
    public final FrameLayout imageCoverLayout;

    @NonNull
    public final FrameLayout loadingLayout;

    @NonNull
    public final MojitoView mojitoView;

    public b(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, MojitoView mojitoView) {
        this.f25473a = frameLayout;
        this.imageCoverLayout = frameLayout2;
        this.loadingLayout = frameLayout3;
        this.mojitoView = mojitoView;
    }

    @NonNull
    public static b bind(@NonNull View view) {
        int i10 = R$id.imageCoverLayout;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(i10);
        if (frameLayout != null) {
            i10 = R$id.loadingLayout;
            FrameLayout frameLayout2 = (FrameLayout) view.findViewById(i10);
            if (frameLayout2 != null) {
                i10 = R$id.mojitoView;
                MojitoView mojitoView = (MojitoView) view.findViewById(i10);
                if (mojitoView != null) {
                    return new b((FrameLayout) view, frameLayout, frameLayout2, mojitoView);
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
        View viewInflate = layoutInflater.inflate(R$layout.fragment_image, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f25473a;
    }
}
