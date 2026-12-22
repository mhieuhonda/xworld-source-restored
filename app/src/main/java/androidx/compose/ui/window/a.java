package androidx.compose.ui.window;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.q;
import o4.r;
import o4.s;
import o4.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements i {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.c f10849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10850b;

    public /* synthetic */ a(androidx.compose.ui.c cVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, j10);
    }

    @Override // androidx.compose.ui.window.i
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo995calculatePositionllwVHH4(@NotNull s sVar, long j10, @NotNull LayoutDirection layoutDirection, long j11) {
        androidx.compose.ui.c cVar = this.f10849a;
        u.a aVar = u.Companion;
        long jMo2212alignKFBX0sM = cVar.mo2212alignKFBX0sM(aVar.m5767getZeroYbymL2g(), sVar.m5746getSizeYbymL2g(), layoutDirection);
        long jMo2212alignKFBX0sM2 = this.f10849a.mo2212alignKFBX0sM(aVar.m5767getZeroYbymL2g(), j11, layoutDirection);
        long jIntOffset = r.IntOffset(-q.m5720getXimpl(jMo2212alignKFBX0sM2), -q.m5721getYimpl(jMo2212alignKFBX0sM2));
        long jIntOffset2 = r.IntOffset(q.m5720getXimpl(this.f10850b) * (layoutDirection == LayoutDirection.Ltr ? 1 : -1), q.m5721getYimpl(this.f10850b));
        long jM5748getTopLeftnOccac = sVar.m5748getTopLeftnOccac();
        long jIntOffset3 = r.IntOffset(q.m5720getXimpl(jM5748getTopLeftnOccac) + q.m5720getXimpl(jMo2212alignKFBX0sM), q.m5721getYimpl(jM5748getTopLeftnOccac) + q.m5721getYimpl(jMo2212alignKFBX0sM));
        long jIntOffset4 = r.IntOffset(q.m5720getXimpl(jIntOffset3) + q.m5720getXimpl(jIntOffset), q.m5721getYimpl(jIntOffset3) + q.m5721getYimpl(jIntOffset));
        return r.IntOffset(q.m5720getXimpl(jIntOffset4) + q.m5720getXimpl(jIntOffset2), q.m5721getYimpl(jIntOffset4) + q.m5721getYimpl(jIntOffset2));
    }

    @NotNull
    public final androidx.compose.ui.c getAlignment() {
        return this.f10849a;
    }

    /* JADX INFO: renamed from: getOffset-nOcc-ac, reason: not valid java name */
    public final long m3800getOffsetnOccac() {
        return this.f10850b;
    }

    public a(androidx.compose.ui.c cVar, long j10) {
        this.f10849a = cVar;
        this.f10850b = j10;
    }
}
