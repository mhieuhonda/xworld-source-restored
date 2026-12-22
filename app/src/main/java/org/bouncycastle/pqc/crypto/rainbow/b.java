package org.bouncycastle.pqc.crypto.rainbow;

import androidx.collection.j0;
import java.lang.reflect.Array;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static final int MASK = 255;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[][] f35990a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 256, 256);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f35991b = new byte[256];

    static {
        long j10;
        int i10 = 1;
        long j11 = 72340172838076673L;
        while (true) {
            j10 = 506097522914230528L;
            if (i10 > 255) {
                break;
            }
            for (int i11 = 0; i11 < 256; i11 += 8) {
                n.longToLittleEndian(e(j11, j10), f35990a[i10], i11);
                j10 += 578721382704613384L;
            }
            j11 += j0.BitmaskLsb;
            i10++;
        }
        for (int i12 = 0; i12 < 256; i12 += 8) {
            n.longToLittleEndian(d(j10), f35991b, i12);
            j10 += 578721382704613384L;
        }
    }

    public static long a(long j10) {
        long j11 = 3689348814741910323L & j10;
        long j12 = j10 & (-3689348814741910324L);
        long j13 = (j11 << 2) ^ j12;
        long j14 = j12 >>> 2;
        return j14 ^ g(j13 ^ j14);
    }

    public static short addElem(short s10, short s11) {
        return (short) (s10 ^ s11);
    }

    public static long addElem_64(long j10, long j11) {
        return j10 ^ j11;
    }

    public static long b(long j10, long j11) {
        long jH = h(j10, j11);
        long j12 = 3689348814741910323L & jH;
        return (h(((j10 ^ (j10 << 2)) & (-3689348814741910324L)) ^ ((jH & (-3689348814741910324L)) >>> 2), ((j11 ^ (j11 << 2)) & (-3689348814741910324L)) ^ 2459565876494606882L) ^ (j12 << 2)) ^ j12;
    }

    public static long c(long j10) {
        long jI = i(j10);
        return jI ^ (g((-3689348814741910324L) & jI) >>> 2);
    }

    public static long d(long j10) {
        long jF = f(j10);
        long jF2 = f(jF);
        long jE = e(e(jF2, jF), f(jF2));
        return e(jF, f(e(f(f(f(jE))), jE)));
    }

    public static long e(long j10, long j11) {
        long jB = b(j10, j11);
        long j12 = 1085102592571150095L & jB;
        return (b(((j10 ^ (j10 << 4)) & (-1085102592571150096L)) ^ ((jB & (-1085102592571150096L)) >>> 4), ((j11 ^ (j11 << 4)) & (-1085102592571150096L)) ^ 578721382704613384L) ^ (j12 << 4)) ^ j12;
    }

    public static long f(long j10) {
        long jC = c(j10);
        return jC ^ (a((-1085102592571150096L) & jC) >>> 4);
    }

    public static long g(long j10) {
        long j11 = 6148914691236517205L & j10;
        long j12 = j10 & (-6148914691236517206L);
        return (j12 >>> 1) ^ ((j11 << 1) ^ j12);
    }

    public static long h(long j10, long j11) {
        long j12 = (((j10 << 1) & j11) ^ ((j11 << 1) & j10)) & (-6148914691236517206L);
        long j13 = j10 & j11;
        return ((j13 & (-6148914691236517206L)) >>> 1) ^ (j13 ^ j12);
    }

    public static long i(long j10) {
        return j10 ^ (((-6148914691236517206L) & j10) >>> 1);
    }

    public static short invElem(short s10) {
        return (short) (f35991b[s10] & 255);
    }

    public static long invElem_64(long j10) {
        return d(j10);
    }

    public static short multElem(short s10, short s11) {
        return (short) (f35990a[s10][s11] & 255);
    }

    public static long multElem_64(long j10, long j11) {
        return e(j10, j11);
    }
}
