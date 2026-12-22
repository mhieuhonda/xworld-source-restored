package androidx.compose.foundation.text;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.b0 f6411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.ui.layout.s f6412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.layout.s f6413c;

    public x(@NotNull androidx.compose.ui.text.b0 b0Var) {
        this.f6411a = b0Var;
    }

    public static /* synthetic */ int getLineEnd$default(x xVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return xVar.getLineEnd(i10, z10);
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k$default, reason: not valid java name */
    public static /* synthetic */ int m1012getOffsetForPosition3MmeM6k$default(x xVar, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return xVar.m1013getOffsetForPosition3MmeM6k(j10, z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(long r6) {
        /*
            r5 = this;
            androidx.compose.ui.layout.s r0 = r5.f6412b
            if (r0 == 0) goto L1e
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto L16
            androidx.compose.ui.layout.s r1 = r5.f6413c
            r2 = 0
            if (r1 == 0) goto L1c
            r3 = 0
            r4 = 2
            z3.h r2 = androidx.compose.ui.layout.r.c(r1, r0, r3, r4, r2)
            goto L1c
        L16:
            z3.h$a r0 = z3.h.Companion
            z3.h r2 = r0.getZero()
        L1c:
            if (r2 != 0) goto L24
        L1e:
            z3.h$a r0 = z3.h.Companion
            z3.h r2 = r0.getZero()
        L24:
            long r6 = androidx.compose.foundation.text.y.m1017access$coerceIn3MmeM6k(r6, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.x.a(long):long");
    }

    public final androidx.compose.ui.layout.s getDecorationBoxCoordinates() {
        return this.f6413c;
    }

    public final androidx.compose.ui.layout.s getInnerTextFieldCoordinates() {
        return this.f6412b;
    }

    public final int getLineEnd(int i10, boolean z10) {
        return this.f6411a.getLineEnd(i10, z10);
    }

    public final int getLineForVerticalPosition(float f10) {
        return this.f6411a.getLineForVerticalPosition(z3.f.m6848getYimpl(m1015translateDecorationToInnerCoordinatesMKHz9U$foundation_release(a(z3.g.Offset(0.0f, f10)))));
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    public final int m1013getOffsetForPosition3MmeM6k(long j10, boolean z10) {
        if (z10) {
            j10 = a(j10);
        }
        return this.f6411a.m3312getOffsetForPositionk4lQ0M(m1015translateDecorationToInnerCoordinatesMKHz9U$foundation_release(j10));
    }

    @NotNull
    public final androidx.compose.ui.text.b0 getValue() {
        return this.f6411a;
    }

    /* JADX INFO: renamed from: isPositionOnText-k-4lQ0M, reason: not valid java name */
    public final boolean m1014isPositionOnTextk4lQ0M(long j10) {
        long jM1015translateDecorationToInnerCoordinatesMKHz9U$foundation_release = m1015translateDecorationToInnerCoordinatesMKHz9U$foundation_release(a(j10));
        int lineForVerticalPosition = this.f6411a.getLineForVerticalPosition(z3.f.m6848getYimpl(jM1015translateDecorationToInnerCoordinatesMKHz9U$foundation_release));
        return z3.f.m6847getXimpl(jM1015translateDecorationToInnerCoordinatesMKHz9U$foundation_release) >= this.f6411a.getLineLeft(lineForVerticalPosition) && z3.f.m6847getXimpl(jM1015translateDecorationToInnerCoordinatesMKHz9U$foundation_release) <= this.f6411a.getLineRight(lineForVerticalPosition);
    }

    public final void setDecorationBoxCoordinates(androidx.compose.ui.layout.s sVar) {
        this.f6413c = sVar;
    }

    public final void setInnerTextFieldCoordinates(androidx.compose.ui.layout.s sVar) {
        this.f6412b = sVar;
    }

    /* JADX INFO: renamed from: translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release, reason: not valid java name */
    public final long m1015translateDecorationToInnerCoordinatesMKHz9U$foundation_release(long j10) {
        androidx.compose.ui.layout.s sVar;
        androidx.compose.ui.layout.s sVar2 = this.f6412b;
        if (sVar2 == null) {
            return j10;
        }
        if (!sVar2.isAttached()) {
            sVar2 = null;
        }
        if (sVar2 == null || (sVar = this.f6413c) == null) {
            return j10;
        }
        androidx.compose.ui.layout.s sVar3 = sVar.isAttached() ? sVar : null;
        return sVar3 == null ? j10 : sVar2.mo2998localPositionOfR5De75A(sVar3, j10);
    }

    /* JADX INFO: renamed from: translateInnerToDecorationCoordinates-MK-Hz9U$foundation_release, reason: not valid java name */
    public final long m1016translateInnerToDecorationCoordinatesMKHz9U$foundation_release(long j10) {
        androidx.compose.ui.layout.s sVar;
        androidx.compose.ui.layout.s sVar2 = this.f6412b;
        if (sVar2 == null) {
            return j10;
        }
        if (!sVar2.isAttached()) {
            sVar2 = null;
        }
        if (sVar2 == null || (sVar = this.f6413c) == null) {
            return j10;
        }
        androidx.compose.ui.layout.s sVar3 = sVar.isAttached() ? sVar : null;
        return sVar3 == null ? j10 : sVar3.mo2998localPositionOfR5De75A(sVar2, j10);
    }
}
