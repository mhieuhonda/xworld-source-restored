package bg;

import eg.m0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.m;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.o;

/* JADX INFO: loaded from: classes7.dex */
public class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f16200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f16201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16202c;

    public c(o oVar) {
        this.f16200a = oVar;
        this.f16202c = oVar.getDigestSize();
    }

    public final void a(int i10, byte[] bArr) {
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) i10;
    }

    @Override // org.bouncycastle.crypto.m
    public int generateBytes(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        int i12;
        if (bArr.length - i11 < i10) {
            throw new OutputLengthException("output buffer too small");
        }
        byte[] bArr2 = new byte[this.f16202c];
        byte[] bArr3 = new byte[4];
        this.f16200a.reset();
        if (i11 > this.f16202c) {
            i12 = 0;
            do {
                a(i12, bArr3);
                o oVar = this.f16200a;
                byte[] bArr4 = this.f16201b;
                oVar.update(bArr4, 0, bArr4.length);
                this.f16200a.update(bArr3, 0, 4);
                this.f16200a.doFinal(bArr2, 0);
                int i13 = this.f16202c;
                System.arraycopy(bArr2, 0, bArr, (i12 * i13) + i10, i13);
                i12++;
            } while (i12 < i11 / this.f16202c);
        } else {
            i12 = 0;
        }
        if (this.f16202c * i12 < i11) {
            a(i12, bArr3);
            o oVar2 = this.f16200a;
            byte[] bArr5 = this.f16201b;
            oVar2.update(bArr5, 0, bArr5.length);
            this.f16200a.update(bArr3, 0, 4);
            this.f16200a.doFinal(bArr2, 0);
            int i14 = this.f16202c;
            System.arraycopy(bArr2, 0, bArr, i10 + (i12 * i14), i11 - (i12 * i14));
        }
        return i11;
    }

    public o getDigest() {
        return this.f16200a;
    }

    @Override // org.bouncycastle.crypto.m
    public void init(n nVar) {
        if (!(nVar instanceof m0)) {
            throw new IllegalArgumentException("MGF parameters required for MGF1Generator");
        }
        this.f16201b = ((m0) nVar).getSeed();
    }
}
