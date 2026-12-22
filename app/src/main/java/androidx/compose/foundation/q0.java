package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import androidx.compose.foundation.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements o0 {
    public static final int $stable = 0;

    @NotNull
    public static final q0 INSTANCE = new q0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f5969a = true;

    public static final class a extends p0.a {
        public static final int $stable = 0;

        public a(@NotNull Magnifier magnifier) {
            super(magnifier);
        }

        @Override // androidx.compose.foundation.p0.a, androidx.compose.foundation.n0
        /* JADX INFO: renamed from: update-Wko1d7g */
        public void mo782updateWko1d7g(long j10, long j11, float f10) {
            if (!Float.isNaN(f10)) {
                getMagnifier().setZoom(f10);
            }
            if (z3.g.m6866isSpecifiedk4lQ0M(j11)) {
                getMagnifier().show(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), z3.f.m6847getXimpl(j11), z3.f.m6848getYimpl(j11));
            } else {
                getMagnifier().show(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10));
            }
        }
    }

    @Override // androidx.compose.foundation.o0
    public boolean getCanUpdateZoom() {
        return f5969a;
    }

    @Override // androidx.compose.foundation.o0
    @NotNull
    /* JADX INFO: renamed from: create-nHHXs2Y */
    public a mo784createnHHXs2Y(@NotNull View view, boolean z10, long j10, float f10, float f11, boolean z11, @NotNull o4.e eVar, float f12) {
        if (z10) {
            return new a(new Magnifier(view));
        }
        long jMo30toSizeXkaWNTQ = eVar.mo30toSizeXkaWNTQ(j10);
        float fMo29toPx0680j_4 = eVar.mo29toPx0680j_4(f10);
        float fMo29toPx0680j_42 = eVar.mo29toPx0680j_4(f11);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jMo30toSizeXkaWNTQ != z3.l.Companion.m6924getUnspecifiedNHjbRc()) {
            builder.setSize(vb.d.roundToInt(z3.l.m6916getWidthimpl(jMo30toSizeXkaWNTQ)), vb.d.roundToInt(z3.l.m6913getHeightimpl(jMo30toSizeXkaWNTQ)));
        }
        if (!Float.isNaN(fMo29toPx0680j_4)) {
            builder.setCornerRadius(fMo29toPx0680j_4);
        }
        if (!Float.isNaN(fMo29toPx0680j_42)) {
            builder.setElevation(fMo29toPx0680j_42);
        }
        if (!Float.isNaN(f12)) {
            builder.setInitialZoom(f12);
        }
        builder.setClippingEnabled(z11);
        return new a(builder.build());
    }
}
