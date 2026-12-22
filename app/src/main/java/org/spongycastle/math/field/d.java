package org.spongycastle.math.field;

/* JADX INFO: loaded from: classes7.dex */
public class d implements f {
    protected final int[] exponents;

    public d(int[] iArr) {
        this.exponents = org.spongycastle.util.a.clone(iArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return org.spongycastle.util.a.areEqual(this.exponents, ((d) obj).exponents);
        }
        return false;
    }

    @Override // org.spongycastle.math.field.f
    public int getDegree() {
        return this.exponents[r0.length - 1];
    }

    @Override // org.spongycastle.math.field.f
    public int[] getExponentsPresent() {
        return org.spongycastle.util.a.clone(this.exponents);
    }

    public int hashCode() {
        return org.spongycastle.util.a.hashCode(this.exponents);
    }
}
