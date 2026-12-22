package org.spongycastle.math.ec.custom.sec;

import com.google.api.client.http.HttpStatusCodes;
import java.math.BigInteger;
import org.spongycastle.math.ec.d;

/* JADX INFO: loaded from: classes7.dex */
public class o2 extends d.a {
    protected p2 infinity;

    public o2() {
        super(HttpStatusCodes.STATUS_CODE_CONFLICT, 87, 0, 0);
        this.infinity = new p2(this, null, null);
        this.f37045a = fromBigInteger(BigInteger.valueOf(1L));
        this.f37046b = fromBigInteger(new BigInteger(1, org.spongycastle.util.encoders.d.decode("0021A5C2C8EE9FEB5C4B9A753B7B476B7FD6422EF1F3DD674761FA99D6AC27C8A9A197B272822F6CD57A55AA4F50AE317B13545F")));
        this.order = new BigInteger(1, org.spongycastle.util.encoders.d.decode("010000000000000000000000000000000000000000000000000001E2AAD6A612F33307BE5FA47C3C9E052F838164CD37D9A21173"));
        this.cofactor = BigInteger.valueOf(2L);
        this.coord = 6;
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.d cloneCurve() {
        return new o2();
    }

    @Override // org.spongycastle.math.ec.d
    public org.spongycastle.math.ec.g createRawPoint(org.spongycastle.math.ec.e eVar, org.spongycastle.math.ec.e eVar2, boolean z10) {
        return new p2(this, eVar, eVar2, z10);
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
        return false;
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
        return new p2(this, eVar, eVar2, eVarArr, z10);
    }
}
