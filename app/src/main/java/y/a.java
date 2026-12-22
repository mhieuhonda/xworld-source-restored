package y;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final long f47784Suddo;
    public final /* synthetic */ b Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public long f47785Sudif;

    public a(b bVar, long j10) {
        this.Sudfor = bVar;
        this.f47784Suddo = j10;
    }

    @Override // y.d
    public final int Suddo(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        if (i11 == 0) {
            return 0;
        }
        int iMin = (int) Math.min(this.f47784Suddo - this.f47785Sudif, i11);
        while (i12 < iMin) {
            int i13 = 1;
            if (this.Sudfor.Sudfor.bitsCached() > 0) {
                byte bSuddo = (byte) b.Suddo(this.Sudfor.Sudfor, 8);
                int i14 = i10 + i12;
                f fVar = this.Sudfor.Sudnew;
                byte[] bArr2 = fVar.f47793Suddo;
                int i15 = fVar.f47794Sudif;
                bArr2[i15] = bSuddo;
                int i16 = 65535 & (i15 + 1);
                if (!fVar.Sudfor && i16 < i15) {
                    fVar.Sudfor = true;
                }
                fVar.f47794Sudif = i16;
                bArr[i14] = bSuddo;
            } else {
                int i17 = i10 + i12;
                int i18 = this.Sudfor.Sudint.read(bArr, i17, iMin - i12);
                if (i18 == -1) {
                    throw new EOFException("Truncated Deflate64 Stream");
                }
                f fVar2 = this.Sudfor.Sudnew;
                for (int i19 = i17; i19 < i17 + i18; i19++) {
                    byte b10 = bArr[i19];
                    byte[] bArr3 = fVar2.f47793Suddo;
                    int i20 = fVar2.f47794Sudif;
                    bArr3[i20] = b10;
                    int i21 = (i20 + 1) & 65535;
                    if (!fVar2.Sudfor && i21 < i20) {
                        fVar2.Sudfor = true;
                    }
                    fVar2.f47794Sudif = i21;
                }
                i13 = i18;
            }
            this.f47785Sudif += (long) i13;
            i12 += i13;
        }
        return iMin;
    }

    @Override // y.d
    public final int Sudfor() {
        return this.f47785Sudif < this.f47784Suddo ? 2 : 1;
    }

    @Override // y.d
    public final boolean Sudif() {
        return this.f47785Sudif < this.f47784Suddo;
    }

    @Override // y.d
    public final int Suddo() {
        return (int) Math.min(this.f47784Suddo - this.f47785Sudif, this.Sudfor.Sudfor.bitsAvailable() / 8);
    }
}
