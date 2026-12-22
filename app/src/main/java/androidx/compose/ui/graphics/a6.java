package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a6 extends q1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8589b;

    public /* synthetic */ a6(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    @Override // androidx.compose.ui.graphics.q1
    /* JADX INFO: renamed from: applyTo-Pq9zytI, reason: not valid java name */
    public void mo2297applyToPq9zytI(long j10, @NotNull z4 z4Var, float f10) {
        long jM2312copywmQWz5c$default;
        z4Var.setAlpha(1.0f);
        if (f10 == 1.0f) {
            jM2312copywmQWz5c$default = this.f8589b;
        } else {
            long j11 = this.f8589b;
            jM2312copywmQWz5c$default = b2.m2312copywmQWz5c$default(j11, b2.m2315getAlphaimpl(j11) * f10, 0.0f, 0.0f, 0.0f, 14, null);
        }
        z4Var.mo2719setColor8_81llA(jM2312copywmQWz5c$default);
        if (z4Var.getShader() != null) {
            z4Var.setShader(null);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a6) && b2.m2314equalsimpl0(this.f8589b, ((a6) obj).f8589b);
    }

    /* JADX INFO: renamed from: getValue-0d7_KjU, reason: not valid java name */
    public final long m2298getValue0d7_KjU() {
        return this.f8589b;
    }

    public int hashCode() {
        return b2.m2320hashCodeimpl(this.f8589b);
    }

    @NotNull
    public String toString() {
        return "SolidColor(value=" + ((Object) b2.m2321toStringimpl(this.f8589b)) + ')';
    }

    public a6(long j10) {
        super(null);
        this.f8589b = j10;
    }
}
