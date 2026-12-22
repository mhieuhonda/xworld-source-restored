package o4;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f34025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f34026b;

    public f(float f10, float f11) {
        this.f34025a = f10;
        this.f34026b = f11;
    }

    public static /* synthetic */ f copy$default(f fVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fVar.f34025a;
        }
        if ((i10 & 2) != 0) {
            f11 = fVar.f34026b;
        }
        return fVar.copy(f10, f11);
    }

    public final float component1() {
        return this.f34025a;
    }

    public final float component2() {
        return this.f34026b;
    }

    @NotNull
    public final f copy(float f10, float f11) {
        return new f(f10, f11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f34025a, fVar.f34025a) == 0 && Float.compare(this.f34026b, fVar.f34026b) == 0;
    }

    @Override // o4.e
    public float getDensity() {
        return this.f34025a;
    }

    @Override // o4.e, o4.o
    public float getFontScale() {
        return this.f34026b;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f34025a) * 31) + Float.floatToIntBits(this.f34026b);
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
    public /* bridge */ /* synthetic */ float mo24toDpGaN1DYA(long j10) {
        return n.a(this, j10);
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
    public /* bridge */ /* synthetic */ long mo31toSp0xMU5do(float f10) {
        return n.b(this, f10);
    }

    @Override // o4.e
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public /* bridge */ /* synthetic */ long mo32toSpkPz2Gy4(float f10) {
        return d.l(this, f10);
    }

    @NotNull
    public String toString() {
        return "DensityImpl(density=" + this.f34025a + ", fontScale=" + this.f34026b + ')';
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
