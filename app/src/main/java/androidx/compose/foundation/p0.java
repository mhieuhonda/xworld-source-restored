package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements o0 {
    public static final int $stable = 0;

    @NotNull
    public static final p0 INSTANCE = new p0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f5860a = false;

    public static class a implements n0 {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Magnifier f5861a;

        public a(@NotNull Magnifier magnifier) {
            this.f5861a = magnifier;
        }

        @Override // androidx.compose.foundation.n0
        public void dismiss() {
            this.f5861a.dismiss();
        }

        @NotNull
        public final Magnifier getMagnifier() {
            return this.f5861a;
        }

        @Override // androidx.compose.foundation.n0
        /* JADX INFO: renamed from: getSize-YbymL2g */
        public long mo781getSizeYbymL2g() {
            return o4.v.IntSize(this.f5861a.getWidth(), this.f5861a.getHeight());
        }

        @Override // androidx.compose.foundation.n0
        /* JADX INFO: renamed from: update-Wko1d7g */
        public void mo782updateWko1d7g(long j10, long j11, float f10) {
            this.f5861a.show(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10));
        }

        @Override // androidx.compose.foundation.n0
        public void updateContent() {
            this.f5861a.update();
        }
    }

    @Override // androidx.compose.foundation.o0
    public boolean getCanUpdateZoom() {
        return f5860a;
    }

    @Override // androidx.compose.foundation.o0
    @NotNull
    /* JADX INFO: renamed from: create-nHHXs2Y */
    public a mo784createnHHXs2Y(@NotNull View view, boolean z10, long j10, float f10, float f11, boolean z11, @NotNull o4.e eVar, float f12) {
        return new a(new Magnifier(view));
    }
}
