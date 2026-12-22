package org.spongycastle.math.ec.custom.djb;

import java.math.BigInteger;
import org.spongycastle.math.ec.d;
import org.spongycastle.math.ec.e;
import tl.g;

/* JADX INFO: loaded from: classes7.dex */
public class a extends d.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BigInteger f36967q = g.toBigInteger(b.f36968a);
    protected d infinity;

    public a() {
        super(f36967q);
        this.infinity = new d(this, null, null);
        this.f37045a = fromBigInteger(new BigInteger(1, org.spongycastle.util.encoders.d.decode("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144")));
        this.f37046b = fromBigInteger(new BigInteger(1, org.spongycastle.util.encoders.d.decode("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864")));
        this.order = new BigInteger(1, org.spongycastle.util.encoders.d.decode("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.cofactor = BigInteger.valueOf(8L);
        this.coord = 4;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.d cloneCurve() {
        return new a();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(e eVar, e eVar2, boolean z10) {
        return new d(this, eVar, eVar2, z10);
    }

    @Override // org.spongycastle.math.ec.d
    public e fromBigInteger(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @Override // org.spongycastle.math.ec.d
    public int getFieldSize() {
        return f36967q.bitLength();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g getInfinity() {
        return this.infinity;
    }

    public BigInteger getQ() {
        return f36967q;
    }

    @Override // org.spongycastle.math.ec.d
    public boolean supportsCoordinateSystem(int i10) {
        return i10 == 4;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(e eVar, e eVar2, e[] eVarArr, boolean z10) {
        return new d(this, eVar, eVar2, eVarArr, z10);
    }
}
