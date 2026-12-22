package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class x0 extends v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v[] f35096e;

    public x0(byte[] bArr) {
        this(bArr, 1000);
    }

    public static byte[] i(v[] vVarArr) {
        int length = vVarArr.length;
        if (length == 0) {
            return v.f35085c;
        }
        if (length == 1) {
            return vVarArr[0].f35086a;
        }
        int length2 = 0;
        for (v vVar : vVarArr) {
            length2 += vVar.f35086a.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (v vVar2 : vVarArr) {
            byte[] bArr2 = vVar2.f35086a;
            System.arraycopy(bArr2, 0, bArr, length3, bArr2.length);
            length3 += bArr2.length;
        }
        return bArr;
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        xVar.q(z10, 36);
        xVar.g(128);
        v[] vVarArr = this.f35096e;
        if (vVarArr == null) {
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f35086a;
                if (i10 >= bArr.length) {
                    break;
                }
                int iMin = Math.min(bArr.length - i10, this.f35095d);
                s1.i(xVar, true, this.f35086a, i10, iMin);
                i10 += iMin;
            }
        } else {
            xVar.t(vVarArr);
        }
        xVar.g(0);
        xVar.g(0);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return true;
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        int iE = z10 ? 4 : 3;
        if (this.f35096e == null) {
            int length = this.f35086a.length;
            int i10 = this.f35095d;
            int i11 = length / i10;
            int iJ = iE + (s1.j(true, i10) * i11);
            int length2 = this.f35086a.length - (i11 * this.f35095d);
            return length2 > 0 ? iJ + s1.j(true, length2) : iJ;
        }
        int i12 = 0;
        while (true) {
            v[] vVarArr = this.f35096e;
            if (i12 >= vVarArr.length) {
                return iE;
            }
            iE += vVarArr[i12].e(true);
            i12++;
        }
    }

    public x0(byte[] bArr, int i10) {
        this(bArr, null, i10);
    }

    public x0(byte[] bArr, v[] vVarArr, int i10) {
        super(bArr);
        this.f35096e = vVarArr;
        this.f35095d = i10;
    }

    public x0(v[] vVarArr) {
        this(vVarArr, 1000);
    }

    public x0(v[] vVarArr, int i10) {
        this(i(vVarArr), vVarArr, i10);
    }
}
