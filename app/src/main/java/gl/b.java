package gl;

import il.c0;
import il.f0;
import org.spongycastle.crypto.h;
import org.spongycastle.crypto.l;
import org.spongycastle.crypto.o;
import org.spongycastle.crypto.p;

/* JADX INFO: loaded from: classes7.dex */
public class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f25345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25346b;

    public b() {
        this(org.spongycastle.crypto.util.a.createSHA1());
    }

    public final void a(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11) {
        if (i10 == 0) {
            throw new IllegalArgumentException("iteration count must be at least 1.");
        }
        if (bArr != null) {
            this.f25345a.update(bArr, 0, bArr.length);
        }
        this.f25345a.update(bArr2, 0, bArr2.length);
        this.f25345a.doFinal(this.f25346b, 0);
        byte[] bArr4 = this.f25346b;
        System.arraycopy(bArr4, 0, bArr3, i11, bArr4.length);
        for (int i12 = 1; i12 < i10; i12++) {
            o oVar = this.f25345a;
            byte[] bArr5 = this.f25346b;
            oVar.update(bArr5, 0, bArr5.length);
            this.f25345a.doFinal(this.f25346b, 0);
            int i13 = 0;
            while (true) {
                byte[] bArr6 = this.f25346b;
                if (i13 != bArr6.length) {
                    int i14 = i11 + i13;
                    bArr3[i14] = (byte) (bArr6[i13] ^ bArr3[i14]);
                    i13++;
                }
            }
        }
    }

    public final byte[] b(int i10) {
        int i11;
        int macSize = this.f25345a.getMacSize();
        int i12 = ((i10 + macSize) - 1) / macSize;
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[i12 * macSize];
        this.f25345a.init(new c0(this.password));
        int i13 = 0;
        for (int i14 = 1; i14 <= i12; i14++) {
            while (true) {
                byte b10 = (byte) (bArr[i11] + 1);
                bArr[i11] = b10;
                i11 = b10 == 0 ? i11 - 1 : 3;
            }
            a(this.salt, this.iterationCount, bArr, bArr2, i13);
            i13 += macSize;
        }
        return bArr2;
    }

    @Override // org.spongycastle.crypto.p
    public h generateDerivedMacParameters(int i10) {
        return generateDerivedParameters(i10);
    }

    @Override // org.spongycastle.crypto.p
    public h generateDerivedParameters(int i10) {
        int i11 = i10 / 8;
        return new c0(org.spongycastle.util.a.copyOfRange(b(i11), 0, i11), 0, i11);
    }

    public b(l lVar) {
        hl.a aVar = new hl.a(lVar);
        this.f25345a = aVar;
        this.f25346b = new byte[aVar.getMacSize()];
    }

    @Override // org.spongycastle.crypto.p
    public h generateDerivedParameters(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        byte[] bArrB = b(i12 + i13);
        return new f0(new c0(bArrB, 0, i12), bArrB, i12, i13);
    }
}
