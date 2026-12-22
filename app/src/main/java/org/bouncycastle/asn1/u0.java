package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class u0 extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b[] f35082e;

    public u0(byte b10, int i10) {
        super(b10, i10);
        this.f35082e = null;
        this.f35081d = 1000;
    }

    public static byte[] i(b[] bVarArr) {
        int length = bVarArr.length;
        if (length == 0) {
            return new byte[]{0};
        }
        if (length == 1) {
            return bVarArr[0].f34966a;
        }
        int i10 = length - 1;
        int length2 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            byte[] bArr = bVarArr[i11].f34966a;
            if (bArr[0] != 0) {
                throw new IllegalArgumentException("only the last nested bitstring can have padding");
            }
            length2 += bArr.length - 1;
        }
        byte[] bArr2 = bVarArr[i10].f34966a;
        byte b10 = bArr2[0];
        byte[] bArr3 = new byte[length2 + bArr2.length];
        bArr3[0] = b10;
        int i12 = 1;
        for (b bVar : bVarArr) {
            byte[] bArr4 = bVar.f34966a;
            int length3 = bArr4.length - 1;
            System.arraycopy(bArr4, 1, bArr3, i12, length3);
            i12 += length3;
        }
        return bArr3;
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) throws IOException {
        x xVar2;
        if (!d()) {
            byte[] bArr = this.f34966a;
            f2.j(xVar, z10, bArr, 0, bArr.length);
            return;
        }
        xVar.q(z10, 35);
        xVar.g(128);
        b[] bVarArr = this.f35082e;
        if (bVarArr == null) {
            byte[] bArr2 = this.f34966a;
            if (bArr2.length >= 2) {
                byte b10 = bArr2[0];
                int length = bArr2.length;
                int i10 = length - 1;
                int i11 = this.f35081d - 1;
                while (i10 > i11) {
                    x xVar3 = xVar;
                    f2.i(xVar3, true, (byte) 0, this.f34966a, length - i10, i11);
                    i10 -= i11;
                    xVar = xVar3;
                }
                xVar2 = xVar;
                f2.i(xVar2, true, b10, this.f34966a, length - i10, i10);
            }
            xVar2.g(0);
            xVar2.g(0);
        }
        xVar.t(bVarArr);
        xVar2 = xVar;
        xVar2.g(0);
        xVar2.g(0);
    }

    @Override // org.bouncycastle.asn1.y
    public boolean d() {
        return this.f35082e != null || this.f34966a.length > this.f35081d;
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        if (!d()) {
            return f2.k(z10, this.f34966a.length);
        }
        int iE = z10 ? 4 : 3;
        if (this.f35082e == null) {
            byte[] bArr = this.f34966a;
            if (bArr.length < 2) {
                return iE;
            }
            int length = bArr.length - 2;
            int i10 = this.f35081d;
            int i11 = length / (i10 - 1);
            return iE + (f2.k(true, i10) * i11) + f2.k(true, this.f34966a.length - (i11 * (this.f35081d - 1)));
        }
        int i12 = 0;
        while (true) {
            b[] bVarArr = this.f35082e;
            if (i12 >= bVarArr.length) {
                return iE;
            }
            iE += bVarArr[i12].e(true);
            i12++;
        }
    }

    public u0(f fVar) throws IOException {
        this(fVar.toASN1Primitive().getEncoded("DER"), 0);
    }

    public u0(byte[] bArr) {
        this(bArr, 0);
    }

    public u0(byte[] bArr, int i10) {
        this(bArr, i10, 1000);
    }

    public u0(byte[] bArr, int i10, int i11) {
        super(bArr, i10);
        this.f35082e = null;
        this.f35081d = i11;
    }

    public u0(b[] bVarArr) {
        this(bVarArr, 1000);
    }

    public u0(b[] bVarArr, int i10) {
        super(i(bVarArr), false);
        this.f35082e = bVarArr;
        this.f35081d = i10;
    }
}
