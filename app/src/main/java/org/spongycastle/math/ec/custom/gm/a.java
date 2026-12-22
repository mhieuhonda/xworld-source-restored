package org.spongycastle.math.ec.custom.gm;

import java.math.BigInteger;
import org.spongycastle.math.ec.d;
import org.spongycastle.math.ec.e;
import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class a extends d.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BigInteger f36972q = new BigInteger(1, org.spongycastle.util.encoders.d.decode("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));
    protected d infinity;

    public a() {
        super(f36972q);
        this.infinity = new d(this, null, null);
        this.f37045a = fromBigInteger(new BigInteger(1, org.spongycastle.util.encoders.d.decode("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC")));
        this.f37046b = fromBigInteger(new BigInteger(1, org.spongycastle.util.encoders.d.decode("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93")));
        this.order = new BigInteger(1, org.spongycastle.util.encoders.d.decode("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.d cloneCurve() {
        return new a();
    }

    @Override // org.spongycastle.math.ec.d
    public g createRawPoint(e eVar, e eVar2, boolean z10) {
        return new d(this, eVar, eVar2, z10);
    }

    @Override // org.spongycastle.math.ec.d
    public e fromBigInteger(BigInteger bigInteger) {
        return new c(bigInteger);
    }

    @Override // org.spongycastle.math.ec.d
    public int getFieldSize() {
        return f36972q.bitLength();
    }

    @Override // org.spongycastle.math.ec.d
    public g getInfinity() {
        return this.infinity;
    }

    public BigInteger getQ() {
        return f36972q;
    }

    @Override // org.spongycastle.math.ec.d
    public boolean supportsCoordinateSystem(int i10) {
        return i10 == 2;
    }

    @Override // org.spongycastle.math.ec.d
    public g createRawPoint(e eVar, e eVar2, e[] eVarArr, boolean z10) {
        return new d(this, eVar, eVar2, eVarArr, z10);
    }
}
