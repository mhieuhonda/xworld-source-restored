package jh;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.util.i;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f29731d;

    public f(int i10) {
        HashMap map = new HashMap();
        this.f29731d = map;
        if (((-65535) & i10) != 1) {
            throw new IllegalArgumentException();
        }
        this.f29728a = i10;
        int i11 = (i10 + 63) >>> 6;
        this.f29729b = i11;
        this.f29730c = i11 * 2;
        j(map, i10);
    }

    public static int i(int i10, int i11, int i12) {
        int i13 = 1;
        while (i12 >= 32) {
            i13 = (int) ((((4294967295L & ((long) (i11 * i13))) * ((long) i10)) + ((long) i13)) >>> 32);
            i12 -= 32;
        }
        if (i12 <= 0) {
            return i13;
        }
        return (int) ((((4294967295L & ((long) ((i11 * i13) & ((-1) >>> (-i12))))) * ((long) i10)) + ((long) i13)) >>> i12);
    }

    public static void j(Map map, int i10) {
        int i11;
        int i12 = i10 - 2;
        int iNumberOfLeadingZeros = 32 - i.numberOfLeadingZeros(i12);
        int iInverse32 = hh.c.inverse32(-i10);
        for (int i13 = 1; i13 < iNumberOfLeadingZeros; i13++) {
            int i14 = 1 << (i13 - 1);
            if (i14 >= 64 && !map.containsKey(i.valueOf(i14))) {
                map.put(i.valueOf(i14), i.valueOf(i(i10, iInverse32, i14)));
            }
            int i15 = 1 << i13;
            if ((i12 & i15) != 0 && (i11 = (i15 - 1) & i12) >= 64 && !map.containsKey(i.valueOf(i11))) {
                map.put(i.valueOf(i11), i.valueOf(i(i10, iInverse32, i11)));
            }
        }
    }

    public static int k(int i10, int i11, int i12) {
        int i13 = (i11 + i12) - i10;
        return i13 + (i10 & (i13 >> 31));
    }

    public static void l(long[] jArr, long j10, long j11, long[] jArr2, int i10) {
        long j12 = j10;
        jArr[1] = j11;
        for (int i11 = 2; i11 < 16; i11 += 2) {
            long j13 = jArr[i11 >>> 1] << 1;
            jArr[i11] = j13;
            jArr[i11 + 1] = j13 ^ j11;
        }
        int i12 = (int) j12;
        long j14 = jArr[i12 & 15] ^ (jArr[(i12 >>> 4) & 15] << 4);
        long j15 = 0;
        int i13 = 56;
        do {
            int i14 = (int) (j12 >>> i13);
            long j16 = jArr[i14 & 15] ^ (jArr[(i14 >>> 4) & 15] << 4);
            j14 ^= j16 << i13;
            j15 ^= j16 >>> (-i13);
            i13 -= 8;
        } while (i13 > 0);
        for (int i15 = 0; i15 < 7; i15++) {
            j12 = (j12 & (-72340172838076674L)) >>> 1;
            j15 ^= ((j11 << i15) >> 63) & j12;
        }
        jArr2[i10] = jArr2[i10] ^ j14;
        int i16 = i10 + 1;
        jArr2[i16] = jArr2[i16] ^ j15;
    }

    public void a(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i10 = 0; i10 < this.f29729b; i10++) {
            jArr3[i10] = jArr[i10] ^ jArr2[i10];
        }
    }

    public void b(long[] jArr, long[] jArr2) {
        for (int i10 = 0; i10 < this.f29729b; i10++) {
            jArr2[i10] = jArr2[i10] ^ jArr[i10];
        }
    }

    public void c(long[] jArr, long[] jArr2) {
        for (int i10 = 0; i10 < this.f29729b; i10++) {
            jArr2[i10] = jArr[i10];
        }
    }

    public long[] d() {
        return new long[this.f29729b];
    }

    public long[] e() {
        return new long[this.f29730c];
    }

    public void f(byte[] bArr, long[] jArr) {
        int i10 = this.f29728a & 63;
        n.littleEndianToLong(bArr, 0, jArr, 0, this.f29729b - 1);
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArr, (this.f29729b - 1) << 3, bArr2, 0, (i10 + 7) >>> 3);
        jArr[this.f29729b - 1] = n.littleEndianToLong(bArr2, 0);
    }

    public byte[] g(long[] jArr) {
        byte[] bArr = new byte[this.f29728a];
        bArr[0] = (byte) (jArr[0] & 1);
        int i10 = 1;
        while (true) {
            int i11 = this.f29728a;
            if (i10 >= i11) {
                return bArr;
            }
            bArr[i11 - i10] = (byte) ((jArr[i10 >>> 6] >>> (i10 & 63)) & 1);
            i10++;
        }
    }

    public void h(long[] jArr, byte[] bArr) {
        int i10 = this.f29728a & 63;
        n.longToLittleEndian(jArr, 0, this.f29729b - 1, bArr, 0);
        byte[] bArr2 = new byte[8];
        n.longToLittleEndian(jArr[this.f29729b - 1], bArr2, 0);
        System.arraycopy(bArr2, 0, bArr, (this.f29729b - 1) << 3, (i10 + 7) >>> 3);
    }

    public void implMultiplyAcc(long[] jArr, long[] jArr2, long[] jArr3) {
        int i10;
        long[] jArr4 = new long[16];
        int i11 = 0;
        for (int i12 = 0; i12 < this.f29729b; i12++) {
            l(jArr4, jArr[i12], jArr2[i12], jArr3, i12 << 1);
        }
        long j10 = jArr3[0];
        long j11 = jArr3[1];
        for (int i13 = 1; i13 < this.f29729b; i13++) {
            int i14 = i13 << 1;
            j10 ^= jArr3[i14];
            jArr3[i13] = j10 ^ j11;
            j11 ^= jArr3[i14 + 1];
        }
        long j12 = j10 ^ j11;
        while (true) {
            i10 = this.f29729b;
            if (i11 >= i10) {
                break;
            }
            jArr3[i10 + i11] = jArr3[i11] ^ j12;
            i11++;
        }
        int i15 = i10 - 1;
        for (int i16 = 1; i16 < i15 * 2; i16++) {
            int iMin = Math.min(i15, i16);
            int i17 = i16 - iMin;
            while (i17 < iMin) {
                l(jArr4, jArr[i17] ^ jArr[iMin], jArr2[i17] ^ jArr2[iMin], jArr3, i16);
                i17++;
                iMin--;
            }
        }
    }

    public final void m(long[] jArr, int i10, long[] jArr2) {
        int i11 = this.f29728a;
        int iIntValue = ((Integer) this.f29731d.get(i.valueOf(i10))).intValue();
        int iK = k(i11, iIntValue, iIntValue);
        int iK2 = k(i11, iK, iK);
        int iK3 = k(i11, iK2, iK2);
        int iK4 = i11 - iK3;
        int iK5 = k(i11, iK4, iIntValue);
        int iK6 = k(i11, iK4, iK);
        int iK7 = k(i11, iK5, iK);
        int iK8 = k(i11, iK4, iK2);
        int iK9 = k(i11, iK5, iK2);
        int iK10 = k(i11, iK6, iK2);
        int iK11 = k(i11, iK7, iK2);
        int i12 = 0;
        while (true) {
            int i13 = this.f29729b;
            if (i12 >= i13) {
                int i14 = i13 - 1;
                jArr2[i14] = jArr2[i14] & ((-1) >>> (-i11));
                return;
            }
            long j10 = 0;
            for (int i15 = 0; i15 < 64; i15 += 8) {
                iK4 = k(i11, iK4, iK3);
                iK5 = k(i11, iK5, iK3);
                iK6 = k(i11, iK6, iK3);
                iK7 = k(i11, iK7, iK3);
                iK8 = k(i11, iK8, iK3);
                iK9 = k(i11, iK9, iK3);
                iK10 = k(i11, iK10, iK3);
                iK11 = k(i11, iK11, iK3);
                j10 = j10 | (((jArr[iK4 >>> 6] >>> iK4) & 1) << i15) | (((jArr[iK5 >>> 6] >>> iK5) & 1) << (i15 + 1)) | (((jArr[iK6 >>> 6] >>> iK6) & 1) << (i15 + 2)) | (((jArr[iK7 >>> 6] >>> iK7) & 1) << (i15 + 3)) | (((jArr[iK8 >>> 6] >>> iK8) & 1) << (i15 + 4)) | (((jArr[iK9 >>> 6] >>> iK9) & 1) << (i15 + 5)) | (((jArr[iK10 >>> 6] >>> iK10) & 1) << (i15 + 6)) | (((jArr[iK11 >>> 6] >>> iK11) & 1) << (i15 + 7));
            }
            jArr2[i12] = j10;
            i12++;
        }
    }

    public final void n(long[] jArr, long[] jArr2) {
        hh.b.expand64To128(jArr, 0, this.f29729b, jArr2, 0);
    }

    public void o(long[] jArr, long[] jArr2) {
        long[] jArrD = d();
        long[] jArrD2 = d();
        long[] jArrD3 = d();
        c(jArr, jArrD);
        c(jArr, jArrD3);
        int i10 = this.f29728a - 2;
        int iNumberOfLeadingZeros = 32 - i.numberOfLeadingZeros(i10);
        for (int i11 = 1; i11 < iNumberOfLeadingZeros; i11++) {
            s(jArrD, 1 << (i11 - 1), jArrD2);
            p(jArrD, jArrD2, jArrD);
            int i12 = 1 << i11;
            if ((i10 & i12) != 0) {
                s(jArrD, (i12 - 1) & i10, jArrD2);
                p(jArrD3, jArrD2, jArrD3);
            }
        }
        r(jArrD3, jArr2);
    }

    public void p(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrE = e();
        implMultiplyAcc(jArr, jArr2, jArrE);
        q(jArrE, jArr3);
    }

    public void q(long[] jArr, long[] jArr2) {
        int i10 = 64 - (this.f29728a & 63);
        int i11 = this.f29729b;
        hh.n.shiftUpBits64(i11, jArr, i11, i10, jArr[i11 - 1], jArr2, 0);
        b(jArr, jArr2);
        int i12 = this.f29729b - 1;
        jArr2[i12] = jArr2[i12] & ((-1) >>> i10);
    }

    public void r(long[] jArr, long[] jArr2) {
        long[] jArrE = e();
        n(jArr, jArrE);
        q(jArrE, jArr2);
    }

    public void s(long[] jArr, int i10, long[] jArr2) {
        if (i10 >= 64) {
            m(jArr, i10, jArr2);
            return;
        }
        long[] jArrE = e();
        n(jArr, jArrE);
        while (true) {
            q(jArrE, jArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                n(jArr2, jArrE);
            }
        }
    }
}
