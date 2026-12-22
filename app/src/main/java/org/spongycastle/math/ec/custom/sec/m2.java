package org.spongycastle.math.ec.custom.sec;

import com.google.api.client.http.HttpStatusCodes;
import java.math.BigInteger;
import org.spongycastle.math.ec.d;

/* JADX INFO: loaded from: classes7.dex */
public class m2 extends d.a {
    protected n2 infinity;

    public m2() {
        super(HttpStatusCodes.STATUS_CODE_CONFLICT, 87, 0, 0);
        this.infinity = new n2(this, null, null);
        this.f37045a = fromBigInteger(BigInteger.valueOf(0L));
        this.f37046b = fromBigInteger(BigInteger.valueOf(1L));
        this.order = new BigInteger(1, org.spongycastle.util.encoders.d.decode("7FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE5F83B2D4EA20400EC4557D5ED3E3E7CA5B4B5C83B8E01E5FCF"));
        this.cofactor = BigInteger.valueOf(4L);
        this.coord = 6;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.d cloneCurve() {
        return new m2();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.f createDefaultMultiplier() {
        return new org.spongycastle.math.ec.u();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        return new n2(this, eVar, eVar2, z10);
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.e fromBigInteger(BigInteger bigInteger) {
        return new l2(bigInteger);
    }

    @Override // org.spongycastle.math.ec.d
    public int getFieldSize() {
        return HttpStatusCodes.STATUS_CODE_CONFLICT;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g getInfinity() {
        return this.infinity;
    }

    public int getK1() {
        return 87;
    }

    public int getK2() {
        return 0;
    }

    public int getK3() {
        return 0;
    }

    public int getM() {
        return HttpStatusCodes.STATUS_CODE_CONFLICT;
    }

    @Override // org.spongycastle.math.ec.d.a
    public boolean isKoblitz() {
        return true;
    }

    public boolean isTrinomial() {
        return true;
    }

    @Override // org.spongycastle.math.ec.d
    public boolean supportsCoordinateSystem(int i10) {
        return i10 == 6;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, org.spongycastle.math.ec.e[] eVarArr, boolean z10) {
        return new n2(this, eVar, eVar2, eVarArr, z10);
    }
}
