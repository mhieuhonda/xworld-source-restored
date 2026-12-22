package yb;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f47872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f47873b;

    public c(float f10, float f11) {
        this.f47872a = f10;
        this.f47873b = f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.d, yb.e
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).floatValue());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return this.f47872a == cVar.f47872a && this.f47873b == cVar.f47873b;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.floatToIntBits(this.f47872a) * 31) + Float.floatToIntBits(this.f47873b);
    }

    @Override // yb.d, yb.e
    public boolean isEmpty() {
        return this.f47872a > this.f47873b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.d
    public /* bridge */ /* synthetic */ boolean lessThanOrEquals(Comparable comparable, Comparable comparable2) {
        return lessThanOrEquals(((Number) comparable).floatValue(), ((Number) comparable2).floatValue());
    }

    @NotNull
    public String toString() {
        return this.f47872a + ".." + this.f47873b;
    }

    public boolean contains(float f10) {
        return f10 >= this.f47872a && f10 <= this.f47873b;
    }

    @Override // yb.d, yb.e
    @NotNull
    public Float getEndInclusive() {
        return Float.valueOf(this.f47873b);
    }

    @Override // yb.d, yb.e
    @NotNull
    public Float getStart() {
        return Float.valueOf(this.f47872a);
    }

    public boolean lessThanOrEquals(float f10, float f11) {
        return f10 <= f11;
    }
}
