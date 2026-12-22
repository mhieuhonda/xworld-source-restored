package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f4480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f4481b;

    public r(double d10, double d11) {
        this.f4480a = d10;
        this.f4481b = d11;
    }

    public static /* synthetic */ r copy$default(r rVar, double d10, double d11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = rVar.f4480a;
        }
        if ((i10 & 2) != 0) {
            d11 = rVar.f4481b;
        }
        return rVar.copy(d10, d11);
    }

    @NotNull
    public final r copy(double d10, double d11) {
        return new r(d10, d11);
    }

    @NotNull
    public final r div(double d10) {
        this.f4480a /= d10;
        this.f4481b /= d10;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Double.compare(this.f4480a, rVar.f4480a) == 0 && Double.compare(this.f4481b, rVar.f4481b) == 0;
    }

    public final double getImaginary() {
        return this.f4481b;
    }

    public final double getReal() {
        return this.f4480a;
    }

    public int hashCode() {
        return (q.a(this.f4480a) * 31) + q.a(this.f4481b);
    }

    @NotNull
    public final r minus(double d10) {
        this.f4480a += -d10;
        return this;
    }

    @NotNull
    public final r plus(double d10) {
        this.f4480a += d10;
        return this;
    }

    @NotNull
    public final r times(double d10) {
        this.f4480a *= d10;
        this.f4481b *= d10;
        return this;
    }

    @NotNull
    public String toString() {
        return "ComplexDouble(_real=" + this.f4480a + ", _imaginary=" + this.f4481b + ')';
    }

    @NotNull
    public final r unaryMinus() {
        double d10 = -1;
        this.f4480a *= d10;
        this.f4481b *= d10;
        return this;
    }

    @NotNull
    public final r minus(@NotNull r rVar) {
        double d10 = -1;
        rVar.f4480a *= d10;
        rVar.f4481b *= d10;
        this.f4480a += rVar.getReal();
        this.f4481b += rVar.getImaginary();
        return this;
    }

    @NotNull
    public final r plus(@NotNull r rVar) {
        this.f4480a += rVar.getReal();
        this.f4481b += rVar.getImaginary();
        return this;
    }

    @NotNull
    public final r times(@NotNull r rVar) {
        this.f4480a = (getReal() * rVar.getReal()) - (getImaginary() * rVar.getImaginary());
        this.f4481b = (getReal() * rVar.getImaginary()) + (rVar.getReal() * getImaginary());
        return this;
    }
}
