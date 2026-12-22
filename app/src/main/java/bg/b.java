package bg;

import eg.j0;
import eg.l0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.m;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.o;

/* JADX INFO: loaded from: classes7.dex */
public class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cg.a f16195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f16197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f16198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16199e;

    public b(o oVar) {
        this.f16195a = new cg.a(oVar);
        this.f16196b = oVar.getDigestSize();
    }

    public final void a() {
        int i10 = this.f16199e;
        int i11 = this.f16196b;
        int i12 = (i10 / i11) + 1;
        if (i12 >= 256) {
            throw new DataLengthException("HKDF cannot generate more than 255 blocks of HashLen size");
        }
        if (i10 != 0) {
            this.f16195a.update(this.f16198d, 0, i11);
        }
        cg.a aVar = this.f16195a;
        byte[] bArr = this.f16197c;
        aVar.update(bArr, 0, bArr.length);
        this.f16195a.update((byte) i12);
        this.f16195a.doFinal(this.f16198d, 0);
    }

    public byte[] extractPRK(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            this.f16195a.init(new l0(new byte[this.f16196b]));
        } else {
            this.f16195a.init(new l0(bArr));
        }
        this.f16195a.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[this.f16196b];
        this.f16195a.doFinal(bArr3, 0);
        return bArr3;
    }

    @Override // org.bouncycastle.crypto.m
    public int generateBytes(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        int i12 = this.f16199e;
        int i13 = i12 + i11;
        int i14 = this.f16196b;
        if (i13 > i14 * 255) {
            throw new DataLengthException("HKDF may only be used for 255 * HashLen bytes of output");
        }
        if (i12 % i14 == 0) {
            a();
        }
        int i15 = this.f16199e;
        int i16 = this.f16196b;
        int i17 = i15 % i16;
        int iMin = Math.min(i16 - (i15 % i16), i11);
        System.arraycopy(this.f16198d, i17, bArr, i10, iMin);
        this.f16199e += iMin;
        int i18 = i11 - iMin;
        while (true) {
            i10 += iMin;
            if (i18 <= 0) {
                return i11;
            }
            a();
            iMin = Math.min(this.f16196b, i18);
            System.arraycopy(this.f16198d, 0, bArr, i10, iMin);
            this.f16199e += iMin;
            i18 -= iMin;
        }
    }

    public o getDigest() {
        return this.f16195a.getUnderlyingDigest();
    }

    @Override // org.bouncycastle.crypto.m
    public void init(n nVar) {
        cg.a aVar;
        l0 l0Var;
        if (!(nVar instanceof j0)) {
            throw new IllegalArgumentException("HKDF parameters required for HKDFBytesGenerator");
        }
        j0 j0Var = (j0) nVar;
        if (j0Var.skipExtract()) {
            aVar = this.f16195a;
            l0Var = new l0(j0Var.getIKM());
        } else {
            aVar = this.f16195a;
            l0Var = new l0(extractPRK(j0Var.getSalt(), j0Var.getIKM()));
        }
        aVar.init(l0Var);
        this.f16197c = j0Var.getInfo();
        this.f16199e = 0;
        this.f16198d = new byte[this.f16196b];
    }
}
