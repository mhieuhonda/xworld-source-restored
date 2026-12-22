package z3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final j f48091j = k.m6901RoundRectgG7oq9Y(0.0f, 0.0f, 0.0f, 0.0f, z3.a.Companion.m6832getZerokKHJgLs());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f48092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f48093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f48094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f48095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f48096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f48097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f48098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f48099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j f48100i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final j getZero() {
            return j.f48091j;
        }

        public a() {
        }

        public static /* synthetic */ void getZero$annotations() {
        }
    }

    public /* synthetic */ j(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: copy-MDFrsts$default, reason: not valid java name */
    public static /* synthetic */ j m6888copyMDFrsts$default(j jVar, float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = jVar.f48092a;
        }
        if ((i10 & 2) != 0) {
            f11 = jVar.f48093b;
        }
        if ((i10 & 4) != 0) {
            f12 = jVar.f48094c;
        }
        if ((i10 & 8) != 0) {
            f13 = jVar.f48095d;
        }
        if ((i10 & 16) != 0) {
            j10 = jVar.f48096e;
        }
        if ((i10 & 32) != 0) {
            j11 = jVar.f48097f;
        }
        if ((i10 & 64) != 0) {
            j12 = jVar.f48098g;
        }
        if ((i10 & 128) != 0) {
            j13 = jVar.f48099h;
        }
        long j14 = j13;
        long j15 = j12;
        long j16 = j11;
        long j17 = j10;
        return jVar.m6894copyMDFrsts(f10, f11, f12, f13, j17, j16, j15, j14);
    }

    @NotNull
    public static final j getZero() {
        return Companion.getZero();
    }

    public final float a(float f10, float f11, float f12, float f13) {
        float f14 = f11 + f12;
        return (f14 <= f13 || f14 == 0.0f) ? f10 : Math.min(f10, f13 / f14);
    }

    public final j b() {
        j jVar = this.f48100i;
        if (jVar != null) {
            return jVar;
        }
        float fA = a(a(a(a(1.0f, z3.a.m6823getYimpl(this.f48099h), z3.a.m6823getYimpl(this.f48096e), getHeight()), z3.a.m6822getXimpl(this.f48096e), z3.a.m6822getXimpl(this.f48097f), getWidth()), z3.a.m6823getYimpl(this.f48097f), z3.a.m6823getYimpl(this.f48098g), getHeight()), z3.a.m6822getXimpl(this.f48098g), z3.a.m6822getXimpl(this.f48099h), getWidth());
        j jVar2 = new j(this.f48092a * fA, this.f48093b * fA, this.f48094c * fA, this.f48095d * fA, b.CornerRadius(z3.a.m6822getXimpl(this.f48096e) * fA, z3.a.m6823getYimpl(this.f48096e) * fA), b.CornerRadius(z3.a.m6822getXimpl(this.f48097f) * fA, z3.a.m6823getYimpl(this.f48097f) * fA), b.CornerRadius(z3.a.m6822getXimpl(this.f48098g) * fA, z3.a.m6823getYimpl(this.f48098g) * fA), b.CornerRadius(z3.a.m6822getXimpl(this.f48099h) * fA, z3.a.m6823getYimpl(this.f48099h) * fA), null);
        this.f48100i = jVar2;
        return jVar2;
    }

    public final float component1() {
        return this.f48092a;
    }

    public final float component2() {
        return this.f48093b;
    }

    public final float component3() {
        return this.f48094c;
    }

    public final float component4() {
        return this.f48095d;
    }

    /* JADX INFO: renamed from: component5-kKHJgLs, reason: not valid java name */
    public final long m6889component5kKHJgLs() {
        return this.f48096e;
    }

    /* JADX INFO: renamed from: component6-kKHJgLs, reason: not valid java name */
    public final long m6890component6kKHJgLs() {
        return this.f48097f;
    }

    /* JADX INFO: renamed from: component7-kKHJgLs, reason: not valid java name */
    public final long m6891component7kKHJgLs() {
        return this.f48098g;
    }

    /* JADX INFO: renamed from: component8-kKHJgLs, reason: not valid java name */
    public final long m6892component8kKHJgLs() {
        return this.f48099h;
    }

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m6893containsk4lQ0M(long j10) {
        float fM6847getXimpl;
        float fM6848getYimpl;
        float fM6822getXimpl;
        float fM6823getYimpl;
        if (f.m6847getXimpl(j10) < this.f48092a || f.m6847getXimpl(j10) >= this.f48094c || f.m6848getYimpl(j10) < this.f48093b || f.m6848getYimpl(j10) >= this.f48095d) {
            return false;
        }
        j jVarB = b();
        if (f.m6847getXimpl(j10) < this.f48092a + z3.a.m6822getXimpl(jVarB.f48096e) && f.m6848getYimpl(j10) < this.f48093b + z3.a.m6823getYimpl(jVarB.f48096e)) {
            fM6847getXimpl = (f.m6847getXimpl(j10) - this.f48092a) - z3.a.m6822getXimpl(jVarB.f48096e);
            fM6848getYimpl = (f.m6848getYimpl(j10) - this.f48093b) - z3.a.m6823getYimpl(jVarB.f48096e);
            fM6822getXimpl = z3.a.m6822getXimpl(jVarB.f48096e);
            fM6823getYimpl = z3.a.m6823getYimpl(jVarB.f48096e);
        } else if (f.m6847getXimpl(j10) > this.f48094c - z3.a.m6822getXimpl(jVarB.f48097f) && f.m6848getYimpl(j10) < this.f48093b + z3.a.m6823getYimpl(jVarB.f48097f)) {
            fM6847getXimpl = (f.m6847getXimpl(j10) - this.f48094c) + z3.a.m6822getXimpl(jVarB.f48097f);
            fM6848getYimpl = (f.m6848getYimpl(j10) - this.f48093b) - z3.a.m6823getYimpl(jVarB.f48097f);
            fM6822getXimpl = z3.a.m6822getXimpl(jVarB.f48097f);
            fM6823getYimpl = z3.a.m6823getYimpl(jVarB.f48097f);
        } else if (f.m6847getXimpl(j10) > this.f48094c - z3.a.m6822getXimpl(jVarB.f48098g) && f.m6848getYimpl(j10) > this.f48095d - z3.a.m6823getYimpl(jVarB.f48098g)) {
            fM6847getXimpl = (f.m6847getXimpl(j10) - this.f48094c) + z3.a.m6822getXimpl(jVarB.f48098g);
            fM6848getYimpl = (f.m6848getYimpl(j10) - this.f48095d) + z3.a.m6823getYimpl(jVarB.f48098g);
            fM6822getXimpl = z3.a.m6822getXimpl(jVarB.f48098g);
            fM6823getYimpl = z3.a.m6823getYimpl(jVarB.f48098g);
        } else {
            if (f.m6847getXimpl(j10) >= this.f48092a + z3.a.m6822getXimpl(jVarB.f48099h) || f.m6848getYimpl(j10) <= this.f48095d - z3.a.m6823getYimpl(jVarB.f48099h)) {
                return true;
            }
            fM6847getXimpl = (f.m6847getXimpl(j10) - this.f48092a) - z3.a.m6822getXimpl(jVarB.f48099h);
            fM6848getYimpl = (f.m6848getYimpl(j10) - this.f48095d) + z3.a.m6823getYimpl(jVarB.f48099h);
            fM6822getXimpl = z3.a.m6822getXimpl(jVarB.f48099h);
            fM6823getYimpl = z3.a.m6823getYimpl(jVarB.f48099h);
        }
        float f10 = fM6847getXimpl / fM6822getXimpl;
        float f11 = fM6848getYimpl / fM6823getYimpl;
        return (f10 * f10) + (f11 * f11) <= 1.0f;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-MDFrsts, reason: not valid java name */
    public final j m6894copyMDFrsts(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        return new j(f10, f11, f12, f13, j10, j11, j12, j13, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f48092a, jVar.f48092a) == 0 && Float.compare(this.f48093b, jVar.f48093b) == 0 && Float.compare(this.f48094c, jVar.f48094c) == 0 && Float.compare(this.f48095d, jVar.f48095d) == 0 && z3.a.m6821equalsimpl0(this.f48096e, jVar.f48096e) && z3.a.m6821equalsimpl0(this.f48097f, jVar.f48097f) && z3.a.m6821equalsimpl0(this.f48098g, jVar.f48098g) && z3.a.m6821equalsimpl0(this.f48099h, jVar.f48099h);
    }

    public final float getBottom() {
        return this.f48095d;
    }

    /* JADX INFO: renamed from: getBottomLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m6895getBottomLeftCornerRadiuskKHJgLs() {
        return this.f48099h;
    }

    /* JADX INFO: renamed from: getBottomRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m6896getBottomRightCornerRadiuskKHJgLs() {
        return this.f48098g;
    }

    public final float getHeight() {
        return this.f48095d - this.f48093b;
    }

    public final float getLeft() {
        return this.f48092a;
    }

    public final float getRight() {
        return this.f48094c;
    }

    public final float getTop() {
        return this.f48093b;
    }

    /* JADX INFO: renamed from: getTopLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m6897getTopLeftCornerRadiuskKHJgLs() {
        return this.f48096e;
    }

    /* JADX INFO: renamed from: getTopRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m6898getTopRightCornerRadiuskKHJgLs() {
        return this.f48097f;
    }

    public final float getWidth() {
        return this.f48094c - this.f48092a;
    }

    public int hashCode() {
        return (((((((((((((Float.floatToIntBits(this.f48092a) * 31) + Float.floatToIntBits(this.f48093b)) * 31) + Float.floatToIntBits(this.f48094c)) * 31) + Float.floatToIntBits(this.f48095d)) * 31) + z3.a.m6824hashCodeimpl(this.f48096e)) * 31) + z3.a.m6824hashCodeimpl(this.f48097f)) * 31) + z3.a.m6824hashCodeimpl(this.f48098g)) * 31) + z3.a.m6824hashCodeimpl(this.f48099h);
    }

    @NotNull
    public String toString() {
        long j10 = this.f48096e;
        long j11 = this.f48097f;
        long j12 = this.f48098g;
        long j13 = this.f48099h;
        String str = c.toStringAsFixed(this.f48092a, 1) + ", " + c.toStringAsFixed(this.f48093b, 1) + ", " + c.toStringAsFixed(this.f48094c, 1) + ", " + c.toStringAsFixed(this.f48095d, 1);
        if (!z3.a.m6821equalsimpl0(j10, j11) || !z3.a.m6821equalsimpl0(j11, j12) || !z3.a.m6821equalsimpl0(j12, j13)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) z3.a.m6828toStringimpl(j10)) + ", topRight=" + ((Object) z3.a.m6828toStringimpl(j11)) + ", bottomRight=" + ((Object) z3.a.m6828toStringimpl(j12)) + ", bottomLeft=" + ((Object) z3.a.m6828toStringimpl(j13)) + ')';
        }
        if (z3.a.m6822getXimpl(j10) == z3.a.m6823getYimpl(j10)) {
            return "RoundRect(rect=" + str + ", radius=" + c.toStringAsFixed(z3.a.m6822getXimpl(j10), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + c.toStringAsFixed(z3.a.m6822getXimpl(j10), 1) + ", y=" + c.toStringAsFixed(z3.a.m6823getYimpl(j10), 1) + ')';
    }

    public j(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        this.f48092a = f10;
        this.f48093b = f11;
        this.f48094c = f12;
        this.f48095d = f13;
        this.f48096e = j10;
        this.f48097f = j11;
        this.f48098g = j12;
        this.f48099h = j13;
    }

    public /* synthetic */ j(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, (i10 & 16) != 0 ? z3.a.Companion.m6832getZerokKHJgLs() : j10, (i10 & 32) != 0 ? z3.a.Companion.m6832getZerokKHJgLs() : j11, (i10 & 64) != 0 ? z3.a.Companion.m6832getZerokKHJgLs() : j12, (i10 & 128) != 0 ? z3.a.Companion.m6832getZerokKHJgLs() : j13, null);
    }
}
