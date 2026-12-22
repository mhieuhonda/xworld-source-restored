package j$.util;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class OptionalDouble {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final OptionalDouble f29007c = new OptionalDouble();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f29009b;

    public OptionalDouble() {
        this.f29008a = false;
        this.f29009b = Double.NaN;
    }

    public static OptionalDouble empty() {
        return f29007c;
    }

    public OptionalDouble(double d10) {
        this.f29008a = true;
        this.f29009b = d10;
    }

    public static OptionalDouble of(double d10) {
        return new OptionalDouble(d10);
    }

    public double getAsDouble() {
        if (!this.f29008a) {
            throw new NoSuchElementException("No value present");
        }
        return this.f29009b;
    }

    public boolean isPresent() {
        return this.f29008a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OptionalDouble)) {
            return false;
        }
        OptionalDouble optionalDouble = (OptionalDouble) obj;
        boolean z10 = this.f29008a;
        return (z10 && optionalDouble.f29008a) ? Double.compare(this.f29009b, optionalDouble.f29009b) == 0 : z10 == optionalDouble.f29008a;
    }

    public final int hashCode() {
        if (!this.f29008a) {
            return 0;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(this.f29009b);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final String toString() {
        if (this.f29008a) {
            return "OptionalDouble[" + this.f29009b + "]";
        }
        return "OptionalDouble.empty";
    }
}
