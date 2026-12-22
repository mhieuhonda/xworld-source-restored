package hd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.R$id;
import net.mikaelzero.mojito.R$layout;
import net.mikaelzero.mojito.tools.NoScrollViewPager;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements i6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f25472a;

    @NonNull
    public final FrameLayout indicatorLayout;

    @NonNull
    public final FrameLayout userCustomLayout;

    @NonNull
    public final NoScrollViewPager viewPager;

    public a(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, NoScrollViewPager noScrollViewPager) {
        this.f25472a = frameLayout;
        this.indicatorLayout = frameLayout2;
        this.userCustomLayout = frameLayout3;
        this.viewPager = noScrollViewPager;
    }

    @NonNull
    public static a bind(@NonNull View view) {
        int i10 = R$id.indicatorLayout;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(i10);
        if (frameLayout != null) {
            i10 = R$id.userCustomLayout;
            FrameLayout frameLayout2 = (FrameLayout) view.findViewById(i10);
            if (frameLayout2 != null) {
                i10 = R$id.viewPager;
                NoScrollViewPager noScrollViewPager = (NoScrollViewPager) view.findViewById(i10);
                if (noScrollViewPager != null) {
                    return new a((FrameLayout) view, frameLayout, frameLayout2, noScrollViewPager);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static a inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_image, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // i6.a
    @NonNull
    public FrameLayout getRoot() {
        return this.f25472a;
    }
}
