package org.spongycastle.math.ec.custom.djb;

import org.spongycastle.math.ec.e;
import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class d extends g.b {
    public d(org.spongycastle.math.ec.d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // org.spongycastle.math.ec.g
    public g add(g gVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (isInfinity()) {
            return gVar;
        }
        if (gVar.isInfinity()) {
            return this;
        }
        if (this == gVar) {
            return twice();
        }
        org.spongycastle.math.ec.d curve = getCurve();
        c cVar = (c) this.f37066x;
        c cVar2 = (c) this.f37067y;
        c cVar3 = (c) this.zs[0];
        c cVar4 = (c) gVar.getXCoord();
        c cVar5 = (c) gVar.getYCoord();
        c cVar6 = (c) gVar.getZCoord(0);
        int[] iArrCreateExt = tl.g.createExt();
        int[] iArrCreate = tl.g.create();
        int[] iArrCreate2 = tl.g.create();
        int[] iArrCreate3 = tl.g.create();
        boolean zIsOne = cVar3.isOne();
        if (zIsOne) {
            iArr = cVar4.f36971x;
            iArr2 = cVar5.f36971x;
        } else {
            b.square(cVar3.f36971x, iArrCreate2);
            b.multiply(iArrCreate2, cVar4.f36971x, iArrCreate);
            b.multiply(iArrCreate2, cVar3.f36971x, iArrCreate2);
            b.multiply(iArrCreate2, cVar5.f36971x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = cVar6.isOne();
        if (zIsOne2) {
            iArr3 = cVar.f36971x;
            iArr4 = cVar2.f36971x;
        } else {
            b.square(cVar6.f36971x, iArrCreate3);
            b.multiply(iArrCreate3, cVar.f36971x, iArrCreateExt);
            b.multiply(iArrCreate3, cVar6.f36971x, iArrCreate3);
            b.multiply(iArrCreate3, cVar2.f36971x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = tl.g.create();
        b.subtract(iArr3, iArr, iArrCreate4);
        b.subtract(iArr4, iArr2, iArrCreate);
        if (tl.g.isZero(iArrCreate4)) {
            return tl.g.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        int[] iArrCreate5 = tl.g.create();
        b.square(iArrCreate4, iArrCreate5);
        int[] iArrCreate6 = tl.g.create();
        b.multiply(iArrCreate5, iArrCreate4, iArrCreate6);
        b.multiply(iArrCreate5, iArr3, iArrCreate2);
        b.negate(iArrCreate6, iArrCreate6);
        tl.g.mul(iArr4, iArrCreate6, iArrCreateExt);
        b.reduce27(tl.g.addBothTo(iArrCreate2, iArrCreate2, iArrCreate6), iArrCreate6);
        c cVar7 = new c(iArrCreate3);
        b.square(iArrCreate, cVar7.f36971x);
        int[] iArr5 = cVar7.f36971x;
        b.subtract(iArr5, iArrCreate6, iArr5);
        c cVar8 = new c(iArrCreate6);
        b.subtract(iArrCreate2, cVar7.f36971x, cVar8.f36971x);
        b.multiplyAddToExt(cVar8.f36971x, iArrCreate, iArrCreateExt);
        b.reduce(iArrCreateExt, cVar8.f36971x);
        c cVar9 = new c(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = cVar9.f36971x;
            b.multiply(iArr6, cVar3.f36971x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = cVar9.f36971x;
            b.multiply(iArr7, cVar6.f36971x, iArr7);
        }
        if (!zIsOne || !zIsOne2) {
            iArrCreate5 = null;
        }
        return new d(curve, cVar7, cVar8, new e[]{cVar9, calculateJacobianModifiedW(cVar9, iArrCreate5)}, this.withCompression);
    }

    public c calculateJacobianModifiedW(c cVar, int[] iArr) {
        c cVar2 = (c) getCurve().getA();
        if (cVar.isOne()) {
            return cVar2;
        }
        c cVar3 = new c();
        if (iArr == null) {
            iArr = cVar3.f36971x;
            b.square(cVar.f36971x, iArr);
        }
        b.square(iArr, cVar3.f36971x);
        int[] iArr2 = cVar3.f36971x;
        b.multiply(iArr2, cVar2.f36971x, iArr2);
        return cVar3;
    }

    @Override // org.spongycastle.math.ec.g
    public g detach() {
        return new d(null, getAffineXCoord(), getAffineYCoord());
    }

    public c getJacobianModifiedW() {
        e[] eVarArr = this.zs;
        c cVar = (c) eVarArr[1];
        if (cVar != null) {
            return cVar;
        }
        c cVarCalculateJacobianModifiedW = calculateJacobianModifiedW((c) eVarArr[0], null);
        eVarArr[1] = cVarCalculateJacobianModifiedW;
        return cVarCalculateJacobianModifiedW;
    }

    @Override // org.spongycastle.math.ec.g
    public e getZCoord(int i10) {
        return i10 == 1 ? getJacobianModifiedW() : super.getZCoord(i10);
    }

    @Override // org.spongycastle.math.ec.g
    public g negate() {
        return isInfinity() ? this : new d(getCurve(), this.f37066x, this.f37067y.negate(), this.zs, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public g threeTimes() {
        return (isInfinity() || this.f37067y.isZero()) ? this : twiceJacobianModified(false).add(this);
    }

    @Override // org.spongycastle.math.ec.g
    public g twice() {
        if (isInfinity()) {
            return this;
        }
        return this.f37067y.isZero() ? getCurve().getInfinity() : twiceJacobianModified(true);
    }

    public d twiceJacobianModified(boolean z10) {
        c cVar;
        c cVar2 = (c) this.f37066x;
        c cVar3 = (c) this.f37067y;
        c cVar4 = (c) this.zs[0];
        c jacobianModifiedW = getJacobianModifiedW();
        int[] iArrCreate = tl.g.create();
        b.square(cVar2.f36971x, iArrCreate);
        b.reduce27(tl.g.addBothTo(iArrCreate, iArrCreate, iArrCreate) + tl.g.addTo(jacobianModifiedW.f36971x, iArrCreate), iArrCreate);
        int[] iArrCreate2 = tl.g.create();
        b.twice(cVar3.f36971x, iArrCreate2);
        int[] iArrCreate3 = tl.g.create();
        b.multiply(iArrCreate2, cVar3.f36971x, iArrCreate3);
        int[] iArrCreate4 = tl.g.create();
        b.multiply(iArrCreate3, cVar2.f36971x, iArrCreate4);
        b.twice(iArrCreate4, iArrCreate4);
        int[] iArrCreate5 = tl.g.create();
        b.square(iArrCreate3, iArrCreate5);
        b.twice(iArrCreate5, iArrCreate5);
        c cVar5 = new c(iArrCreate3);
        b.square(iArrCreate, cVar5.f36971x);
        int[] iArr = cVar5.f36971x;
        b.subtract(iArr, iArrCreate4, iArr);
        int[] iArr2 = cVar5.f36971x;
        b.subtract(iArr2, iArrCreate4, iArr2);
        c cVar6 = new c(iArrCreate4);
        b.subtract(iArrCreate4, cVar5.f36971x, cVar6.f36971x);
        int[] iArr3 = cVar6.f36971x;
        b.multiply(iArr3, iArrCreate, iArr3);
        int[] iArr4 = cVar6.f36971x;
        b.subtract(iArr4, iArrCreate5, iArr4);
        c cVar7 = new c(iArrCreate2);
        if (!tl.g.isOne(cVar4.f36971x)) {
            int[] iArr5 = cVar7.f36971x;
            b.multiply(iArr5, cVar4.f36971x, iArr5);
        }
        if (z10) {
            cVar = new c(iArrCreate5);
            int[] iArr6 = cVar.f36971x;
            b.multiply(iArr6, jacobianModifiedW.f36971x, iArr6);
            int[] iArr7 = cVar.f36971x;
            b.twice(iArr7, iArr7);
        } else {
            cVar = null;
        }
        return new d(getCurve(), cVar5, cVar6, new e[]{cVar7, cVar}, this.withCompression);
    }

    @Override // org.spongycastle.math.ec.g
    public g twicePlus(g gVar) {
        return this == gVar ? threeTimes() : isInfinity() ? gVar : gVar.isInfinity() ? twice() : this.f37067y.isZero() ? gVar : twiceJacobianModified(false).add(gVar);
    }

    public d(org.spongycastle.math.ec.d dVar, e eVar, e eVar2, boolean z10) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z10;
    }

    public d(org.spongycastle.math.ec.d dVar, e eVar, e eVar2, e[] eVarArr, boolean z10) {
        super(dVar, eVar, eVar2, eVarArr);
        this.withCompression = z10;
    }
}
