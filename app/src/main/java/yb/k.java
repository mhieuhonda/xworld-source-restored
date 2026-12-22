package yb;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f47888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f47889b;

    public k(float f10, float f11) {
        this.f47888a = f10;
        this.f47889b = f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.l
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).floatValue());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (isEmpty() && ((k) obj).isEmpty()) {
            return true;
        }
        k kVar = (k) obj;
        return this.f47888a == kVar.f47888a && this.f47889b == kVar.f47889b;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.floatToIntBits(this.f47888a) * 31) + Float.floatToIntBits(this.f47889b);
    }

    @Override // yb.l
    public boolean isEmpty() {
        return this.f47888a >= this.f47889b;
    }

    @NotNull
    public String toString() {
        return this.f47888a + "..<" + this.f47889b;
    }

    public boolean contains(float f10) {
        return f10 >= this.f47888a && f10 < this.f47889b;
    }

    @Override // yb.l
    @NotNull
    public Float getEndExclusive() {
        return Float.valueOf(this.f47889b);
    }

    @Override // yb.l
    @NotNull
    public Float getStart() {
        return Float.valueOf(this.f47888a);
    }
}
