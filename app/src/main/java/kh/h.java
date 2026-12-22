package kh;

import com.google.common.base.Ascii;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30152a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f30154c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f30156e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30155d = 256;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f30153b = new int[256];

    public h(a aVar) {
        this.f30154c = aVar;
        n nVarGetSymmetric = aVar.GetSymmetric();
        this.f30156e = nVarGetSymmetric;
        int i10 = nVarGetSymmetric.f30170a;
        this.f30152a = (i10 + 767) / i10;
    }

    public static int a(h hVar, int i10, int i11, byte[] bArr, int i12, int i13) {
        int i14 = 0;
        int i15 = 0;
        while (i14 < i11 && i15 < i12) {
            byte b10 = bArr[i15];
            int i16 = b10 & Ascii.SI;
            i15++;
            int i17 = (b10 & 255) >> 4;
            if (i13 == 2) {
                if (i16 < 15) {
                    hVar.setCoeffIndex(i10 + i14, 2 - (i16 - (((i16 * MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR) >> 10) * 5)));
                    i14++;
                }
                if (i17 < 15 && i14 < i11) {
                    hVar.setCoeffIndex(i10 + i14, 2 - (i17 - (((i17 * MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR) >> 10) * 5)));
                    i14++;
                }
            } else if (i13 == 4) {
                if (i16 < 9) {
                    hVar.setCoeffIndex(i10 + i14, 4 - i16);
                    i14++;
                }
                if (i17 < 9 && i14 < i11) {
                    hVar.setCoeffIndex(i10 + i14, 4 - i17);
                    i14++;
                }
            }
        }
        return i14;
    }

    public static int b(h hVar, int i10, int i11, byte[] bArr, int i12) {
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11 && i14 + 3 <= i12) {
            int i15 = i14 + 2;
            int i16 = ((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255);
            i14 += 3;
            int i17 = (i16 | ((bArr[i15] & 255) << 16)) & 8388607;
            if (i17 < 8380417) {
                hVar.setCoeffIndex(i10 + i13, i17);
                i13++;
            }
        }
        return i13;
    }

    public void addPoly(h hVar) {
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            setCoeffIndex(i10, getCoeffIndex(i10) + hVar.getCoeffIndex(i10));
        }
    }

    public final void c(byte[] bArr) {
        int i10 = 0;
        if (this.f30154c.f() != 131072) {
            if (this.f30154c.f() != 524288) {
                throw new RuntimeException("Wrong Dilithiumn Gamma1!");
            }
            while (i10 < this.f30155d / 2) {
                int i11 = i10 * 2;
                int i12 = i10 * 5;
                int i13 = i12 + 2;
                setCoeffIndex(i11, ((bArr[i12] & 255) | ((bArr[i12 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16)) & 1048575);
                int i14 = i11 + 1;
                setCoeffIndex(i14, (((bArr[i12 + 4] & 255) << 12) | ((bArr[i13] & 255) >> 4) | ((bArr[i12 + 3] & 255) << 4)) & 1048575);
                setCoeffIndex(i11, this.f30154c.f() - getCoeffIndex(i11));
                setCoeffIndex(i14, this.f30154c.f() - getCoeffIndex(i14));
                i10++;
            }
            return;
        }
        while (i10 < this.f30155d / 4) {
            int i15 = i10 * 4;
            int i16 = i10 * 9;
            int i17 = i16 + 2;
            setCoeffIndex(i15, ((bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i17] & 255) << 16)) & 262143);
            int i18 = i15 + 1;
            int i19 = i16 + 4;
            setCoeffIndex(i18, (((bArr[i17] & 255) >> 2) | ((bArr[i16 + 3] & 255) << 6) | ((bArr[i19] & 255) << 14)) & 262143);
            int i20 = i15 + 2;
            int i21 = i16 + 6;
            setCoeffIndex(i20, (((bArr[i19] & 255) >> 4) | ((bArr[i16 + 5] & 255) << 4) | ((bArr[i21] & 255) << 12)) & 262143);
            int i22 = i15 + 3;
            setCoeffIndex(i22, (((bArr[i16 + 8] & 255) << 10) | ((bArr[i21] & 255) >> 6) | ((bArr[i16 + 7] & 255) << 2)) & 262143);
            setCoeffIndex(i15, this.f30154c.f() - getCoeffIndex(i15));
            setCoeffIndex(i18, this.f30154c.f() - getCoeffIndex(i18));
            setCoeffIndex(i20, this.f30154c.f() - getCoeffIndex(i20));
            setCoeffIndex(i22, this.f30154c.f() - getCoeffIndex(i22));
            i10++;
        }
    }

    public void challenge(byte[] bArr) {
        int i10;
        int i11;
        int i12;
        int i13;
        byte[] bArr2 = new byte[this.f30156e.f30171b];
        org.bouncycastle.crypto.digests.m mVar = new org.bouncycastle.crypto.digests.m(256);
        mVar.update(bArr, 0, 32);
        mVar.doOutput(bArr2, 0, this.f30156e.f30171b);
        long j10 = 0;
        int i14 = 0;
        while (true) {
            i10 = 8;
            if (i14 >= 8) {
                break;
            }
            j10 |= ((long) (bArr2[i14] & 255)) << (i14 * 8);
            i14++;
        }
        int i15 = 0;
        while (true) {
            i11 = this.f30155d;
            if (i15 >= i11) {
                break;
            }
            setCoeffIndex(i15, 0);
            i15++;
        }
        int iO = i11 - this.f30154c.o();
        while (iO < this.f30155d) {
            while (true) {
                int i16 = this.f30156e.f30171b;
                if (i10 >= i16) {
                    mVar.doOutput(bArr2, 0, i16);
                    i10 = 0;
                }
                i12 = i10 + 1;
                i13 = bArr2[i10] & 255;
                if (i13 <= iO) {
                    break;
                } else {
                    i10 = i12;
                }
            }
            setCoeffIndex(iO, getCoeffIndex(i13));
            setCoeffIndex(i13, (int) (1 - ((j10 & 1) * 2)));
            j10 >>= 1;
            iO++;
            i10 = i12;
        }
    }

    public boolean checkNorm(int i10) {
        if (i10 > 1047552) {
            return true;
        }
        for (int i11 = 0; i11 < this.f30155d; i11++) {
            if (getCoeffIndex(i11) - ((getCoeffIndex(i11) >> 31) & (getCoeffIndex(i11) * 2)) >= i10) {
                return true;
            }
        }
        return false;
    }

    public void conditionalAddQ() {
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            setCoeffIndex(i10, l.a(getCoeffIndex(i10)));
        }
    }

    public void d(byte[] bArr) {
        int i10 = 0;
        if (this.f30154c.f() != 131072) {
            if (this.f30154c.f() != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            while (i10 < this.f30155d / 2) {
                int i11 = i10 * 2;
                int i12 = i10 * 5;
                int i13 = i12 + 2;
                setCoeffIndex(i11, ((bArr[i12] & 255) | ((bArr[i12 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16)) & 1048575);
                int i14 = i11 + 1;
                setCoeffIndex(i14, (((bArr[i12 + 4] & 255) << 12) | ((bArr[i13] & 255) >>> 4) | ((bArr[i12 + 3] & 255) << 4)) & 1048575);
                setCoeffIndex(i11, this.f30154c.f() - getCoeffIndex(i11));
                setCoeffIndex(i14, this.f30154c.f() - getCoeffIndex(i14));
                i10++;
            }
            return;
        }
        while (i10 < this.f30155d / 4) {
            int i15 = i10 * 4;
            int i16 = i10 * 9;
            int i17 = i16 + 2;
            setCoeffIndex(i15, ((bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i17] & 255) << 16)) & 262143);
            int i18 = i15 + 1;
            int i19 = i16 + 4;
            setCoeffIndex(i18, (((bArr[i17] & 255) >>> 2) | ((bArr[i16 + 3] & 255) << 6) | ((bArr[i19] & 255) << 14)) & 262143);
            int i20 = i15 + 2;
            int i21 = i16 + 6;
            setCoeffIndex(i20, (((bArr[i19] & 255) >>> 4) | ((bArr[i16 + 5] & 255) << 4) | ((bArr[i21] & 255) << 12)) & 262143);
            int i22 = i15 + 3;
            setCoeffIndex(i22, (((bArr[i16 + 8] & 255) << 10) | ((bArr[i21] & 255) >>> 6) | ((bArr[i16 + 7] & 255) << 2)) & 262143);
            setCoeffIndex(i15, this.f30154c.f() - getCoeffIndex(i15));
            setCoeffIndex(i18, this.f30154c.f() - getCoeffIndex(i18));
            setCoeffIndex(i20, this.f30154c.f() - getCoeffIndex(i20));
            setCoeffIndex(i22, this.f30154c.f() - getCoeffIndex(i22));
            i10++;
        }
    }

    public void decompose(h hVar) {
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            int[] iArrDecompose = m.decompose(getCoeffIndex(i10), this.f30154c.g());
            setCoeffIndex(i10, iArrDecompose[1]);
            hVar.setCoeffIndex(i10, iArrDecompose[0]);
        }
    }

    public int getCoeffIndex(int i10) {
        return this.f30153b[i10];
    }

    public int[] getCoeffs() {
        return this.f30153b;
    }

    public void invNttToMont() {
        setCoeffs(f.a(getCoeffs()));
    }

    public void pointwiseAccountMontgomery(j jVar, j jVar2) {
        h hVar = new h(this.f30154c);
        pointwiseMontgomery(jVar.getVectorIndex(0), jVar2.getVectorIndex(0));
        for (int i10 = 1; i10 < this.f30154c.i(); i10++) {
            hVar.pointwiseMontgomery(jVar.getVectorIndex(i10), jVar2.getVectorIndex(i10));
            addPoly(hVar);
        }
    }

    public void pointwiseMontgomery(h hVar, h hVar2) {
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            setCoeffIndex(i10, l.b(((long) hVar.getCoeffIndex(i10)) * ((long) hVar2.getCoeffIndex(i10))));
        }
    }

    public byte[] polyEtaPack(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[8];
        if (this.f30154c.e() == 2) {
            for (int i11 = 0; i11 < this.f30155d / 8; i11++) {
                int i12 = i11 * 8;
                bArr2[0] = (byte) (this.f30154c.e() - getCoeffIndex(i12));
                bArr2[1] = (byte) (this.f30154c.e() - getCoeffIndex(i12 + 1));
                bArr2[2] = (byte) (this.f30154c.e() - getCoeffIndex(i12 + 2));
                bArr2[3] = (byte) (this.f30154c.e() - getCoeffIndex(i12 + 3));
                bArr2[4] = (byte) (this.f30154c.e() - getCoeffIndex(i12 + 4));
                bArr2[5] = (byte) (this.f30154c.e() - getCoeffIndex(i12 + 5));
                bArr2[6] = (byte) (this.f30154c.e() - getCoeffIndex(i12 + 6));
                bArr2[7] = (byte) (this.f30154c.e() - getCoeffIndex(i12 + 7));
                int i13 = i10 + (i11 * 3);
                bArr[i13] = (byte) (bArr2[0] | (bArr2[1] << 3) | (bArr2[2] << 6));
                bArr[i13 + 1] = (byte) ((bArr2[3] << 1) | (bArr2[2] >> 2) | (bArr2[4] << 4) | (bArr2[5] << 7));
                bArr[i13 + 2] = (byte) ((bArr2[5] >> 1) | (bArr2[6] << 2) | (bArr2[7] << 5));
            }
        } else {
            if (this.f30154c.e() != 4) {
                throw new RuntimeException("Eta needs to be 2 or 4!");
            }
            for (int i14 = 0; i14 < this.f30155d / 2; i14++) {
                int i15 = i14 * 2;
                bArr2[0] = (byte) (this.f30154c.e() - getCoeffIndex(i15));
                byte bE = (byte) (this.f30154c.e() - getCoeffIndex(i15 + 1));
                bArr2[1] = bE;
                bArr[i10 + i14] = (byte) ((bE << 4) | bArr2[0]);
            }
        }
        return bArr;
    }

    public void polyEtaUnpack(byte[] bArr, int i10) {
        int iE = this.f30154c.e();
        int i11 = 0;
        if (this.f30154c.e() != 2) {
            if (this.f30154c.e() == 4) {
                while (i11 < this.f30155d / 2) {
                    int i12 = i11 * 2;
                    int i13 = i10 + i11;
                    setCoeffIndex(i12, bArr[i13] & Ascii.SI);
                    int i14 = i12 + 1;
                    setCoeffIndex(i14, (bArr[i13] & 255) >> 4);
                    setCoeffIndex(i12, iE - getCoeffIndex(i12));
                    setCoeffIndex(i14, iE - getCoeffIndex(i14));
                    i11++;
                }
                return;
            }
            return;
        }
        while (i11 < this.f30155d / 8) {
            int i15 = (i11 * 3) + i10;
            int i16 = i11 * 8;
            setCoeffIndex(i16, bArr[i15] & 7);
            int i17 = i16 + 1;
            setCoeffIndex(i17, ((bArr[i15] & 255) >> 3) & 7);
            int i18 = i16 + 2;
            int i19 = i15 + 1;
            setCoeffIndex(i18, ((bArr[i15] & 255) >> 6) | (((bArr[i19] & 255) << 2) & 7));
            int i20 = i16 + 3;
            setCoeffIndex(i20, ((bArr[i19] & 255) >> 1) & 7);
            int i21 = i16 + 4;
            setCoeffIndex(i21, ((bArr[i19] & 255) >> 4) & 7);
            int i22 = i16 + 5;
            int i23 = i15 + 2;
            setCoeffIndex(i22, ((bArr[i19] & 255) >> 7) | (((bArr[i23] & 255) << 1) & 7));
            int i24 = i16 + 6;
            setCoeffIndex(i24, ((bArr[i23] & 255) >> 2) & 7);
            int i25 = i16 + 7;
            setCoeffIndex(i25, ((bArr[i23] & 255) >> 5) & 7);
            setCoeffIndex(i16, iE - getCoeffIndex(i16));
            setCoeffIndex(i17, iE - getCoeffIndex(i17));
            setCoeffIndex(i18, iE - getCoeffIndex(i18));
            setCoeffIndex(i20, iE - getCoeffIndex(i20));
            setCoeffIndex(i21, iE - getCoeffIndex(i21));
            setCoeffIndex(i22, iE - getCoeffIndex(i22));
            setCoeffIndex(i24, iE - getCoeffIndex(i24));
            setCoeffIndex(i25, iE - getCoeffIndex(i25));
            i11++;
        }
    }

    public int polyMakeHint(h hVar, h hVar2) {
        int coeffIndex = 0;
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            setCoeffIndex(i10, m.makeHint(hVar.getCoeffIndex(i10), hVar2.getCoeffIndex(i10), this.f30154c));
            coeffIndex += getCoeffIndex(i10);
        }
        return coeffIndex;
    }

    public void polyNtt() {
        setCoeffs(f.b(this.f30153b));
    }

    public void polyUseHint(h hVar, h hVar2) {
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            setCoeffIndex(i10, m.useHint(hVar.getCoeffIndex(i10), hVar2.getCoeffIndex(i10), this.f30154c.g()));
        }
    }

    public byte[] polyt0Pack(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < this.f30155d / 8; i11++) {
            int i12 = i11 * 8;
            int[] iArr = {4096 - getCoeffIndex(i12), 4096 - getCoeffIndex(i12 + 1), 4096 - getCoeffIndex(i12 + 2), 4096 - getCoeffIndex(i12 + 3), 4096 - getCoeffIndex(i12 + 4), 4096 - getCoeffIndex(i12 + 5), 4096 - getCoeffIndex(i12 + 6), 4096 - getCoeffIndex(i12 + 7)};
            int i13 = (i11 * 13) + i10;
            int i14 = iArr[0];
            bArr[i13] = (byte) i14;
            int i15 = i13 + 1;
            byte b10 = (byte) (i14 >> 8);
            bArr[i15] = b10;
            int i16 = iArr[1];
            bArr[i15] = (byte) (b10 | ((byte) (i16 << 5)));
            bArr[i13 + 2] = (byte) (i16 >> 3);
            int i17 = i13 + 3;
            byte b11 = (byte) (i16 >> 11);
            bArr[i17] = b11;
            int i18 = iArr[2];
            bArr[i17] = (byte) (b11 | ((byte) (i18 << 2)));
            int i19 = i13 + 4;
            byte b12 = (byte) (i18 >> 6);
            bArr[i19] = b12;
            int i20 = iArr[3];
            bArr[i19] = (byte) (b12 | ((byte) (i20 << 7)));
            bArr[i13 + 5] = (byte) (i20 >> 1);
            int i21 = i13 + 6;
            byte b13 = (byte) (i20 >> 9);
            bArr[i21] = b13;
            int i22 = iArr[4];
            bArr[i21] = (byte) (b13 | ((byte) (i22 << 4)));
            bArr[i13 + 7] = (byte) (i22 >> 4);
            int i23 = i13 + 8;
            byte b14 = (byte) (i22 >> 12);
            bArr[i23] = b14;
            int i24 = iArr[5];
            bArr[i23] = (byte) (b14 | ((byte) (i24 << 1)));
            int i25 = i13 + 9;
            byte b15 = (byte) (i24 >> 7);
            bArr[i25] = b15;
            int i26 = iArr[6];
            bArr[i25] = (byte) (b15 | ((byte) (i26 << 6)));
            bArr[i13 + 10] = (byte) (i26 >> 2);
            int i27 = i13 + 11;
            byte b16 = (byte) (i26 >> 10);
            bArr[i27] = b16;
            int i28 = iArr[7];
            bArr[i27] = (byte) (((byte) (i28 << 3)) | b16);
            bArr[i13 + 12] = (byte) (i28 >> 5);
        }
        return bArr;
    }

    public void polyt0Unpack(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < this.f30155d / 8; i11++) {
            int i12 = (i11 * 13) + i10;
            int i13 = i11 * 8;
            int i14 = i12 + 1;
            setCoeffIndex(i13, ((bArr[i12] & 255) | ((bArr[i14] & 255) << 8)) & 8191);
            int i15 = i13 + 1;
            int i16 = i12 + 3;
            setCoeffIndex(i15, (((bArr[i14] & 255) >> 5) | ((bArr[i12 + 2] & 255) << 3) | ((bArr[i16] & 255) << 11)) & 8191);
            int i17 = i13 + 2;
            int i18 = i12 + 4;
            setCoeffIndex(i17, (((bArr[i16] & 255) >> 2) | ((bArr[i18] & 255) << 6)) & 8191);
            int i19 = i13 + 3;
            int i20 = i12 + 6;
            setCoeffIndex(i19, (((bArr[i18] & 255) >> 7) | ((bArr[i12 + 5] & 255) << 1) | ((bArr[i20] & 255) << 9)) & 8191);
            int i21 = i13 + 4;
            int i22 = i12 + 8;
            setCoeffIndex(i21, (((bArr[i20] & 255) >> 4) | ((bArr[i12 + 7] & 255) << 4) | ((bArr[i22] & 255) << 12)) & 8191);
            int i23 = i13 + 5;
            int i24 = i12 + 9;
            setCoeffIndex(i23, (((bArr[i22] & 255) >> 1) | ((bArr[i24] & 255) << 7)) & 8191);
            int i25 = i13 + 6;
            int i26 = i12 + 11;
            setCoeffIndex(i25, (((bArr[i24] & 255) >> 6) | ((bArr[i12 + 10] & 255) << 2) | ((bArr[i26] & 255) << 10)) & 8191);
            int i27 = i13 + 7;
            setCoeffIndex(i27, (((bArr[i12 + 12] & 255) << 5) | ((bArr[i26] & 255) >> 3)) & 8191);
            setCoeffIndex(i13, 4096 - getCoeffIndex(i13));
            setCoeffIndex(i15, 4096 - getCoeffIndex(i15));
            setCoeffIndex(i17, 4096 - getCoeffIndex(i17));
            setCoeffIndex(i19, 4096 - getCoeffIndex(i19));
            setCoeffIndex(i21, 4096 - getCoeffIndex(i21));
            setCoeffIndex(i23, 4096 - getCoeffIndex(i23));
            setCoeffIndex(i25, 4096 - getCoeffIndex(i25));
            setCoeffIndex(i27, 4096 - getCoeffIndex(i27));
        }
    }

    public byte[] polyt1Pack() {
        byte[] bArr = new byte[a.DilithiumPolyT1PackedBytes];
        for (int i10 = 0; i10 < this.f30155d / 4; i10++) {
            int i11 = i10 * 5;
            int[] iArr = this.f30153b;
            int i12 = i10 * 4;
            int i13 = iArr[i12];
            bArr[i11] = (byte) i13;
            int i14 = iArr[i12 + 1];
            bArr[i11 + 1] = (byte) ((i13 >> 8) | (i14 << 2));
            int i15 = i14 >> 6;
            int i16 = iArr[i12 + 2];
            bArr[i11 + 2] = (byte) (i15 | (i16 << 4));
            int i17 = iArr[i12 + 3];
            bArr[i11 + 3] = (byte) ((i17 << 6) | (i16 >> 4));
            bArr[i11 + 4] = (byte) (i17 >> 2);
        }
        return bArr;
    }

    public void polyt1Unpack(byte[] bArr) {
        for (int i10 = 0; i10 < this.f30155d / 4; i10++) {
            int i11 = i10 * 4;
            int i12 = i10 * 5;
            int i13 = i12 + 1;
            setCoeffIndex(i11, ((bArr[i12] & 255) | ((bArr[i13] & 255) << 8)) & 1023);
            int i14 = i12 + 2;
            setCoeffIndex(i11 + 1, (((bArr[i13] & 255) >> 2) | ((bArr[i14] & 255) << 6)) & 1023);
            int i15 = (bArr[i14] & 255) >> 4;
            int i16 = i12 + 3;
            setCoeffIndex(i11 + 2, (i15 | ((bArr[i16] & 255) << 4)) & 1023);
            setCoeffIndex(i11 + 3, (((bArr[i12 + 4] & 255) << 2) | ((bArr[i16] & 255) >> 6)) & 1023);
        }
    }

    public void power2Round(h hVar) {
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            int[] iArrPower2Round = m.power2Round(getCoeffIndex(i10));
            setCoeffIndex(i10, iArrPower2Round[0]);
            hVar.setCoeffIndex(i10, iArrPower2Round[1]);
        }
    }

    public void reduce() {
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            setCoeffIndex(i10, l.c(getCoeffIndex(i10)));
        }
    }

    public void setCoeffIndex(int i10, int i11) {
        this.f30153b[i10] = i11;
    }

    public void setCoeffs(int[] iArr) {
        this.f30153b = iArr;
    }

    public void shiftLeft() {
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            setCoeffIndex(i10, getCoeffIndex(i10) << 13);
        }
    }

    public void subtract(h hVar) {
        for (int i10 = 0; i10 < this.f30155d; i10++) {
            setCoeffIndex(i10, getCoeffIndex(i10) - hVar.getCoeffIndex(i10));
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        int i10 = 0;
        while (true) {
            int[] iArr = this.f30153b;
            if (i10 >= iArr.length) {
                stringBuffer.append("]");
                return stringBuffer.toString();
            }
            stringBuffer.append(iArr[i10]);
            if (i10 != this.f30153b.length - 1) {
                stringBuffer.append(", ");
            }
            i10++;
        }
    }

    public void uniformBlocks(byte[] bArr, short s10) {
        int i10 = this.f30152a;
        n nVar = this.f30156e;
        int i11 = i10 * nVar.f30170a;
        byte[] bArr2 = new byte[i11 + 2];
        nVar.a(bArr, s10);
        this.f30156e.b(bArr2, 0, i11);
        int iB = b(this, 0, this.f30155d, bArr2, i11);
        while (iB < this.f30155d) {
            int i12 = i11 % 3;
            for (int i13 = 0; i13 < i12; i13++) {
                bArr2[i13] = bArr2[(i11 - i12) + i13];
            }
            n nVar2 = this.f30156e;
            nVar2.b(bArr2, i12, nVar2.f30170a);
            i11 = this.f30156e.f30170a + i12;
            iB += b(this, iB, this.f30155d - iB, bArr2, i11);
        }
    }

    public void uniformEta(byte[] bArr, short s10) {
        int i10;
        int i11;
        int iE = this.f30154c.e();
        if (this.f30154c.e() == 2) {
            i10 = this.f30156e.f30171b;
            i11 = i10 + 135;
        } else {
            if (this.f30154c.e() != 4) {
                throw new RuntimeException("Wrong Dilithium Eta!");
            }
            i10 = this.f30156e.f30171b;
            i11 = i10 + 226;
        }
        int i12 = i11 / i10;
        n nVar = this.f30156e;
        int i13 = i12 * nVar.f30171b;
        byte[] bArr2 = new byte[i13];
        nVar.c(bArr, s10);
        this.f30156e.d(bArr2, 0, i13);
        h hVar = this;
        int iA = a(hVar, 0, this.f30155d, bArr2, i13, iE);
        while (iA < 256) {
            n nVar2 = hVar.f30156e;
            nVar2.d(bArr2, 0, nVar2.f30171b);
            iA += a(hVar, iA, hVar.f30155d - iA, bArr2, hVar.f30156e.f30171b, iE);
            hVar = this;
        }
    }

    public void uniformGamma1(byte[] bArr, short s10) {
        int iP = this.f30154c.p();
        n nVar = this.f30156e;
        byte[] bArr2 = new byte[iP * nVar.f30171b];
        nVar.c(bArr, s10);
        this.f30156e.d(bArr2, 0, this.f30154c.p() * this.f30156e.f30171b);
        c(bArr2);
    }

    public byte[] w1Pack() {
        byte[] bArr = new byte[this.f30154c.m()];
        int i10 = 0;
        if (this.f30154c.g() == 95232) {
            while (i10 < this.f30155d / 4) {
                int i11 = i10 * 3;
                int i12 = i10 * 4;
                int i13 = i12 + 1;
                bArr[i11] = (byte) (((byte) getCoeffIndex(i12)) | (getCoeffIndex(i13) << 6));
                int i14 = i12 + 2;
                bArr[i11 + 1] = (byte) (((byte) (getCoeffIndex(i13) >> 2)) | (getCoeffIndex(i14) << 4));
                bArr[i11 + 2] = (byte) ((getCoeffIndex(i12 + 3) << 2) | ((byte) (getCoeffIndex(i14) >> 4)));
                i10++;
            }
        } else if (this.f30154c.g() == 261888) {
            while (i10 < this.f30155d / 2) {
                int i15 = i10 * 2;
                bArr[i10] = (byte) ((getCoeffIndex(i15 + 1) << 4) | getCoeffIndex(i15));
                i10++;
            }
        }
        return bArr;
    }

    public byte[] zPack() {
        byte[] bArr = new byte[this.f30154c.n()];
        int[] iArr = new int[4];
        if (this.f30154c.f() == 131072) {
            for (int i10 = 0; i10 < this.f30155d / 4; i10++) {
                int i11 = i10 * 4;
                iArr[0] = this.f30154c.f() - getCoeffIndex(i11);
                iArr[1] = this.f30154c.f() - getCoeffIndex(i11 + 1);
                iArr[2] = this.f30154c.f() - getCoeffIndex(i11 + 2);
                int iF = this.f30154c.f() - getCoeffIndex(i11 + 3);
                iArr[3] = iF;
                int i12 = i10 * 9;
                int i13 = iArr[0];
                bArr[i12] = (byte) i13;
                bArr[i12 + 1] = (byte) (i13 >> 8);
                int i14 = iArr[1];
                bArr[i12 + 2] = (byte) (((byte) (i13 >> 16)) | (i14 << 2));
                bArr[i12 + 3] = (byte) (i14 >> 6);
                byte b10 = (byte) (i14 >> 14);
                int i15 = iArr[2];
                bArr[i12 + 4] = (byte) (b10 | (i15 << 4));
                bArr[i12 + 5] = (byte) (i15 >> 4);
                bArr[i12 + 6] = (byte) (((byte) (i15 >> 12)) | (iF << 6));
                bArr[i12 + 7] = (byte) (iF >> 2);
                bArr[i12 + 8] = (byte) (iF >> 10);
            }
        } else {
            if (this.f30154c.f() != 524288) {
                throw new RuntimeException("Wrong Dilithium Gamma1!");
            }
            for (int i16 = 0; i16 < this.f30155d / 2; i16++) {
                int i17 = i16 * 2;
                iArr[0] = this.f30154c.f() - getCoeffIndex(i17);
                int iF2 = this.f30154c.f() - getCoeffIndex(i17 + 1);
                iArr[1] = iF2;
                int i18 = i16 * 5;
                int i19 = iArr[0];
                bArr[i18] = (byte) i19;
                bArr[i18 + 1] = (byte) (i19 >> 8);
                bArr[i18 + 2] = (byte) (((byte) (i19 >> 16)) | (iF2 << 4));
                bArr[i18 + 3] = (byte) (iF2 >> 4);
                bArr[i18 + 4] = (byte) (iF2 >> 12);
            }
        }
        return bArr;
    }
}
