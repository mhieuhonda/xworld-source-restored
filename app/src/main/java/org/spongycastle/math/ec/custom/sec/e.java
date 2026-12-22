package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.ec.d;

/* JADX INFO: loaded from: classes7.dex */
public class e extends d.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BigInteger f36989q = k.f37007q;
    protected f infinity;

    public e() {
        super(f36989q);
        this.infinity = new f(this, null, null);
        this.f37045a = fromBigInteger(org.spongycastle.math.ec.c.ZERO);
        this.f37046b = fromBigInteger(BigInteger.valueOf(7L));
        this.order = new BigInteger(1, org.spongycastle.util.encoders.d.decode("0100000000000000000001B8FA16DFAB9ACA16B6B3"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.d cloneCurve() {
        return new e();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        return new f(this, eVar, eVar2, z10);
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.e fromBigInteger(BigInteger bigInteger) {
        return new m(bigInteger);
    }

    @Override // org.spongycastle.math.ec.d
    public int getFieldSize() {
        return f36989q.bitLength();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g getInfinity() {
        return this.infinity;
    }

    public BigInteger getQ() {
        return f36989q;
    }

    @Override // org.spongycastle.math.ec.d
    public boolean supportsCoordinateSystem(int i10) {
        return i10 == 2;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        return new f(this, eVar, eVar2, eVarArr, z10);
    }
}
