package yb;

import androidx.compose.animation.core.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f47870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f47871b;

    public b(double d10, double d11) {
        this.f47870a = d10;
        this.f47871b = d11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.d, yb.e
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).doubleValue());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (isEmpty() && ((b) obj).isEmpty()) {
            return true;
        }
        b bVar = (b) obj;
        return this.f47870a == bVar.f47870a && this.f47871b == bVar.f47871b;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (q.a(this.f47870a) * 31) + q.a(this.f47871b);
    }

    @Override // yb.d, yb.e
    public boolean isEmpty() {
        return this.f47870a > this.f47871b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.d
    public /* bridge */ /* synthetic */ boolean lessThanOrEquals(Comparable comparable, Comparable comparable2) {
        return lessThanOrEquals(((Number) comparable).doubleValue(), ((Number) comparable2).doubleValue());
    }

    @NotNull
    public String toString() {
        return this.f47870a + ".." + this.f47871b;
    }

    public boolean contains(double d10) {
        return d10 >= this.f47870a && d10 <= this.f47871b;
    }

    @Override // yb.d, yb.e
    @NotNull
    public Double getEndInclusive() {
        return Double.valueOf(this.f47871b);
    }

    @Override // yb.d, yb.e
    @NotNull
    public Double getStart() {
        return Double.valueOf(this.f47870a);
    }

    public boolean lessThanOrEquals(double d10, double d11) {
        return d10 <= d11;
    }
}
