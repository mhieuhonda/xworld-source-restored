package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.ec.d;

/* JADX INFO: loaded from: classes7.dex */
public class m0 extends d.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BigInteger f37014q = new BigInteger(1, org.spongycastle.util.encoders.d.decode("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));
    protected p0 infinity;

    public m0() {
        super(f37014q);
        this.infinity = new p0(this, null, null);
        this.f37045a = fromBigInteger(new BigInteger(1, org.spongycastle.util.encoders.d.decode("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.f37046b = fromBigInteger(new BigInteger(1, org.spongycastle.util.encoders.d.decode("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.order = new BigInteger(1, org.spongycastle.util.encoders.d.decode("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.d cloneCurve() {
        return new m0();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        return new p0(this, eVar, eVar2, z10);
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.e fromBigInteger(BigInteger bigInteger) {
        return new o0(bigInteger);
    }

    @Override // org.spongycastle.math.ec.d
    public int getFieldSize() {
        return f37014q.bitLength();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g getInfinity() {
        return this.infinity;
    }

    public BigInteger getQ() {
        return f37014q;
    }

    @Override // org.spongycastle.math.ec.d
    public boolean supportsCoordinateSystem(int i10) {
        return i10 == 2;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        return new p0(this, eVar, eVar2, eVarArr, z10);
    }
}
