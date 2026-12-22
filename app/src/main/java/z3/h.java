package z3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f48086e = new h(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f48087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f48088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f48089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f48090d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h getZero() {
            return h.f48086e;
        }

        public a() {
        }

        public static /* synthetic */ void getZero$annotations() {
        }
    }

    public h(float f10, float f11, float f12, float f13) {
        this.f48087a = f10;
        this.f48088b = f11;
        this.f48089c = f12;
        this.f48090d = f13;
    }

    public static /* synthetic */ h copy$default(h hVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = hVar.f48087a;
        }
        if ((i10 & 2) != 0) {
            f11 = hVar.f48088b;
        }
        if ((i10 & 4) != 0) {
            f12 = hVar.f48089c;
        }
        if ((i10 & 8) != 0) {
            f13 = hVar.f48090d;
        }
        return hVar.copy(f10, f11, f12, f13);
    }

    public final float component1() {
        return this.f48087a;
    }

    public final float component2() {
        return this.f48088b;
    }

    public final float component3() {
        return this.f48089c;
    }

    public final float component4() {
        return this.f48090d;
    }

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m6873containsk4lQ0M(long j10) {
        return f.m6847getXimpl(j10) >= this.f48087a && f.m6847getXimpl(j10) < this.f48089c && f.m6848getYimpl(j10) >= this.f48088b && f.m6848getYimpl(j10) < this.f48090d;
    }

    @NotNull
    public final h copy(float f10, float f11, float f12, float f13) {
        return new h(f10, f11, f12, f13);
    }

    @NotNull
    public final h deflate(float f10) {
        return inflate(-f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f48087a, hVar.f48087a) == 0 && Float.compare(this.f48088b, hVar.f48088b) == 0 && Float.compare(this.f48089c, hVar.f48089c) == 0 && Float.compare(this.f48090d, hVar.f48090d) == 0;
    }

    public final float getBottom() {
        return this.f48090d;
    }

    /* JADX INFO: renamed from: getBottomCenter-F1C5BW0, reason: not valid java name */
    public final long m6874getBottomCenterF1C5BW0() {
        return g.Offset(this.f48087a + (getWidth() / 2.0f), this.f48090d);
    }

    /* JADX INFO: renamed from: getBottomLeft-F1C5BW0, reason: not valid java name */
    public final long m6875getBottomLeftF1C5BW0() {
        return g.Offset(this.f48087a, this.f48090d);
    }

    /* JADX INFO: renamed from: getBottomRight-F1C5BW0, reason: not valid java name */
    public final long m6876getBottomRightF1C5BW0() {
        return g.Offset(this.f48089c, this.f48090d);
    }

    /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
    public final long m6877getCenterF1C5BW0() {
        return g.Offset(this.f48087a + (getWidth() / 2.0f), this.f48088b + (getHeight() / 2.0f));
    }

    /* JADX INFO: renamed from: getCenterLeft-F1C5BW0, reason: not valid java name */
    public final long m6878getCenterLeftF1C5BW0() {
        return g.Offset(this.f48087a, this.f48088b + (getHeight() / 2.0f));
    }

    /* JADX INFO: renamed from: getCenterRight-F1C5BW0, reason: not valid java name */
    public final long m6879getCenterRightF1C5BW0() {
        return g.Offset(this.f48089c, this.f48088b + (getHeight() / 2.0f));
    }

    public final float getHeight() {
        return this.f48090d - this.f48088b;
    }

    public final float getLeft() {
        return this.f48087a;
    }

    public final float getMaxDimension() {
        return Math.max(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final float getMinDimension() {
        return Math.min(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final float getRight() {
        return this.f48089c;
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m6880getSizeNHjbRc() {
        return m.Size(getWidth(), getHeight());
    }

    public final float getTop() {
        return this.f48088b;
    }

    /* JADX INFO: renamed from: getTopCenter-F1C5BW0, reason: not valid java name */
    public final long m6881getTopCenterF1C5BW0() {
        return g.Offset(this.f48087a + (getWidth() / 2.0f), this.f48088b);
    }

    /* JADX INFO: renamed from: getTopLeft-F1C5BW0, reason: not valid java name */
    public final long m6882getTopLeftF1C5BW0() {
        return g.Offset(this.f48087a, this.f48088b);
    }

    /* JADX INFO: renamed from: getTopRight-F1C5BW0, reason: not valid java name */
    public final long m6883getTopRightF1C5BW0() {
        return g.Offset(this.f48089c, this.f48088b);
    }

    public final float getWidth() {
        return this.f48089c - this.f48087a;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f48087a) * 31) + Float.floatToIntBits(this.f48088b)) * 31) + Float.floatToIntBits(this.f48089c)) * 31) + Float.floatToIntBits(this.f48090d);
    }

    @NotNull
    public final h inflate(float f10) {
        return new h(this.f48087a - f10, this.f48088b - f10, this.f48089c + f10, this.f48090d + f10);
    }

    @NotNull
    public final h intersect(@NotNull h hVar) {
        return new h(Math.max(this.f48087a, hVar.f48087a), Math.max(this.f48088b, hVar.f48088b), Math.min(this.f48089c, hVar.f48089c), Math.min(this.f48090d, hVar.f48090d));
    }

    public final boolean isEmpty() {
        return this.f48087a >= this.f48089c || this.f48088b >= this.f48090d;
    }

    public final boolean isFinite() {
        float f10 = this.f48087a;
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            return false;
        }
        float f11 = this.f48088b;
        if (Float.isInfinite(f11) || Float.isNaN(f11)) {
            return false;
        }
        float f12 = this.f48089c;
        if (Float.isInfinite(f12) || Float.isNaN(f12)) {
            return false;
        }
        float f13 = this.f48090d;
        return (Float.isInfinite(f13) || Float.isNaN(f13)) ? false : true;
    }

    public final boolean isInfinite() {
        return this.f48087a >= Float.POSITIVE_INFINITY || this.f48088b >= Float.POSITIVE_INFINITY || this.f48089c >= Float.POSITIVE_INFINITY || this.f48090d >= Float.POSITIVE_INFINITY;
    }

    public final boolean overlaps(@NotNull h hVar) {
        return this.f48089c > hVar.f48087a && hVar.f48089c > this.f48087a && this.f48090d > hVar.f48088b && hVar.f48090d > this.f48088b;
    }

    @NotNull
    public String toString() {
        return "Rect.fromLTRB(" + c.toStringAsFixed(this.f48087a, 1) + ", " + c.toStringAsFixed(this.f48088b, 1) + ", " + c.toStringAsFixed(this.f48089c, 1) + ", " + c.toStringAsFixed(this.f48090d, 1) + ')';
    }

    @NotNull
    public final h translate(float f10, float f11) {
        return new h(this.f48087a + f10, this.f48088b + f11, this.f48089c + f10, this.f48090d + f11);
    }

    @NotNull
    /* JADX INFO: renamed from: translate-k-4lQ0M, reason: not valid java name */
    public final h m6884translatek4lQ0M(long j10) {
        return new h(this.f48087a + f.m6847getXimpl(j10), this.f48088b + f.m6848getYimpl(j10), this.f48089c + f.m6847getXimpl(j10), this.f48090d + f.m6848getYimpl(j10));
    }

    @NotNull
    public final h intersect(float f10, float f11, float f12, float f13) {
        return new h(Math.max(this.f48087a, f10), Math.max(this.f48088b, f11), Math.min(this.f48089c, f12), Math.min(this.f48090d, f13));
    }

    public static /* synthetic */ void getBottom$annotations() {
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static /* synthetic */ void getLeft$annotations() {
    }

    public static /* synthetic */ void getRight$annotations() {
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc$annotations, reason: not valid java name */
    public static /* synthetic */ void m6872getSizeNHjbRc$annotations() {
    }

    public static /* synthetic */ void getTop$annotations() {
    }

    public static /* synthetic */ void getWidth$annotations() {
    }

    public static /* synthetic */ void isEmpty$annotations() {
    }

    public static /* synthetic */ void isFinite$annotations() {
    }

    public static /* synthetic */ void isInfinite$annotations() {
    }
}
