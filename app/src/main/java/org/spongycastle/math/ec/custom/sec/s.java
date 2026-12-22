package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.ec.d;

/* JADX INFO: loaded from: classes7.dex */
public class s extends d.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BigInteger f37029q = new BigInteger(1, org.spongycastle.util.encoders.d.decode("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"));
    protected v infinity;

    public s() {
        super(f37029q);
        this.infinity = new v(this, null, null);
        this.f37045a = fromBigInteger(new BigInteger(1, org.spongycastle.util.encoders.d.decode("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC")));
        this.f37046b = fromBigInteger(new BigInteger(1, org.spongycastle.util.encoders.d.decode("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1")));
        this.order = new BigInteger(1, org.spongycastle.util.encoders.d.decode("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.d cloneCurve() {
        return new s();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        return new v(this, eVar, eVar2, z10);
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.e fromBigInteger(BigInteger bigInteger) {
        return new u(bigInteger);
    }

    @Override // org.spongycastle.math.ec.d
    public int getFieldSize() {
        return f37029q.bitLength();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g getInfinity() {
        return this.infinity;
    }

    public BigInteger getQ() {
        return f37029q;
    }

    @Override // org.spongycastle.math.ec.d
    public boolean supportsCoordinateSystem(int i10) {
        return i10 == 2;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        return new v(this, eVar, eVar2, eVarArr, z10);
    }
}
