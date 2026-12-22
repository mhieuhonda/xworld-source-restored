package kh;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {
    public static byte[] a(i iVar, a aVar) {
        byte[] bArr = new byte[aVar.b() - 32];
        for (int i10 = 0; i10 < aVar.h(); i10++) {
            System.arraycopy(iVar.getVectorIndex(i10).polyt1Pack(), 0, bArr, i10 * a.DilithiumPolyT1PackedBytes, a.DilithiumPolyT1PackedBytes);
        }
        return bArr;
    }

    public static byte[][] b(byte[] bArr, byte[] bArr2, byte[] bArr3, i iVar, j jVar, i iVar2, a aVar) {
        byte[][] bArr4 = new byte[6][];
        bArr4[0] = bArr;
        bArr4[1] = bArr3;
        bArr4[2] = bArr2;
        bArr4[3] = new byte[aVar.i() * aVar.l()];
        for (int i10 = 0; i10 < aVar.i(); i10++) {
            jVar.getVectorIndex(i10).polyEtaPack(bArr4[3], aVar.l() * i10);
        }
        bArr4[4] = new byte[aVar.h() * aVar.l()];
        for (int i11 = 0; i11 < aVar.h(); i11++) {
            iVar2.getVectorIndex(i11).polyEtaPack(bArr4[4], aVar.l() * i11);
        }
        bArr4[5] = new byte[aVar.h() * 416];
        for (int i12 = 0; i12 < aVar.h(); i12++) {
            iVar.getVectorIndex(i12).polyt0Pack(bArr4[5], i12 * 416);
        }
        return bArr4;
    }

    public static byte[] c(byte[] bArr, j jVar, i iVar, a aVar) {
        byte[] bArr2 = new byte[aVar.a()];
        System.arraycopy(bArr, 0, bArr2, 0, aVar.d());
        int iD = aVar.d();
        for (int i10 = 0; i10 < aVar.i(); i10++) {
            System.arraycopy(jVar.getVectorIndex(i10).zPack(), 0, bArr2, (aVar.n() * i10) + iD, aVar.n());
        }
        int i11 = iD + (aVar.i() * aVar.n());
        for (int i12 = 0; i12 < aVar.k() + aVar.h(); i12++) {
            bArr2[i11 + i12] = 0;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < aVar.h(); i14++) {
            for (int i15 = 0; i15 < 256; i15++) {
                if (iVar.getVectorIndex(i14).getCoeffIndex(i15) != 0) {
                    bArr2[i13 + i11] = (byte) i15;
                    i13++;
                }
            }
            bArr2[aVar.k() + i11 + i14] = (byte) i13;
        }
        return bArr2;
    }

    public static i d(i iVar, byte[] bArr, a aVar) {
        int i10 = 0;
        while (i10 < aVar.h()) {
            h vectorIndex = iVar.getVectorIndex(i10);
            int i11 = i10 * a.DilithiumPolyT1PackedBytes;
            i10++;
            vectorIndex.polyt1Unpack(org.bouncycastle.util.a.copyOfRange(bArr, i11, (i10 * a.DilithiumPolyT1PackedBytes) + 32));
        }
        return iVar;
    }

    public static void e(i iVar, j jVar, i iVar2, byte[] bArr, byte[] bArr2, byte[] bArr3, a aVar) {
        for (int i10 = 0; i10 < aVar.i(); i10++) {
            jVar.getVectorIndex(i10).polyEtaUnpack(bArr2, aVar.l() * i10);
        }
        for (int i11 = 0; i11 < aVar.h(); i11++) {
            iVar2.getVectorIndex(i11).polyEtaUnpack(bArr3, aVar.l() * i11);
        }
        for (int i12 = 0; i12 < aVar.h(); i12++) {
            iVar.getVectorIndex(i12).polyt0Unpack(bArr, i12 * 416);
        }
    }

    public static boolean f(j jVar, i iVar, byte[] bArr, a aVar) {
        int iD = aVar.d();
        int i10 = 0;
        while (i10 < aVar.i()) {
            h vectorIndex = jVar.getVectorIndex(i10);
            int iN = (aVar.n() * i10) + iD;
            i10++;
            vectorIndex.d(org.bouncycastle.util.a.copyOfRange(bArr, iN, (aVar.n() * i10) + iD));
        }
        int i11 = iD + (aVar.i() * aVar.n());
        int i12 = 0;
        for (int i13 = 0; i13 < aVar.h(); i13++) {
            for (int i14 = 0; i14 < 256; i14++) {
                iVar.getVectorIndex(i13).setCoeffIndex(i14, 0);
            }
            if ((bArr[aVar.k() + i11 + i13] & 255) < i12 || (bArr[aVar.k() + i11 + i13] & 255) > aVar.k()) {
                return false;
            }
            for (int i15 = i12; i15 < (bArr[aVar.k() + i11 + i13] & 255); i15++) {
                if (i15 > i12) {
                    int i16 = i11 + i15;
                    if ((bArr[i16] & 255) <= (bArr[i16 - 1] & 255)) {
                        return false;
                    }
                }
                iVar.getVectorIndex(i13).setCoeffIndex(bArr[i11 + i15] & 255, 1);
            }
            i12 = bArr[aVar.k() + i11 + i13];
        }
        while (i12 < aVar.k()) {
            if ((bArr[i11 + i12] & 255) != 0) {
                return false;
            }
            i12++;
        }
        return true;
    }
}
