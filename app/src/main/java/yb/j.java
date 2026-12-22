package yb;

import androidx.compose.animation.core.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f47886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f47887b;

    public j(double d10, double d11) {
        this.f47886a = d10;
        this.f47887b = d11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.l
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).doubleValue());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (isEmpty() && ((j) obj).isEmpty()) {
            return true;
        }
        j jVar = (j) obj;
        return this.f47886a == jVar.f47886a && this.f47887b == jVar.f47887b;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (q.a(this.f47886a) * 31) + q.a(this.f47887b);
    }

    @Override // yb.l
    public boolean isEmpty() {
        return this.f47886a >= this.f47887b;
    }

    @NotNull
    public String toString() {
        return this.f47886a + "..<" + this.f47887b;
    }

    public boolean contains(double d10) {
        return d10 >= this.f47886a && d10 < this.f47887b;
    }

    @Override // yb.l
    @NotNull
    public Double getEndExclusive() {
        return Double.valueOf(this.f47887b);
    }

    @Override // yb.l
    @NotNull
    public Double getStart() {
        return Double.valueOf(this.f47886a);
    }
}
