package org.bouncycastle.asn1;

import java.util.Date;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class n1 extends l {
    public n1(String str) {
        super(str);
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) {
        xVar.m(z10, 24, n());
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, n().length);
    }

    @Override // org.bouncycastle.asn1.l, org.bouncycastle.asn1.y
    public y f() {
        return this;
    }

    @Override // org.bouncycastle.asn1.y
    public y g() {
        return this;
    }

    public final byte[] n() {
        byte[] bArr = this.f35029a;
        if (bArr[bArr.length - 1] != 90) {
            return bArr;
        }
        if (!hasMinutes()) {
            byte[] bArr2 = this.f35029a;
            byte[] bArr3 = new byte[bArr2.length + 4];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length - 1);
            System.arraycopy(Strings.toByteArray("0000Z"), 0, bArr3, this.f35029a.length - 1, 5);
            return bArr3;
        }
        if (!hasSeconds()) {
            byte[] bArr4 = this.f35029a;
            byte[] bArr5 = new byte[bArr4.length + 2];
            System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length - 1);
            System.arraycopy(Strings.toByteArray("00Z"), 0, bArr5, this.f35029a.length - 1, 3);
            return bArr5;
        }
        if (!hasFractionalSeconds()) {
            return this.f35029a;
        }
        int length = this.f35029a.length - 2;
        while (length > 0 && this.f35029a[length] == 48) {
            length--;
        }
        byte[] bArr6 = this.f35029a;
        if (bArr6[length] == 46) {
            byte[] bArr7 = new byte[length + 1];
            System.arraycopy(bArr6, 0, bArr7, 0, length);
            bArr7[length] = 90;
            return bArr7;
        }
        byte[] bArr8 = new byte[length + 2];
        int i10 = length + 1;
        System.arraycopy(bArr6, 0, bArr8, 0, i10);
        bArr8[i10] = 90;
        return bArr8;
    }

    public n1(Date date) {
        super(date);
    }

    public n1(byte[] bArr) {
        super(bArr);
    }
}
