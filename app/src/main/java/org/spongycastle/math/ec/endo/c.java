package org.spongycastle.math.ec.endo;

import java.math.BigInteger;
import org.spongycastle.math.ec.h;
import org.spongycastle.math.ec.o;

/* JADX INFO: loaded from: classes7.dex */
public class c implements b {
    protected final org.spongycastle.math.ec.d curve;
    protected final d parameters;
    protected final h pointMap;

    public c(org.spongycastle.math.ec.d dVar, d dVar2) {
        this.curve = dVar;
        this.parameters = dVar2;
        this.pointMap = new o(dVar.fromBigInteger(dVar2.getBeta()));
    }

    public BigInteger calculateB(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        boolean z10 = bigInteger2.signum() < 0;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger2.abs());
        boolean zTestBit = bigIntegerMultiply.testBit(i10 - 1);
        BigInteger bigIntegerShiftRight = bigIntegerMultiply.shiftRight(i10);
        if (zTestBit) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(org.spongycastle.math.ec.c.ONE);
        }
        return z10 ? bigIntegerShiftRight.negate() : bigIntegerShiftRight;
    }

    @Override // org.spongycastle.math.ec.endo.b
    public BigInteger[] decomposeScalar(BigInteger bigInteger) {
        int bits = this.parameters.getBits();
        BigInteger bigIntegerCalculateB = calculateB(bigInteger, this.parameters.getG1(), bits);
        BigInteger bigIntegerCalculateB2 = calculateB(bigInteger, this.parameters.getG2(), bits);
        d dVar = this.parameters;
        return new BigInteger[]{bigInteger.subtract(bigIntegerCalculateB.multiply(dVar.getV1A()).add(bigIntegerCalculateB2.multiply(dVar.getV2A()))), bigIntegerCalculateB.multiply(dVar.getV1B()).add(bigIntegerCalculateB2.multiply(dVar.getV2B())).negate()};
    }

    @Override // org.spongycastle.math.ec.endo.b, org.spongycastle.math.ec.endo.a
    public h getPointMap() {
        return this.pointMap;
    }

    @Override // org.spongycastle.math.ec.endo.b, org.spongycastle.math.ec.endo.a
    public boolean hasEfficientPointMap() {
        return true;
    }
}
