package tl;

import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static int a(int i10) {
        int i11 = 0;
        while ((i10 & 1) == 0) {
            i10 >>>= 1;
            i11++;
        }
        return i11;
    }

    public static void add(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int length = iArr.length;
        if (m.add(length, iArr2, iArr3, iArr4) != 0) {
            m.subFrom(length, iArr, iArr4);
        }
    }

    public static void b(int[] iArr, int i10, int[] iArr2, int[] iArr3) {
        if (i10 < 0) {
            m.add(iArr.length, iArr2, iArr, iArr3);
        } else {
            System.arraycopy(iArr2, 0, iArr3, 0, iArr.length);
        }
    }

    public static int c(int[] iArr, int[] iArr2, int i10, int[] iArr3, int i11) {
        int i12;
        int length = iArr.length;
        int i13 = 0;
        while (true) {
            i12 = iArr2[0];
            if (i12 != 0) {
                break;
            }
            m.shiftDownWord(i10, iArr2, 0);
            i13 += 32;
        }
        int iA = a(i12);
        if (iA > 0) {
            m.shiftDownBits(i10, iArr2, iA, 0);
            i13 += iA;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            if ((iArr3[0] & 1) != 0) {
                i11 += i11 < 0 ? m.addTo(length, iArr, iArr3) : m.subFrom(length, iArr, iArr3);
            }
            m.shiftDownBit(length, iArr3, i11);
        }
        return i11;
    }

    public static int inverse32(int i10) {
        int i11 = (2 - (i10 * i10)) * i10;
        int i12 = i11 * (2 - (i10 * i11));
        int i13 = i12 * (2 - (i10 * i12));
        return i13 * (2 - (i10 * i13));
    }

    public static void invert(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        if (m.isZero(length, iArr2)) {
            throw new IllegalArgumentException("'x' cannot be 0");
        }
        int iC = 0;
        if (m.isOne(length, iArr2)) {
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            return;
        }
        int[] iArrCopy = m.copy(length, iArr2);
        int[] iArrCreate = m.create(length);
        iArrCreate[0] = 1;
        int iC2 = (1 & iArrCopy[0]) == 0 ? c(iArr, iArrCopy, length, iArrCreate, 0) : 0;
        if (m.isOne(length, iArrCopy)) {
            b(iArr, iC2, iArrCreate, iArr3);
            return;
        }
        int[] iArrCopy2 = m.copy(length, iArr);
        int[] iArrCreate2 = m.create(length);
        int i10 = length;
        while (true) {
            int i11 = i10 - 1;
            if (iArrCopy[i11] == 0 && iArrCopy2[i11] == 0) {
                i10--;
            } else if (m.gte(i10, iArrCopy, iArrCopy2)) {
                m.subFrom(i10, iArrCopy2, iArrCopy);
                iC2 = c(iArr, iArrCopy, i10, iArrCreate, iC2 + (m.subFrom(length, iArrCreate2, iArrCreate) - iC));
                if (m.isOne(i10, iArrCopy)) {
                    b(iArr, iC2, iArrCreate, iArr3);
                    return;
                }
            } else {
                m.subFrom(i10, iArrCopy, iArrCopy2);
                iC = c(iArr, iArrCopy2, i10, iArrCreate2, iC + (m.subFrom(length, iArrCreate, iArrCreate2) - iC2));
                if (m.isOne(i10, iArrCopy2)) {
                    b(iArr, iC, iArrCreate2, iArr3);
                    return;
                }
            }
        }
    }

    public static int[] random(int[] iArr) {
        int length = iArr.length;
        Random random = new Random();
        int[] iArrCreate = m.create(length);
        int i10 = length - 1;
        int i11 = iArr[i10];
        int i12 = i11 | (i11 >>> 1);
        int i13 = i12 | (i12 >>> 2);
        int i14 = i13 | (i13 >>> 4);
        int i15 = i14 | (i14 >>> 8);
        int i16 = i15 | (i15 >>> 16);
        do {
            for (int i17 = 0; i17 != length; i17++) {
                iArrCreate[i17] = random.nextInt();
            }
            iArrCreate[i10] = iArrCreate[i10] & i16;
        } while (m.gte(length, iArrCreate, iArr));
        return iArrCreate;
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int length = iArr.length;
        if (m.sub(length, iArr2, iArr3, iArr4) != 0) {
            m.addTo(length, iArr, iArr4);
        }
    }
}
