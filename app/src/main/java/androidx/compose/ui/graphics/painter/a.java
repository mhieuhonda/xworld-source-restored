package androidx.compose.ui.graphics.painter;

import a4.h;
import a4.i;
import androidx.compose.ui.graphics.c2;
import androidx.compose.ui.graphics.i4;
import androidx.compose.ui.graphics.p4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o4.q;
import o4.u;
import o4.v;
import org.jetbrains.annotations.NotNull;
import vb.d;
import z3.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Painter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p4 f8837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f8839i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8840j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f8841k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8842l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c2 f8843m;

    public /* synthetic */ a(p4 p4Var, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(p4Var, j10, j11);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public boolean applyAlpha(float f10) {
        this.f8842l = f10;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public boolean applyColorFilter(c2 c2Var) {
        this.f8843m = c2Var;
        return true;
    }

    public final long e(long j10, long j11) {
        if (q.m5720getXimpl(j10) < 0 || q.m5721getYimpl(j10) < 0 || u.m5762getWidthimpl(j11) < 0 || u.m5761getHeightimpl(j11) < 0 || u.m5762getWidthimpl(j11) > this.f8837g.getWidth() || u.m5761getHeightimpl(j11) > this.f8837g.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f8837g, aVar.f8837g) && q.m5719equalsimpl0(this.f8838h, aVar.f8838h) && u.m5760equalsimpl0(this.f8839i, aVar.f8839i) && i4.m2565equalsimpl0(this.f8840j, aVar.f8840j);
    }

    /* JADX INFO: renamed from: getFilterQuality-f-v9h1I$ui_graphics_release, reason: not valid java name */
    public final int m2668getFilterQualityfv9h1I$ui_graphics_release() {
        return this.f8840j;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo2667getIntrinsicSizeNHjbRc() {
        return v.m5772toSizeozmzZPI(this.f8841k);
    }

    public int hashCode() {
        return (((((this.f8837g.hashCode() * 31) + q.m5722hashCodeimpl(this.f8838h)) * 31) + u.m5763hashCodeimpl(this.f8839i)) * 31) + i4.m2566hashCodeimpl(this.f8840j);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public void onDraw(@NotNull i iVar) {
        h.M(iVar, this.f8837g, this.f8838h, this.f8839i, 0L, v.IntSize(d.roundToInt(l.m6916getWidthimpl(iVar.mo21getSizeNHjbRc())), d.roundToInt(l.m6913getHeightimpl(iVar.mo21getSizeNHjbRc()))), this.f8842l, null, this.f8843m, 0, this.f8840j, 328, null);
    }

    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo$ui_graphics_release, reason: not valid java name */
    public final void m2669setFilterQualityvDHp3xo$ui_graphics_release(int i10) {
        this.f8840j = i10;
    }

    @NotNull
    public String toString() {
        return "BitmapPainter(image=" + this.f8837g + ", srcOffset=" + ((Object) q.m5727toStringimpl(this.f8838h)) + ", srcSize=" + ((Object) u.m5765toStringimpl(this.f8839i)) + ", filterQuality=" + ((Object) i4.m2567toStringimpl(this.f8840j)) + ')';
    }

    public /* synthetic */ a(p4 p4Var, long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(p4Var, (i10 & 2) != 0 ? q.Companion.m5730getZeronOccac() : j10, (i10 & 4) != 0 ? v.IntSize(p4Var.getWidth(), p4Var.getHeight()) : j11, null);
    }

    public a(p4 p4Var, long j10, long j11) {
        this.f8837g = p4Var;
        this.f8838h = j10;
        this.f8839i = j11;
        this.f8840j = i4.Companion.m2570getLowfv9h1I();
        this.f8841k = e(j10, j11);
        this.f8842l = 1.0f;
    }
}
