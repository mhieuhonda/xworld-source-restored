package org.bouncycastle.math.ec.custom.gm;

import hh.h;
import hh.n;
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
        c cVar3 = (c) iVar.getXCoord();
        c cVar4 = (c) iVar.getYCoord();
        c cVar5 = (c) this.zs[0];
        c cVar6 = (c) iVar.getZCoord(0);
        int[] iArrCreateExt = h.createExt();
        int[] iArrCreate = h.create();
        int[] iArrCreate2 = h.create();
        int[] iArrCreate3 = h.create();
        boolean zIsOne = cVar5.isOne();
        if (zIsOne) {
            iArr = cVar3.f35556x;
            iArr2 = cVar4.f35556x;
        } else {
            b.square(cVar5.f35556x, iArrCreate2);
            b.multiply(iArrCreate2, cVar3.f35556x, iArrCreate);
            b.multiply(iArrCreate2, cVar5.f35556x, iArrCreate2);
            b.multiply(iArrCreate2, cVar4.f35556x, iArrCreate2);
            iArr = iArrCreate;
            iArr2 = iArrCreate2;
        }
        boolean zIsOne2 = cVar6.isOne();
        if (zIsOne2) {
            iArr3 = cVar.f35556x;
            iArr4 = cVar2.f35556x;
        } else {
            b.square(cVar6.f35556x, iArrCreate3);
            b.multiply(iArrCreate3, cVar.f35556x, iArrCreateExt);
            b.multiply(iArrCreate3, cVar6.f35556x, iArrCreate3);
            b.multiply(iArrCreate3, cVar2.f35556x, iArrCreate3);
            iArr3 = iArrCreateExt;
            iArr4 = iArrCreate3;
        }
        int[] iArrCreate4 = h.create();
        b.subtract(iArr3, iArr, iArrCreate4);
        b.subtract(iArr4, iArr2, iArrCreate);
        if (h.isZero(iArrCreate4)) {
            return h.isZero(iArrCreate) ? twice() : curve.getInfinity();
        }
        b.square(iArrCreate4, iArrCreate2);
        int[] iArrCreate5 = h.create();
        b.multiply(iArrCreate2, iArrCreate4, iArrCreate5);
        b.multiply(iArrCreate2, iArr3, iArrCreate2);
        b.negate(iArrCreate5, iArrCreate5);
        h.mul(iArr4, iArrCreate5, iArrCreateExt);
        b.reduce32(h.addBothTo(iArrCreate2, iArrCreate2, iArrCreate5), iArrCreate5);
        c cVar7 = new c(iArrCreate3);
        b.square(iArrCreate, cVar7.f35556x);
        int[] iArr5 = cVar7.f35556x;
        b.subtract(iArr5, iArrCreate5, iArr5);
        c cVar8 = new c(iArrCreate5);
        b.subtract(iArrCreate2, cVar7.f35556x, cVar8.f35556x);
        b.multiplyAddToExt(cVar8.f35556x, iArrCreate, iArrCreateExt);
        b.reduce(iArrCreateExt, cVar8.f35556x);
        c cVar9 = new c(iArrCreate4);
        if (!zIsOne) {
            int[] iArr6 = cVar9.f35556x;
            b.multiply(iArr6, cVar5.f35556x, iArr6);
        }
        if (!zIsOne2) {
            int[] iArr7 = cVar9.f35556x;
            b.multiply(iArr7, cVar6.f35556x, iArr7);
        }
        return new d(curve, cVar7, cVar8, new f[]{cVar9});
    }

    @Override // org.bouncycastle.math.ec.i
    public i detach() {
        return new d(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.bouncycastle.math.ec.i
    public i negate() {
        return isInfinity() ? this : new d(this.curve, this.f35780x, this.f35781y.negate(), this.zs);
    }

    @Override // org.bouncycastle.math.ec.i
    public i threeTimes() {
        return (isInfinity() || this.f35781y.isZero()) ? this : twice().add(this);
    }

    @Override // org.bouncycastle.math.ec.i
    public i twice() {
        if (isInfinity()) {
            return this;
        }
        e curve = getCurve();
        c cVar = (c) this.f35781y;
        if (cVar.isZero()) {
            return curve.getInfinity();
        }
        c cVar2 = (c) this.f35780x;
        c cVar3 = (c) this.zs[0];
        int[] iArrCreate = h.create();
        int[] iArrCreate2 = h.create();
        int[] iArrCreate3 = h.create();
        b.square(cVar.f35556x, iArrCreate3);
        int[] iArrCreate4 = h.create();
        b.square(iArrCreate3, iArrCreate4);
        boolean zIsOne = cVar3.isOne();
        int[] iArr = cVar3.f35556x;
        if (!zIsOne) {
            b.square(iArr, iArrCreate2);
            iArr = iArrCreate2;
        }
        b.subtract(cVar2.f35556x, iArr, iArrCreate);
        b.add(cVar2.f35556x, iArr, iArrCreate2);
        b.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        b.reduce32(h.addBothTo(iArrCreate2, iArrCreate2, iArrCreate2), iArrCreate2);
        b.multiply(iArrCreate3, cVar2.f35556x, iArrCreate3);
        b.reduce32(n.shiftUpBits(8, iArrCreate3, 2, 0), iArrCreate3);
        b.reduce32(n.shiftUpBits(8, iArrCreate4, 3, 0, iArrCreate), iArrCreate);
        c cVar4 = new c(iArrCreate4);
        b.square(iArrCreate2, cVar4.f35556x);
        int[] iArr2 = cVar4.f35556x;
        b.subtract(iArr2, iArrCreate3, iArr2);
        int[] iArr3 = cVar4.f35556x;
        b.subtract(iArr3, iArrCreate3, iArr3);
        c cVar5 = new c(iArrCreate3);
        b.subtract(iArrCreate3, cVar4.f35556x, cVar5.f35556x);
        int[] iArr4 = cVar5.f35556x;
        b.multiply(iArr4, iArrCreate2, iArr4);
        int[] iArr5 = cVar5.f35556x;
        b.subtract(iArr5, iArrCreate, iArr5);
        c cVar6 = new c(iArrCreate2);
        b.twice(cVar.f35556x, cVar6.f35556x);
        if (!zIsOne) {
            int[] iArr6 = cVar6.f35556x;
            b.multiply(iArr6, cVar3.f35556x, iArr6);
        }
        return new d(curve, cVar4, cVar5, new f[]{cVar6});
    }

    @Override // org.bouncycastle.math.ec.i
    public i twicePlus(i iVar) {
        return this == iVar ? threeTimes() : isInfinity() ? iVar : iVar.isInfinity() ? twice() : this.f35781y.isZero() ? iVar : twice().add(iVar);
    }

    public d(e eVar, f fVar, f fVar2, f[] fVarArr) {
        super(eVar, fVar, fVar2, fVarArr);
    }
}
