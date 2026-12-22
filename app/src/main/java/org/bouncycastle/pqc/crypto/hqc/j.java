package org.bouncycastle.pqc.crypto.hqc;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f35904a = new int[4];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f35905b = new int[16];
    }

    public static int a(int i10) {
        return -(i10 & 1);
    }

    public static void b(a aVar, int i10) {
        int iA = ((((a(i10 >> 7) ^ (a(i10) & (-1431655766))) ^ (a(i10 >> 1) & (-858993460))) ^ (a(i10 >> 2) & (-252645136))) ^ (a(i10 >> 3) & (-16711936))) ^ (a(i10 >> 4) & y4.a.CATEGORY_MASK);
        aVar.f35904a[0] = iA;
        int i11 = i10 >> 5;
        int iA2 = iA ^ a(i11);
        aVar.f35904a[1] = iA2;
        int iA3 = a(i10 >> 6) ^ iA2;
        aVar.f35904a[3] = iA3;
        aVar.f35904a[2] = iA3 ^ a(i11);
    }

    public static void c(int[] iArr, a[] aVarArr, int i10, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            for (int i13 = 0; i13 < 32; i13++) {
                iArr[(i12 * 32) + i13] = (aVarArr[i10].f35904a[i12] >> i13) & 1;
            }
        }
        for (int i14 = 1; i14 < i11; i14++) {
            for (int i15 = 0; i15 < 4; i15++) {
                for (int i16 = 0; i16 < 32; i16++) {
                    int i17 = (i15 * 32) + i16;
                    iArr[i17] = iArr[i17] + ((aVarArr[i14 + i10].f35904a[i15] >> i16) & 1);
                }
            }
        }
    }

    public static int d(int[] iArr) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 128; i13++) {
            int i14 = iArr[i13];
            int i15 = i14 > 0 ? -1 : 0;
            int i16 = ((~i15) & (-i14)) | (i15 & i14);
            if (i16 > i12) {
                i10 = i14;
            }
            if (i16 > i12) {
                i11 = i13;
            }
            if (i16 > i12) {
                i12 = i16;
            }
        }
        return i11 | ((i10 > 0 ? 1 : 0) * 128);
    }

    public static void decode(byte[] bArr, long[] jArr, int i10, int i11) {
        byte[] bArrClone = org.bouncycastle.util.a.clone(bArr);
        int length = jArr.length / 2;
        a[] aVarArr = new a[length];
        int[] iArr = new int[jArr.length * 2];
        l.e(iArr, jArr);
        for (int i12 = 0; i12 < length; i12++) {
            aVarArr[i12] = new a();
            for (int i13 = 0; i13 < 4; i13++) {
                aVarArr[i12].f35904a[i13] = iArr[(i12 * 4) + i13];
            }
        }
        int[] iArr2 = new int[128];
        for (int i14 = 0; i14 < i10; i14++) {
            c(iArr2, aVarArr, i14 * i11, i11);
            int[] iArr3 = new int[128];
            e(iArr2, iArr3);
            iArr3[0] = iArr3[0] - (i11 * 64);
            bArrClone[i14] = (byte) d(iArr3);
        }
        int[] iArr4 = new int[length * 4];
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int[] iArr5 = aVarArr[i16].f35904a;
            System.arraycopy(iArr5, 0, iArr4, i15, iArr5.length);
            i15 += 4;
        }
        l.c(jArr, iArr4);
        System.arraycopy(bArrClone, 0, bArr, 0, bArr.length);
    }

    public static void e(int[] iArr, int[] iArr2) {
        int[] iArrClone = org.bouncycastle.util.a.clone(iArr);
        int[] iArrClone2 = org.bouncycastle.util.a.clone(iArr2);
        int i10 = 0;
        while (i10 < 7) {
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = i11 * 2;
                int i13 = i12 + 1;
                iArrClone2[i11] = iArrClone[i12] + iArrClone[i13];
                iArrClone2[i11 + 64] = iArrClone[i12] - iArrClone[i13];
            }
            i10++;
            int[] iArr3 = iArrClone;
            iArrClone = iArrClone2;
            iArrClone2 = iArr3;
        }
        System.arraycopy(iArrClone2, 0, iArr, 0, iArr.length);
        System.arraycopy(iArrClone, 0, iArr2, 0, iArr2.length);
    }

    public static void encode(long[] jArr, byte[] bArr, int i10, int i11) {
        byte[] bArrClone = org.bouncycastle.util.a.clone(bArr);
        int i12 = i10 * i11;
        a[] aVarArr = new a[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            aVarArr[i13] = new a();
        }
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = i14 * i11;
            b(aVarArr[i15], bArrClone[i14]);
            for (int i16 = 1; i16 < i11; i16++) {
                aVarArr[i15 + i16] = aVarArr[i15];
            }
        }
        int[] iArr = new int[i12 * 4];
        int i17 = 0;
        for (int i18 = 0; i18 < i12; i18++) {
            int[] iArr2 = aVarArr[i18].f35904a;
            System.arraycopy(iArr2, 0, iArr, i17, iArr2.length);
            i17 += 4;
        }
        l.c(jArr, iArr);
    }
}
