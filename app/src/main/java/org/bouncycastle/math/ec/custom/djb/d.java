package org.bouncycastle.math.ec.custom.djb;

import hh.h;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.i;

/* JADX INFO: loaded from: classes7.dex */
public class d extends i.c {
    public d(e eVar, f fVar, f fVar2) {
        super(eVar, fVar, fVar2);
    }

    @Override // org.bouncycastle.math.ec.i
    public i add(i iVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (isInfinity()) {
            return iVar;
        }
        if (iVar.isInfinity()) {
            return this;
        }
        if (this == iVar) {
            return twice();
        }
        e curve = getCurve();
        c cVar = (c) this.f35780x;
        c cVar2 = (c) this.f35781y;
        c cVar3 = (c) this.zs[0];
        c cVar4 = (c) iVar.getXCoord();
        c cVar5 = (c) iVar.getYCoord();
        c cVar6 = (c) iVar.getZCoord(0);
        int[] iArrCreateExt = h.createExt();
        int[] iArrCreate = h.create();
        int[] iArrCreate2 = h.create();
        int[] iArrCreate3 = h.create();
        boolean zIsOne = cVar3.isOne();
        if (zIsOne) {
            iArr = cVar4.f35548x;
            iArr2 = cVar5.f35548x;
        } else {
            b.square(cVar3.f35548x, iArrCreate2);
            b.multiply(iArrCreate2, cVar4.f35548x, iArrCreate);
            b.multiply(iArrCreate2, cVar3.f35548x, iArrCreate2);
            b.multiply(iArrCreate2, cVar5.f35548x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = cVar6.isOne();
        if (zIsOne2) {
            iArr3 = cVar.f35548x;
            iArr4 = cVar2.f35548x;
        } else {
            b.square(cVar6.f35548x, iArrCreate3);
            b.multiply(iArrCreate3, cVar.f35548x, iArrCreateExt);
            b.multiply(iArrCreate3, cVar6.f35548x, iArrCreate3);
            b.multiply(iArrCreate3, cVar2.f35548x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = h.create();
        b.subtract(iArr3, iArr, iArrCreate4);
        b.subtract(iArr4, iArr2, iArrCreate);
        if (h.isZero(iArrCreate4)) {
            return h.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        int[] iArrCreate5 = h.create();
        b.square(iArrCreate4, iArrCreate5);
        int[] iArrCreate6 = h.create();
        b.multiply(iArrCreate5, iArrCreate4, iArrCreate6);
        b.multiply(iArrCreate5, iArr3, iArrCreate2);
        b.negate(iArrCreate6, iArrCreate6);
        h.mul(iArr4, iArrCreate6, iArrCreateExt);
        b.reduce27(h.addBothTo(iArrCreate2, iArrCreate2, iArrCreate6), iArrCreate6);
        c cVar7 = new c(iArrCreate3);
        b.square(iArrCreate, cVar7.f35548x);
        int[] iArr5 = cVar7.f35548x;
        b.subtract(iArr5, iArrCreate6, iArr5);
        c cVar8 = new c(iArrCreate6);
        b.subtract(iArrCreate2, cVar7.f35548x, cVar8.f35548x);
        b.multiplyAddToExt(cVar8.f35548x, iArrCreate, iArrCreateExt);
        b.reduce(iArrCreateExt, cVar8.f35548x);
        c cVar9 = new c(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = cVar9.f35548x;
            b.multiply(iArr6, cVar3.f35548x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = cVar9.f35548x;
            b.multiply(iArr7, cVar6.f35548x, iArr7);
        }
        if (!zIsOne || !zIsOne2) {
            iArrCreate5 = null;
        }
        return new d(curve, cVar7, cVar8, new f[]{cVar9, calculateJacobianModifiedW(cVar9, iArrCreate5)});
    }

    public c calculateJacobianModifiedW(c cVar, int[] iArr) {
        c cVar2 = (c) getCurve().getA();
        if (cVar.isOne()) {
            return cVar2;
        }
        c cVar3 = new c();
        if (iArr == null) {
            iArr = cVar3.f35548x;
            b.square(cVar.f35548x, iArr);
        }
        b.square(iArr, cVar3.f35548x);
        int[] iArr2 = cVar3.f35548x;
        b.multiply(iArr2, cVar2.f35548x, iArr2);
        return cVar3;
    }

    @Override // org.bouncycastle.math.ec.i
    public i detach() {
        return new d(null, getAffineXCoord(), getAffineYCoord());
    }

    public c getJacobianModifiedW() {
        f[] fVarArr = this.zs;
        c cVar = (c) fVarArr[1];
        if (cVar != null) {
            return cVar;
        }
        c cVarCalculateJacobianModifiedW = calculateJacobianModifiedW((c) fVarArr[0], null);
        fVarArr[1] = cVarCalculateJacobianModifiedW;
        return cVarCalculateJacobianModifiedW;
    }

    @Override // org.bouncycastle.math.ec.i
    public f getZCoord(int i10) {
        return i10 == 1 ? getJacobianModifiedW() : super.getZCoord(i10);
    }

    @Override // org.bouncycastle.math.ec.i
    public i negate() {
        return isInfinity() ? this : new d(getCurve(), this.f35780x, this.f35781y.negate(), this.zs);
    }

    @Override // org.bouncycastle.math.ec.i
    public i threeTimes() {
        return (isInfinity() || this.f35781y.isZero()) ? this : twiceJacobianModified(false).add(this);
    }

    @Override // org.bouncycastle.math.ec.i
    public i twice() {
        if (isInfinity()) {
            return this;
        }
        return this.f35781y.isZero() ? getCurve().getInfinity() : twiceJacobianModified(true);
    }

    public d twiceJacobianModified(boolean z10) {
        c cVar;
        c cVar2 = (c) this.f35780x;
        c cVar3 = (c) this.f35781y;
        c cVar4 = (c) this.zs[0];
        c jacobianModifiedW = getJacobianModifiedW();
        int[] iArrCreate = h.create();
        b.square(cVar2.f35548x, iArrCreate);
        b.reduce27(h.addBothTo(iArrCreate, iArrCreate, iArrCreate) + h.addTo(jacobianModifiedW.f35548x, iArrCreate), iArrCreate);
        int[] iArrCreate2 = h.create();
        b.twice(cVar3.f35548x, iArrCreate2);
        int[] iArrCreate3 = h.create();
        b.multiply(iArrCreate2, cVar3.f35548x, iArrCreate3);
        int[] iArrCreate4 = h.create();
        b.multiply(iArrCreate3, cVar2.f35548x, iArrCreate4);
        b.twice(iArrCreate4, iArrCreate4);
        int[] iArrCreate5 = h.create();
        b.square(iArrCreate3, iArrCreate5);
        b.twice(iArrCreate5, iArrCreate5);
        c cVar5 = new c(iArrCreate3);
        b.square(iArrCreate, cVar5.f35548x);
        int[] iArr = cVar5.f35548x;
        b.subtract(iArr, iArrCreate4, iArr);
        int[] iArr2 = cVar5.f35548x;
        b.subtract(iArr2, iArrCreate4, iArr2);
        c cVar6 = new c(iArrCreate4);
        b.subtract(iArrCreate4, cVar5.f35548x, cVar6.f35548x);
        int[] iArr3 = cVar6.f35548x;
        b.multiply(iArr3, iArrCreate, iArr3);
        int[] iArr4 = cVar6.f35548x;
        b.subtract(iArr4, iArrCreate5, iArr4);
        c cVar7 = new c(iArrCreate2);
        if (!h.isOne(cVar4.f35548x)) {
            int[] iArr5 = cVar7.f35548x;
            b.multiply(iArr5, cVar4.f35548x, iArr5);
        }
        if (z10) {
            cVar = new c(iArrCreate5);
            int[] iArr6 = cVar.f35548x;
            b.multiply(iArr6, jacobianModifiedW.f35548x, iArr6);
            int[] iArr7 = cVar.f35548x;
            b.twice(iArr7, iArr7);
        } else {
            cVar = null;
        }
        return new d(getCurve(), cVar5, cVar6, new f[]{cVar7, cVar});
    }

    @Override // org.bouncycastle.math.ec.i
    public i twicePlus(i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twiceJacobianModified(false).add(iVar);
    }

    public d(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
