package org.spongycastle.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class e implements g {
    protected final f minimalPolynomial;
    protected final b subfield;

    public e(b bVar, f fVar) {
        this.subfield = bVar;
        this.minimalPolynomial = fVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.subfield.equals(eVar.subfield) && this.minimalPolynomial.equals(eVar.minimalPolynomial);
    }

    @Override // org.spongycastle.math.field.g, org.spongycastle.math.field.a, org.spongycastle.math.field.b
    public BigInteger getCharacteristic() {
        return this.subfield.getCharacteristic();
    }

    @Override // org.spongycastle.math.field.g, org.spongycastle.math.field.a
    public int getDegree() {
        return this.minimalPolynomial.getDegree();
    }

    @Override // org.spongycastle.math.field.g, org.spongycastle.math.field.a, org.spongycastle.math.field.b
    public int getDimension() {
        return this.subfield.getDimension() * this.minimalPolynomial.getDegree();
    }

    @Override // org.spongycastle.math.field.g
    public f getMinimalPolynomial() {
        return this.minimalPolynomial;
    }

    @Override // org.spongycastle.math.field.g, org.spongycastle.math.field.a
    public b getSubfield() {
        return this.subfield;
    }

    public int hashCode() {
        return this.subfield.hashCode() ^ org.spongycastle.util.f.rotateLeft(this.minimalPolynomial.hashCode(), 16);
    }
}
