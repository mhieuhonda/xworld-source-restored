package lh;

import org.apache.commons.sudcompress.archivers.zip.UnixStat;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public final int KyberGenerateMatrixNBlocks;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f32950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f32958i;

    public c(b bVar) {
        this.f32950a = bVar;
        this.f32951b = bVar.getKyberK();
        this.f32952c = bVar.getKyberEta1();
        this.f32953d = bVar.getKyberPublicKeyBytes();
        this.f32954e = bVar.getKyberPolyVecBytes();
        this.f32955f = bVar.getKyberIndCpaBytes();
        this.f32956g = bVar.getKyberPolyVecCompressedBytes();
        this.f32957h = bVar.getKyberPolyCompressedBytes();
        l symmetric = bVar.getSymmetric();
        this.f32958i = symmetric;
        int i10 = symmetric.f32981a;
        this.KyberGenerateMatrixNBlocks = (i10 + 472) / i10;
    }

    public static int c(i iVar, int i10, int i11, byte[] bArr, int i12) {
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            int i15 = i14 + 3;
            if (i15 > i12) {
                break;
            }
            short s10 = (short) (bArr[i14] & 255);
            byte b10 = bArr[i14 + 1];
            short s11 = (short) ((s10 | (((short) (b10 & 255)) << 8)) & UnixStat.PERM_MASK);
            short s12 = (short) (((((short) (bArr[i14 + 2] & 255)) << 4) | (((short) (b10 & 255)) >> 4)) & UnixStat.PERM_MASK);
            if (s11 < 3329) {
                iVar.setCoeffIndex(i10 + i13, s11);
                i13++;
            }
            if (i13 < i11 && s12 < 3329) {
                iVar.setCoeffIndex(i10 + i13, s12);
                i13++;
            }
            i14 = i15;
        }
        return i13;
    }

    public byte[][] a() {
        j jVar = new j(this.f32950a);
        j jVar2 = new j(this.f32950a);
        j jVar3 = new j(this.f32950a);
        byte[] bArr = new byte[32];
        this.f32950a.getRandomBytes(bArr);
        byte[] bArr2 = new byte[64];
        this.f32958i.a(bArr2, bArr);
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = new byte[32];
        System.arraycopy(bArr2, 0, bArr3, 0, 32);
        System.arraycopy(bArr2, 32, bArr4, 0, 32);
        j[] jVarArr = new j[this.f32951b];
        for (int i10 = 0; i10 < this.f32951b; i10++) {
            jVarArr[i10] = new j(this.f32950a);
        }
        generateMatrix(jVarArr, bArr3, false);
        byte b10 = 0;
        for (int i11 = 0; i11 < this.f32951b; i11++) {
            jVar.getVectorIndex(i11).getEta1Noise(bArr4, b10);
            b10 = (byte) (b10 + 1);
        }
        for (int i12 = 0; i12 < this.f32951b; i12++) {
            jVar3.getVectorIndex(i12).getEta1Noise(bArr4, b10);
            b10 = (byte) (b10 + 1);
        }
        jVar.polyVecNtt();
        jVar3.polyVecNtt();
        for (int i13 = 0; i13 < this.f32951b; i13++) {
            j.pointwiseAccountMontgomery(jVar2.getVectorIndex(i13), jVarArr[i13], jVar, this.f32950a);
            jVar2.getVectorIndex(i13).convertToMont();
        }
        jVar2.addPoly(jVar3);
        jVar2.reducePoly();
        return new byte[][]{packPublicKey(jVar2, bArr3), packSecretKey(jVar)};
    }

    public final byte[] b(j jVar, i iVar) {
        byte[] bArr = new byte[this.f32955f];
        System.arraycopy(jVar.compressPolyVec(), 0, bArr, 0, this.f32956g);
        System.arraycopy(iVar.compressPoly(), 0, bArr, this.f32956g, this.f32957h);
        return bArr;
    }

    public final void d(j jVar, i iVar, byte[] bArr) {
        jVar.decompressPolyVec(org.bouncycastle.util.a.copyOfRange(bArr, 0, this.f32950a.getKyberPolyVecCompressedBytes()));
        iVar.decompressPoly(org.bouncycastle.util.a.copyOfRange(bArr, this.f32950a.getKyberPolyVecCompressedBytes(), bArr.length));
    }

    public byte[] decrypt(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[b.getKyberIndCpaMsgBytes()];
        j jVar = new j(this.f32950a);
        j jVar2 = new j(this.f32950a);
        i iVar = new i(this.f32950a);
        i iVar2 = new i(this.f32950a);
        d(jVar, iVar, bArr);
        unpackSecretKey(jVar2, bArr2);
        jVar.polyVecNtt();
        j.pointwiseAccountMontgomery(iVar2, jVar2, jVar, this.f32950a);
        iVar2.polyInverseNttToMont();
        iVar2.polySubtract(iVar);
        iVar2.reduce();
        return iVar2.toMsg();
    }

    public byte[] encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        j jVar = new j(this.f32950a);
        j jVar2 = new j(this.f32950a);
        j jVar3 = new j(this.f32950a);
        j jVar4 = new j(this.f32950a);
        j[] jVarArr = new j[this.f32950a.getKyberK()];
        i iVar = new i(this.f32950a);
        i iVar2 = new i(this.f32950a);
        i iVar3 = new i(this.f32950a);
        byte[] bArrUnpackPublicKey = unpackPublicKey(jVar2, bArr2);
        iVar3.fromMsg(bArr);
        for (int i10 = 0; i10 < this.f32951b; i10++) {
            jVarArr[i10] = new j(this.f32950a);
        }
        generateMatrix(jVarArr, bArrUnpackPublicKey, true);
        byte b10 = 0;
        for (int i11 = 0; i11 < this.f32951b; i11++) {
            jVar.getVectorIndex(i11).getEta1Noise(bArr3, b10);
            b10 = (byte) (b10 + 1);
        }
        for (int i12 = 0; i12 < this.f32951b; i12++) {
            jVar3.getVectorIndex(i12).getEta2Noise(bArr3, b10);
            b10 = (byte) (b10 + 1);
        }
        iVar.getEta2Noise(bArr3, b10);
        jVar.polyVecNtt();
        for (int i13 = 0; i13 < this.f32951b; i13++) {
            j.pointwiseAccountMontgomery(jVar4.getVectorIndex(i13), jVarArr[i13], jVar, this.f32950a);
        }
        j.pointwiseAccountMontgomery(iVar2, jVar2, jVar, this.f32950a);
        jVar4.polyVecInverseNttToMont();
        iVar2.polyInverseNttToMont();
        jVar4.addPoly(jVar3);
        iVar2.addCoeffs(iVar);
        iVar2.addCoeffs(iVar3);
        jVar4.reducePoly();
        iVar2.reduce();
        return b(jVar4, iVar2);
    }

    public void generateMatrix(j[] jVarArr, byte[] bArr, boolean z10) {
        byte b10;
        byte b11;
        byte[] bArr2 = new byte[(this.KyberGenerateMatrixNBlocks * this.f32958i.f32981a) + 2];
        for (int i10 = 0; i10 < this.f32951b; i10++) {
            for (int i11 = 0; i11 < this.f32951b; i11++) {
                l lVar = this.f32958i;
                if (z10) {
                    b10 = (byte) i10;
                    b11 = (byte) i11;
                } else {
                    b10 = (byte) i11;
                    b11 = (byte) i10;
                }
                lVar.d(bArr, b10, b11);
                l lVar2 = this.f32958i;
                lVar2.e(bArr2, 0, lVar2.f32981a * this.KyberGenerateMatrixNBlocks);
                int i12 = this.KyberGenerateMatrixNBlocks * this.f32958i.f32981a;
                int iC = c(jVarArr[i10].getVectorIndex(i11), 0, 256, bArr2, i12);
                while (iC < 256) {
                    int i13 = i12 % 3;
                    for (int i14 = 0; i14 < i13; i14++) {
                        bArr2[i14] = bArr2[(i12 - i13) + i14];
                    }
                    l lVar3 = this.f32958i;
                    lVar3.e(bArr2, i13, lVar3.f32981a * 2);
                    i12 = this.f32958i.f32981a + i13;
                    iC += c(jVarArr[i10].getVectorIndex(i11), iC, 256 - iC, bArr2, i12);
                }
            }
        }
    }

    public byte[] packPublicKey(j jVar, byte[] bArr) {
        byte[] bArr2 = new byte[this.f32953d];
        System.arraycopy(jVar.toBytes(), 0, bArr2, 0, this.f32954e);
        System.arraycopy(bArr, 0, bArr2, this.f32954e, 32);
        return bArr2;
    }

    public byte[] packSecretKey(j jVar) {
        return jVar.toBytes();
    }

    public byte[] unpackPublicKey(j jVar, byte[] bArr) {
        byte[] bArr2 = new byte[32];
        jVar.fromBytes(bArr);
        System.arraycopy(bArr, this.f32954e, bArr2, 0, 32);
        return bArr2;
    }

    public void unpackSecretKey(j jVar, byte[] bArr) {
        jVar.fromBytes(bArr);
    }
}
