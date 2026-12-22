package o4;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f34027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f34028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p4.a f34029c;

    public h(float f10, float f11, @NotNull p4.a aVar) {
        this.f34027a = f10;
        this.f34028b = f11;
        this.f34029c = aVar;
    }

    public static /* synthetic */ h copy$default(h hVar, float f10, float f11, p4.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = hVar.f34027a;
        }
        if ((i10 & 2) != 0) {
            f11 = hVar.f34028b;
        }
        if ((i10 & 4) != 0) {
            aVar = hVar.f34029c;
        }
        return hVar.copy(f10, f11, aVar);
    }

    public final float component1() {
        return this.f34027a;
    }

    public final float component2() {
        return this.f34028b;
    }

    @NotNull
    public final h copy(float f10, float f11, @NotNull p4.a aVar) {
        return new h(f10, f11, aVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f34027a, hVar.f34027a) == 0 && Float.compare(this.f34028b, hVar.f34028b) == 0 && Intrinsics.areEqual(this.f34029c, hVar.f34029c);
    }

    @Override // o4.e
    public float getDensity() {
        return this.f34027a;
    }

    @Override // o4.e, o4.o
    public float getFontScale() {
        return this.f34028b;
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.f34027a) * 31) + Float.floatToIntBits(this.f34028b)) * 31) + this.f34029c.hashCode();
    }

    @Override // o4.e
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public /* bridge */ /* synthetic */ int mo22roundToPxR2X_6o(long j10) {
        return d.a(this, j10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public /* bridge */ /* synthetic */ int mo23roundToPx0680j_4(float f10) {
        return d.b(this, f10);
    }

    @Override // o4.e, o4.o
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public float mo24toDpGaN1DYA(long j10) {
        if (z.m5811equalsimpl0(x.m5782getTypeUIouoOA(j10), z.Companion.m5816getSpUIouoOA())) {
            return i.m5602constructorimpl(this.f34029c.convertSpToDp(x.m5783getValueimpl(j10)));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ /* synthetic */ float mo25toDpu2uoSUM(float f10) {
        return d.d(this, f10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public /* bridge */ /* synthetic */ long mo27toDpSizekrfVVM(long j10) {
        return d.f(this, j10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public /* bridge */ /* synthetic */ float mo28toPxR2X_6o(long j10) {
        return d.g(this, j10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public /* bridge */ /* synthetic */ float mo29toPx0680j_4(float f10) {
        return d.h(this, f10);
    }

    @Override // o4.e
    @NotNull
    public /* bridge */ /* synthetic */ z3.h toRect(@NotNull l lVar) {
        return d.i(this, lVar);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public /* bridge */ /* synthetic */ long mo30toSizeXkaWNTQ(long j10) {
        return d.j(this, j10);
    }

    @Override // o4.e, o4.o
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public long mo31toSp0xMU5do(float f10) {
        return y.getSp(this.f34029c.convertDpToSp(f10));
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10) {
        return d.l(this, f10);
    }

    @NotNull
    public String toString() {
        return "DensityWithConverter(density=" + this.f34027a + ", fontScale=" + this.f34028b + ", converter=" + this.f34029c + ')';
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public /* bridge */ /* synthetic */ float mo26toDpu2uoSUM(int i10) {
        return d.e(this, i10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ /* synthetic */ long mo33toSpkPz2Gy4(int i10) {
        return d.m(this, i10);
    }
}
