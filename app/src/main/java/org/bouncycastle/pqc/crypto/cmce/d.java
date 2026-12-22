package org.bouncycastle.pqc.crypto.cmce;

import androidx.collection.j0;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import kotlin.jvm.internal.LongCompanionObject;
import org.bouncycastle.crypto.digests.m;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f35830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f35831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f35832m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f35833n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f35834o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f35835p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f35836q;

    public d(int i10, int i11, int i12, int[] iArr, boolean z10, int i13) {
        c bVar;
        this.f35836q = z10;
        this.f35820a = i11;
        this.f35821b = i12;
        this.f35822c = i10;
        this.f35830k = iArr;
        this.f35831l = i13;
        this.f35823d = i12 * 2;
        this.f35824e = (1 << (i10 - 4)) * ((i10 * 2) - 1);
        int i14 = i12 * i10;
        this.f35825f = i14;
        int i15 = i11 - i14;
        this.f35826g = i15;
        this.f35827h = (i15 + 7) / 8;
        this.f35828i = (i14 + 7) / 8;
        this.f35829j = (1 << i10) - 1;
        if (i10 == 12) {
            this.f35832m = new i();
            bVar = new a(this.f35820a, this.f35821b, this.f35822c);
        } else {
            this.f35832m = new j();
            bVar = new b(this.f35820a, this.f35821b, this.f35822c);
        }
        this.f35833n = bVar;
        this.f35834o = this.f35821b % 8 != 0;
        this.f35835p = (1 << this.f35822c) > this.f35820a;
    }

    public static void b(byte[] bArr, long j10, long j11, short[] sArr, int i10, long j12, long j13, int[] iArr) {
        long j14;
        int i11;
        int i12;
        int i13;
        char c10;
        long j15;
        long j16;
        long j17;
        long j18 = j13;
        long j19 = 1;
        long j20 = 7;
        char c11 = 3;
        if (j12 == 1) {
            int i14 = (int) (j10 >> 3);
            bArr[i14] = (byte) ((l(iArr, i10) << ((int) (j10 & 7))) ^ bArr[i14]);
            return;
        }
        if (sArr != null) {
            long j21 = 0;
            while (j21 < j18) {
                int i15 = (int) j21;
                long j22 = j19;
                iArr[i15] = sArr[(int) (j21 ^ j22)] | ((sArr[i15] ^ 1) << 16);
                j21 += j22;
                j19 = j22;
            }
            j14 = j19;
        } else {
            j14 = 1;
            long j23 = 0;
            while (j23 < j18) {
                long j24 = i10;
                iArr[(int) j23] = ((l(iArr, (int) (j24 + j23)) ^ 1) << 16) | l(iArr, (int) (j24 + (j23 ^ 1)));
                j23++;
                j20 = j20;
            }
        }
        long j25 = j20;
        int i16 = (int) j18;
        t(iArr, 0, i16);
        long j26 = 0;
        while (true) {
            i11 = 65535;
            if (j26 >= j18) {
                break;
            }
            int i17 = (int) j26;
            int i18 = 65535 & iArr[i17];
            if (j26 >= i18) {
                i17 = i18;
            }
            iArr[(int) (j18 + j26)] = i17 | (i18 << 16);
            j26 += j14;
        }
        for (long j27 = 0; j27 < j18; j27 += j14) {
            int i19 = (int) j27;
            iArr[i19] = (int) (((long) (iArr[i19] << 16)) | j27);
        }
        t(iArr, 0, i16);
        long j28 = 0;
        while (j28 < j18) {
            int i20 = (int) j28;
            iArr[i20] = (iArr[i20] << 16) + (iArr[(int) (j18 + j28)] >> 16);
            j28 += j14;
            c11 = c11;
        }
        char c12 = c11;
        t(iArr, 0, i16);
        if (j12 <= 10) {
            for (long j29 = 0; j29 < j18; j29 += j14) {
                int i21 = (int) (j18 + j29);
                iArr[i21] = ((iArr[(int) j29] & 65535) << 10) | (iArr[i21] & 1023);
            }
            long j30 = j14;
            while (j30 < j12 - j14) {
                long j31 = 0;
                while (j31 < j18) {
                    iArr[(int) j31] = (int) (((long) ((iArr[(int) (j18 + j31)] & (-1024)) << 6)) | j31);
                    j31 += j14;
                    j30 = j30;
                }
                long j32 = j30;
                t(iArr, 0, i16);
                for (long j33 = 0; j33 < j18; j33 += j14) {
                    int i22 = (int) j33;
                    iArr[i22] = (iArr[i22] << 20) | iArr[(int) (j18 + j33)];
                }
                t(iArr, 0, i16);
                for (long j34 = 0; j34 < j18; j34 += j14) {
                    int i23 = iArr[(int) j34];
                    int i24 = 1048575 & i23;
                    int i25 = (int) (j18 + j34);
                    int i26 = (i23 & 1047552) | (iArr[i25] & 1023);
                    if (i24 >= i26) {
                        i24 = i26;
                    }
                    iArr[i25] = i24;
                }
                j30 = j32 + j14;
            }
            for (long j35 = 0; j35 < j18; j35 += j14) {
                int i27 = (int) (j18 + j35);
                iArr[i27] = iArr[i27] & 1023;
            }
            i12 = 65535;
            i13 = -65536;
            c10 = c12;
            j15 = j14;
        } else {
            int i28 = y4.a.CATEGORY_MASK;
            for (long j36 = 0; j36 < j18; j36 += j14) {
                int i29 = (int) (j18 + j36);
                iArr[i29] = (iArr[(int) j36] << 16) | (iArr[i29] & 65535);
            }
            long j37 = j14;
            while (j37 < j12 - j14) {
                long j38 = 0;
                while (j38 < j18) {
                    int i30 = i28;
                    iArr[(int) j38] = (int) (((long) (iArr[(int) (j18 + j38)] & i30)) | j38);
                    j38 += j14;
                    i11 = i11;
                    i28 = i30;
                }
                int i31 = i11;
                int i32 = i28;
                t(iArr, 0, i16);
                long j39 = 0;
                while (j39 < j18) {
                    int i33 = (int) j39;
                    long j40 = j14;
                    iArr[i33] = (iArr[i33] << 16) | (iArr[(int) (j18 + j39)] & i31);
                    j39 += j40;
                    c12 = c12;
                    j14 = j40;
                }
                char c13 = c12;
                long j41 = j14;
                if (j37 < j12 - 2) {
                    for (long j42 = 0; j42 < j18; j42 += j41) {
                        int i34 = (int) (j18 + j42);
                        iArr[i34] = (iArr[(int) j42] & i32) | (iArr[i34] >> 16);
                    }
                    t(iArr, i16, (int) (j18 * 2));
                    for (long j43 = 0; j43 < j18; j43 += j41) {
                        int i35 = (int) (j18 + j43);
                        iArr[i35] = (iArr[i35] << 16) | (iArr[(int) j43] & i31);
                    }
                }
                t(iArr, 0, i16);
                for (long j44 = 0; j44 < j18; j44 += j41) {
                    int i36 = (int) (j18 + j44);
                    int i37 = iArr[i36];
                    int i38 = (i37 & i32) | (iArr[(int) j44] & i31);
                    if (i38 < i37) {
                        iArr[i36] = i38;
                    }
                }
                j37 += j41;
                i11 = i31;
                c12 = c13;
                i28 = i32;
                j14 = j41;
            }
            i12 = i11;
            i13 = i28;
            c10 = c12;
            j15 = j14;
            for (long j45 = 0; j45 < j18; j45 += j15) {
                int i39 = (int) (j18 + j45);
                iArr[i39] = iArr[i39] & i12;
            }
        }
        long j46 = 0;
        if (sArr != null) {
            while (j46 < j18) {
                int i40 = (int) j46;
                iArr[i40] = (int) (((long) (sArr[i40] << 16)) + j46);
                j46 += j15;
            }
        } else {
            while (j46 < j18) {
                iArr[(int) j46] = (int) (((long) (l(iArr, (int) (((long) i10) + j46)) << 16)) + j46);
                j46 += j15;
            }
        }
        t(iArr, 0, i16);
        long j47 = j10;
        int i41 = i12;
        long j48 = 0;
        while (true) {
            j16 = j18 / 2;
            if (j48 >= j16) {
                break;
            }
            long j49 = j48 * 2;
            long j50 = j18 + j49;
            int i42 = (int) j50;
            int i43 = i41;
            int i44 = iArr[i42] & 1;
            char c14 = c10;
            int i45 = (int) (((long) i44) + j49);
            long j51 = j47;
            int i46 = (int) (j51 >> c14);
            bArr[i46] = (byte) ((i44 << ((int) (j51 & j25))) ^ bArr[i46]);
            j47 = j51 + j11;
            iArr[i42] = (iArr[(int) j49] << 16) | i45;
            iArr[(int) (j50 + j15)] = (iArr[(int) (j49 + j15)] << 16) | (i45 ^ 1);
            j48 += j15;
            i41 = i43;
            j18 = j13;
            c10 = c14;
        }
        int i47 = i41;
        char c15 = c10;
        long j52 = j13 * 2;
        t(iArr, i16, (int) j52);
        long j53 = j12 * 2;
        long j54 = j47 + ((j53 - 3) * j11 * j16);
        long j55 = 0;
        while (true) {
            j17 = j52;
            if (j55 >= j16) {
                break;
            }
            long j56 = j55 * 2;
            long j57 = j53;
            long j58 = j13 + j56;
            int i48 = iArr[(int) j58];
            int i49 = i48 & 1;
            int i50 = (int) (((long) i49) + j56);
            int i51 = i50 ^ 1;
            int i52 = (int) (j54 >> c15);
            bArr[i52] = (byte) (bArr[i52] ^ (i49 << ((int) (j54 & j25))));
            j54 += j11;
            iArr[(int) j56] = (i48 & i47) | (i50 << 16);
            iArr[(int) (j56 + j15)] = (i51 << 16) | (iArr[(int) (j58 + j15)] & i47);
            j55 += j15;
            j52 = j17;
            j53 = j57;
        }
        t(iArr, 0, i16);
        long j59 = j54 - (((j53 - 2) * j11) * j16);
        short[] sArr2 = new short[i16 * 4];
        for (long j60 = 0; j60 < j17; j60 += j15) {
            long j61 = j60 * 2;
            int i53 = iArr[(int) j60];
            sArr2[(int) j61] = (short) i53;
            sArr2[(int) (j61 + j15)] = (short) ((i53 & i13) >> 16);
        }
        for (long j62 = 0; j62 < j16; j62 += j15) {
            long j63 = j62 * 2;
            sArr2[(int) j62] = (short) ((iArr[(int) j63] & i47) >>> 1);
            sArr2[(int) (j62 + j16)] = (short) ((iArr[(int) (j63 + j15)] & i47) >>> 1);
        }
        for (long j64 = 0; j64 < j16; j64 += j15) {
            long j65 = j64 * 2;
            iArr[(int) (j13 + (j13 / 4) + j64)] = sArr2[(int) j65] | (sArr2[(int) (j65 + j15)] << 16);
        }
        long j66 = j11 * 2;
        long j67 = j13 + (j13 / 4);
        long j68 = j12 - j15;
        b(bArr, j59, j66, null, ((int) j67) * 2, j68, j16, iArr);
        b(bArr, j59 + j11, j66, null, (int) ((j67 * 2) + j16), j68, j16, iArr);
    }

    public static void e(byte[] bArr, short[] sArr, long j10, long j11) {
        long j12 = j11;
        int[] iArr = new int[(int) (j12 * 2)];
        int i10 = (int) j12;
        short[] sArr2 = new short[i10];
        while (true) {
            short s10 = 0;
            for (int i11 = 0; i11 < (((((j10 * 2) - 1) * j12) / 2) + 7) / 8; i11++) {
                bArr[i11] = 0;
            }
            b(bArr, 0L, 1L, sArr, 0, j10, j12, iArr);
            for (int i12 = 0; i12 < j11; i12++) {
                sArr2[i12] = (short) i12;
            }
            int i13 = 0;
            for (int i14 = 0; i14 < j10; i14++) {
                m(sArr2, bArr, i13, i14, i10);
                i13 = (int) (((long) i13) + (j11 >> 4));
            }
            for (int i15 = (int) (j10 - 2); i15 >= 0; i15--) {
                m(sArr2, bArr, i13, i15, i10);
                i13 = (int) (((long) i13) + (j11 >> 4));
            }
            int i16 = 0;
            while (i16 < j11) {
                short s11 = (short) (s10 | (sArr[i16] ^ sArr2[i16]));
                i16++;
                s10 = s11;
            }
            if (s10 == 0) {
                return;
            } else {
                j12 = j11;
            }
        }
    }

    public static int f(long j10) {
        long j11 = ~j10;
        long j12 = j0.BitmaskLsb;
        long j13 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            j12 &= j11 >>> i10;
            j13 += j12;
        }
        long j14 = 578721382704613384L & j13;
        long j15 = j14 | (j14 >>> 1);
        long j16 = j15 | (j15 >>> 2);
        long j17 = j13 >>> 8;
        long j18 = j13 + (j17 & j16);
        for (int i11 = 2; i11 < 8; i11++) {
            j16 &= j16 >>> 8;
            j17 >>>= 8;
            j18 += j17 & j16;
        }
        return ((int) j18) & 255;
    }

    public static short l(int[] iArr, int i10) {
        int i11 = i10 / 2;
        return (short) (i10 % 2 == 0 ? iArr[i11] : (iArr[i11] & y4.a.CATEGORY_MASK) >> 16);
    }

    public static void m(short[] sArr, byte[] bArr, int i10, int i11, int i12) {
        int i13 = 1 << i11;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15 += i13 * 2) {
            for (int i16 = 0; i16 < i13; i16++) {
                int i17 = i15 + i16;
                short s10 = sArr[i17];
                int i18 = i17 + i13;
                int i19 = (sArr[i18] ^ s10) & (-((bArr[(i14 >> 3) + i10] >> (i14 & 7)) & 1));
                sArr[i17] = (short) (s10 ^ i19);
                sArr[i18] = (short) (sArr[i18] ^ i19);
                i14++;
            }
        }
    }

    public static int n(short s10, int i10) {
        return s10 < i10 ? s10 : i10;
    }

    public static byte r(short s10, short s11) {
        return (byte) ((-(((s10 ^ s11) - 1) >>> 31)) & 255);
    }

    public static long s(short s10, short s11) {
        return -((((long) (s10 ^ s11)) - 1) >>> 63);
    }

    public static void t(int[] iArr, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 < 2) {
            return;
        }
        int i13 = 1;
        while (i13 < i12 - i13) {
            i13 += i13;
        }
        for (int i14 = i13; i14 > 0; i14 >>>= 1) {
            int i15 = 0;
            for (int i16 = 0; i16 < i12 - i14; i16++) {
                if ((i16 & i14) == 0) {
                    int i17 = i10 + i16;
                    int i18 = i17 + i14;
                    int i19 = iArr[i18];
                    int i20 = iArr[i17];
                    int i21 = i19 ^ i20;
                    int i22 = i19 - i20;
                    int i23 = ((((i19 ^ i22) & i21) ^ i22) >> 31) & i21;
                    iArr[i17] = i20 ^ i23;
                    iArr[i18] = iArr[i18] ^ i23;
                }
            }
            for (int i24 = i13; i24 > i14; i24 >>>= 1) {
                while (i15 < i12 - i24) {
                    if ((i15 & i14) == 0) {
                        int i25 = i10 + i15;
                        int i26 = i25 + i14;
                        int i27 = iArr[i26];
                        for (int i28 = i24; i28 > i14; i28 >>>= 1) {
                            int i29 = i25 + i28;
                            int i30 = iArr[i29];
                            int i31 = i30 ^ i27;
                            int i32 = i30 - i27;
                            int i33 = i31 & ((i32 ^ ((i32 ^ i30) & i31)) >> 31);
                            i27 ^= i33;
                            iArr[i29] = i30 ^ i33;
                        }
                        iArr[i26] = i27;
                    }
                    i15++;
                }
            }
        }
    }

    public static void u(long[] jArr, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 < 2) {
            return;
        }
        int i13 = 1;
        while (i13 < i12 - i13) {
            i13 += i13;
        }
        for (int i14 = i13; i14 > 0; i14 >>>= 1) {
            int i15 = 0;
            for (int i16 = 0; i16 < i12 - i14; i16++) {
                if ((i16 & i14) == 0) {
                    int i17 = i10 + i16;
                    int i18 = i17 + i14;
                    long j10 = jArr[i18];
                    long j11 = jArr[i17];
                    long j12 = (j10 ^ j11) & (-((j10 - j11) >>> 63));
                    jArr[i17] = j11 ^ j12;
                    jArr[i18] = jArr[i18] ^ j12;
                }
            }
            for (int i19 = i13; i19 > i14; i19 >>>= 1) {
                while (i15 < i12 - i19) {
                    if ((i15 & i14) == 0) {
                        int i20 = i10 + i15;
                        int i21 = i20 + i14;
                        long j13 = jArr[i21];
                        for (int i22 = i19; i22 > i14; i22 >>>= 1) {
                            int i23 = i20 + i22;
                            long j14 = jArr[i23];
                            long j15 = (-((j14 - j13) >>> 63)) & (j13 ^ j14);
                            j13 ^= j15;
                            jArr[i23] = j14 ^ j15;
                        }
                        jArr[i21] = j13;
                    }
                    i15++;
                }
            }
        }
    }

    public final void a(short[] sArr, short[] sArr2) {
        int i10;
        int i11 = this.f35821b;
        short[] sArr3 = new short[i11 + 1];
        short[] sArr4 = new short[i11 + 1];
        short s10 = 1;
        short[] sArr5 = new short[i11 + 1];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f35821b + 1; i13++) {
            sArr5[i13] = 0;
            sArr4[i13] = 0;
        }
        sArr4[0] = 1;
        sArr5[1] = 1;
        short s11 = 1;
        short s12 = 0;
        short s13 = 0;
        while (s12 < this.f35821b * 2) {
            int iGf_mul_ext = 0;
            for (int i14 = 0; i14 <= n(s12, this.f35821b); i14++) {
                iGf_mul_ext ^= this.f35832m.gf_mul_ext(sArr4[i14], sArr2[s12 - i14]);
            }
            short sGf_reduce = this.f35832m.gf_reduce(iGf_mul_ext);
            short s14 = (short) (((short) (((short) (((short) (sGf_reduce - 1)) >> 15)) & s10)) - s10);
            short s15 = (short) (((short) (((short) (((short) (((short) (s12 - (s13 * 2))) >> 15)) & s10)) - s10)) & s14);
            for (int i15 = 0; i15 <= this.f35821b; i15++) {
                sArr3[i15] = sArr4[i15];
            }
            short sGf_frac = this.f35832m.gf_frac(s11, sGf_reduce);
            int i16 = 0;
            while (true) {
                i10 = this.f35821b;
                if (i16 > i10) {
                    break;
                }
                sArr4[i16] = (short) ((this.f35832m.gf_mul(sGf_frac, sArr5[i16]) & s14) ^ sArr4[i16]);
                i16++;
            }
            int i17 = ~s15;
            int i18 = s12 + 1;
            s13 = (short) (((i18 - s13) & s15) | (s13 & i17));
            for (int i19 = i10 - 1; i19 >= 0; i19--) {
                sArr5[i19 + 1] = (short) ((sArr5[i19] & i17) | (sArr3[i19] & s15));
            }
            sArr5[0] = 0;
            s11 = (short) ((i17 & s11) | (sGf_reduce & s15));
            s12 = (short) i18;
            s10 = 1;
        }
        while (true) {
            int i20 = this.f35821b;
            if (i12 > i20) {
                return;
            }
            sArr[i12] = sArr4[i20 - i12];
            i12++;
        }
    }

    public int c(byte[] bArr) {
        return ((byte) ((((byte) (((byte) ((bArr[this.f35828i - 1] & 255) >>> (this.f35825f % 8))) - 1)) & 255) >>> 7)) - 1;
    }

    public int d(byte[] bArr) {
        byte b10 = 0;
        for (int i10 = 0; i10 < this.f35825f; i10++) {
            int i11 = this.f35827h;
            b10 = (byte) (b10 | bArr[((i10 * i11) + i11) - 1]);
        }
        return ((byte) ((((byte) (((byte) ((b10 & 255) >>> (this.f35826g % 8))) - 1)) & 255) >>> 7)) - 1;
    }

    public byte[] decompress_private_key(byte[] bArr) {
        int i10;
        byte[] bArr2 = new byte[getPrivateKeySize()];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        int i11 = (this.f35820a / 8) + ((1 << this.f35822c) * 4) + this.f35823d;
        int i12 = i11 + 32;
        byte[] bArr3 = new byte[i12];
        m mVar = new m(256);
        mVar.update(SignedBytes.MAX_POWER_OF_TWO);
        mVar.update(bArr, 0, 32);
        mVar.doFinal(bArr3, 0, i12);
        if (bArr.length <= 40) {
            short[] sArr = new short[this.f35821b];
            int i13 = this.f35823d;
            byte[] bArr4 = new byte[i13];
            int i14 = i11 - i13;
            for (int i15 = 0; i15 < this.f35821b; i15++) {
                sArr[i15] = l.d(bArr3, (i15 * 2) + i14, this.f35829j);
            }
            k(sArr);
            for (int i16 = 0; i16 < this.f35821b; i16++) {
                l.f(bArr4, i16 * 2, sArr[i16]);
            }
            System.arraycopy(bArr4, 0, bArr2, 40, this.f35823d);
        }
        int length = bArr.length;
        int i17 = this.f35823d;
        if (length <= i17 + 40) {
            int i18 = this.f35822c;
            int[] iArr = new int[1 << i18];
            short[] sArr2 = new short[1 << i18];
            int i19 = (i11 - i17) - ((1 << i18) * 4);
            int i20 = 0;
            while (true) {
                i10 = this.f35822c;
                if (i20 >= (1 << i10)) {
                    break;
                }
                iArr[i20] = l.b(bArr3, (i20 * 4) + i19);
                i20++;
            }
            if (this.f35836q) {
                p(null, bArr2, iArr, sArr2, new long[]{0});
            } else {
                int i21 = 1 << i10;
                long[] jArr = new long[i21];
                for (int i22 = 0; i22 < (1 << this.f35822c); i22++) {
                    long j10 = iArr[i22];
                    jArr[i22] = j10;
                    long j11 = j10 << 31;
                    jArr[i22] = j11;
                    long j12 = j11 | ((long) i22);
                    jArr[i22] = j12;
                    jArr[i22] = j12 & LongCompanionObject.MAX_VALUE;
                }
                u(jArr, 0, i21);
                for (int i23 = 0; i23 < (1 << this.f35822c); i23++) {
                    sArr2[i23] = (short) (jArr[i23] & ((long) this.f35829j));
                }
            }
            int i24 = this.f35824e;
            byte[] bArr5 = new byte[i24];
            e(bArr5, sArr2, this.f35822c, 1 << r3);
            System.arraycopy(bArr5, 0, bArr2, this.f35823d + 40, i24);
        }
        int privateKeySize = getPrivateKeySize();
        int i25 = this.f35820a;
        System.arraycopy(bArr3, 0, bArr2, privateKeySize - (i25 / 8), i25 / 8);
        return bArr2;
    }

    public final int g(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i10;
        int i11;
        int i12 = this.f35821b;
        short[] sArr = new short[i12 + 1];
        int i13 = this.f35820a;
        short[] sArr2 = new short[i13];
        short[] sArr3 = new short[i12 * 2];
        short[] sArr4 = new short[i12 * 2];
        short[] sArr5 = new short[i12 + 1];
        short[] sArr6 = new short[i13];
        byte[] bArr4 = new byte[i13 / 8];
        int i14 = 0;
        while (true) {
            i10 = this.f35828i;
            if (i14 >= i10) {
                break;
            }
            bArr4[i14] = bArr3[i14];
            i14++;
        }
        while (i10 < this.f35820a / 8) {
            bArr4[i10] = 0;
            i10++;
        }
        int i15 = 0;
        while (true) {
            i11 = this.f35821b;
            if (i15 >= i11) {
                break;
            }
            sArr[i15] = l.d(bArr2, (i15 * 2) + 40, this.f35829j);
            i15++;
        }
        sArr[i11] = 1;
        this.f35833n.support_gen(sArr2, bArr2);
        v(sArr3, sArr, sArr2, bArr4);
        a(sArr5, sArr3);
        q(sArr6, sArr5, sArr2);
        for (int i16 = 0; i16 < this.f35820a / 8; i16++) {
            bArr[i16] = 0;
        }
        int i17 = 0;
        for (int i18 = 0; i18 < this.f35820a; i18++) {
            short sA = (short) (this.f35832m.a(sArr6[i18]) & 1);
            int i19 = i18 / 8;
            bArr[i19] = (byte) (bArr[i19] | (sA << (i18 % 8)));
            i17 += sA;
        }
        v(sArr4, sArr, sArr2, bArr);
        int i20 = this.f35821b ^ i17;
        for (int i21 = 0; i21 < this.f35821b * 2; i21++) {
            i20 |= sArr3[i21] ^ sArr4[i21];
        }
        return (((i20 - 1) >> 15) & 1) ^ 1;
    }

    public byte[] generate_public_key_from_private_key(byte[] bArr) {
        byte[] bArr2 = new byte[getPublicKeySize()];
        int i10 = this.f35822c;
        short[] sArr = new short[1 << i10];
        long[] jArr = {0};
        int[] iArr = new int[1 << i10];
        int i11 = (this.f35820a / 8) + ((1 << i10) * 4);
        byte[] bArr3 = new byte[i11];
        int i12 = ((i11 - 32) - this.f35823d) - ((1 << i10) * 4);
        m mVar = new m(256);
        mVar.update(SignedBytes.MAX_POWER_OF_TWO);
        mVar.update(bArr, 0, 32);
        mVar.doFinal(bArr3, 0, i11);
        for (int i13 = 0; i13 < (1 << this.f35822c); i13++) {
            iArr[i13] = l.b(bArr3, (i13 * 4) + i12);
        }
        p(bArr2, bArr, iArr, sArr, jArr);
        return bArr2;
    }

    public int getCipherTextSize() {
        return this.f35828i;
    }

    public int getCondBytes() {
        return this.f35824e;
    }

    public int getDefaultSessionKeySize() {
        return this.f35831l;
    }

    public int getIrrBytes() {
        return this.f35823d;
    }

    public int getPrivateKeySize() {
        return this.f35824e + this.f35823d + (this.f35820a / 8) + 40;
    }

    public int getPublicKeySize() {
        if (!this.f35834o) {
            return (this.f35825f * this.f35826g) / 8;
        }
        int i10 = this.f35825f;
        return i10 * ((this.f35820a / 8) - ((i10 - 1) / 8));
    }

    public final void h(byte[] bArr, byte[] bArr2, byte[] bArr3, SecureRandom secureRandom) {
        j(bArr3, secureRandom);
        w(bArr, bArr2, bArr3);
    }

    public final short i(short[] sArr, short s10) {
        int i10 = this.f35821b;
        short sGf_mul = sArr[i10];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            sGf_mul = (short) (this.f35832m.gf_mul(sGf_mul, s10) ^ sArr[i11]);
        }
        return sGf_mul;
    }

    public final void j(byte[] bArr, SecureRandom secureRandom) {
        int i10;
        int i11 = this.f35821b;
        short[] sArr = new short[i11 * 2];
        short[] sArr2 = new short[i11];
        byte[] bArr2 = new byte[i11];
        while (true) {
            if (this.f35835p) {
                byte[] bArr3 = new byte[this.f35821b * 4];
                secureRandom.nextBytes(bArr3);
                for (int i12 = 0; i12 < this.f35821b * 2; i12++) {
                    sArr[i12] = l.d(bArr3, i12 * 2, this.f35829j);
                }
                int i13 = 0;
                int i14 = 0;
                while (true) {
                    i10 = this.f35821b;
                    if (i13 >= i10 * 2 || i14 >= i10) {
                        break;
                    }
                    short s10 = sArr[i13];
                    if (s10 < this.f35820a) {
                        sArr2[i14] = s10;
                        i14++;
                    }
                    i13++;
                }
                if (i14 < i10) {
                    continue;
                }
            } else {
                byte[] bArr4 = new byte[this.f35821b * 2];
                secureRandom.nextBytes(bArr4);
                for (int i15 = 0; i15 < this.f35821b; i15++) {
                    sArr2[i15] = l.d(bArr4, i15 * 2, this.f35829j);
                }
            }
            boolean z10 = false;
            for (int i16 = 1; i16 < this.f35821b && !z10; i16++) {
                int i17 = 0;
                while (true) {
                    if (i17 >= i16) {
                        break;
                    }
                    if (sArr2[i16] == sArr2[i17]) {
                        z10 = true;
                        break;
                    }
                    i17++;
                }
            }
            if (!z10) {
                break;
            }
        }
        for (int i18 = 0; i18 < this.f35821b; i18++) {
            bArr2[i18] = (byte) (1 << (sArr2[i18] & 7));
        }
        for (short s11 = 0; s11 < this.f35820a / 8; s11 = (short) (s11 + 1)) {
            bArr[s11] = 0;
            for (int i19 = 0; i19 < this.f35821b; i19++) {
                bArr[s11] = (byte) ((((short) (r(s11, (short) (sArr2[i19] >> 3)) & 255)) & bArr2[i19]) | bArr[s11]);
            }
        }
    }

    public final int k(short[] sArr) {
        int i10;
        int i11 = this.f35821b;
        int i12 = 2;
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i11 + 1, i11);
        sArr2[0][0] = 1;
        System.arraycopy(sArr, 0, sArr2[1], 0, this.f35821b);
        int[] iArr = new int[(this.f35821b * 2) - 1];
        while (true) {
            i10 = this.f35821b;
            if (i12 >= i10) {
                break;
            }
            this.f35832m.gf_sqr_poly(i10, this.f35830k, sArr2[i12], sArr2[i12 >>> 1], iArr);
            int[] iArr2 = iArr;
            this.f35832m.gf_mul_poly(this.f35821b, this.f35830k, sArr2[i12 + 1], sArr2[i12], sArr, iArr2);
            iArr = iArr2;
            i12 += 2;
        }
        if (i12 == i10) {
            this.f35832m.gf_sqr_poly(i10, this.f35830k, sArr2[i12], sArr2[i12 >>> 1], iArr);
        }
        int i13 = 0;
        while (true) {
            int i14 = this.f35821b;
            if (i13 >= i14) {
                System.arraycopy(sArr2[i14], 0, sArr, 0, i14);
                return 0;
            }
            int i15 = i13 + 1;
            for (int i16 = i15; i16 < this.f35821b; i16++) {
                short sA = this.f35832m.a(sArr2[i13][i13]);
                for (int i17 = i13; i17 < this.f35821b + 1; i17++) {
                    short[] sArr3 = sArr2[i17];
                    sArr3[i13] = (short) (sArr3[i13] ^ ((short) (sArr3[i16] & sA)));
                }
            }
            short s10 = sArr2[i13][i13];
            if (s10 == 0) {
                return -1;
            }
            short sGf_inv = this.f35832m.gf_inv(s10);
            for (int i18 = i13; i18 < this.f35821b + 1; i18++) {
                short[] sArr4 = sArr2[i18];
                sArr4[i13] = this.f35832m.gf_mul(sArr4[i13], sGf_inv);
            }
            for (int i19 = 0; i19 < this.f35821b; i19++) {
                if (i19 != i13) {
                    short s11 = sArr2[i13][i19];
                    for (int i20 = i13; i20 <= this.f35821b; i20++) {
                        short[] sArr5 = sArr2[i20];
                        sArr5[i19] = (short) (sArr5[i19] ^ this.f35832m.gf_mul(sArr5[i13], s11));
                    }
                }
            }
            i13 = i15;
        }
    }

    public int kem_dec(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i10 = this.f35820a;
        byte[] bArr4 = new byte[i10 / 8];
        int i11 = (i10 / 8) + 1 + this.f35828i;
        byte[] bArr5 = new byte[i11];
        int iC = this.f35834o ? c(bArr2) : 0;
        short sG = (short) (((short) (((short) (((byte) g(bArr4, bArr3, bArr2)) - 1)) >> 8)) & 255);
        bArr5[0] = (byte) (sG & 1);
        int i12 = 0;
        while (i12 < this.f35820a / 8) {
            int i13 = i12 + 1;
            bArr5[i13] = (byte) ((bArr4[i12] & sG) | ((~sG) & bArr3[i12 + 40 + this.f35823d + this.f35824e]));
            i12 = i13;
        }
        for (int i14 = 0; i14 < this.f35828i; i14++) {
            bArr5[(this.f35820a / 8) + 1 + i14] = bArr2[i14];
        }
        m mVar = new m(256);
        mVar.update(bArr5, 0, i11);
        mVar.doFinal(bArr, 0, bArr.length);
        if (!this.f35834o) {
            return 0;
        }
        byte b10 = (byte) iC;
        for (int i15 = 0; i15 < bArr.length; i15++) {
            bArr[i15] = (byte) (bArr[i15] | b10);
        }
        return iC;
    }

    public int kem_enc(byte[] bArr, byte[] bArr2, byte[] bArr3, SecureRandom secureRandom) {
        int i10 = this.f35820a / 8;
        byte[] bArr4 = new byte[i10];
        int iD = this.f35834o ? d(bArr3) : 0;
        h(bArr, bArr3, bArr4, secureRandom);
        m mVar = new m(256);
        mVar.update((byte) 1);
        mVar.update(bArr4, 0, i10);
        mVar.update(bArr, 0, bArr.length);
        mVar.doFinal(bArr2, 0, bArr2.length);
        if (!this.f35834o) {
            return 0;
        }
        byte b10 = (byte) (((byte) iD) ^ 255);
        for (int i11 = 0; i11 < this.f35828i; i11++) {
            bArr[i11] = (byte) (bArr[i11] & b10);
        }
        for (int i12 = 0; i12 < 32; i12++) {
            bArr2[i12] = (byte) (bArr2[i12] & b10);
        }
        return iD;
    }

    public void kem_keypair(byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        int i10;
        int i11;
        int i12;
        short[] sArr;
        int i13;
        long j10;
        int i14 = 32;
        byte[] bArr3 = new byte[32];
        int i15 = 1;
        int i16 = 0;
        byte[] bArr4 = {SignedBytes.MAX_POWER_OF_TWO};
        secureRandom.nextBytes(bArr3);
        int i17 = (this.f35820a / 8) + ((1 << this.f35822c) * 4) + (this.f35821b * 2);
        int i18 = i17 + 32;
        byte[] bArr5 = new byte[i18];
        long[] jArr = {0};
        m mVar = new m(256);
        byte[] bArr6 = bArr3;
        while (true) {
            mVar.update(bArr4, i16, i15);
            mVar.update(bArr3, i16, bArr3.length);
            mVar.doFinal(bArr5, i16, i18);
            byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr5, i17, i17 + 32);
            System.arraycopy(bArr6, i16, bArr2, i16, i14);
            byte[] bArrCopyOfRange2 = org.bouncycastle.util.a.copyOfRange(bArrCopyOfRange, i16, i14);
            int i19 = this.f35821b;
            short[] sArr2 = new short[i19];
            int i20 = i17 - (i19 * 2);
            i10 = i15;
            for (int i21 = i16; i21 < this.f35821b; i21++) {
                sArr2[i21] = l.d(bArr5, (i21 * 2) + i20, this.f35829j);
            }
            if (k(sArr2) != -1) {
                for (int i22 = i16; i22 < this.f35821b; i22++) {
                    l.f(bArr2, 40 + (i22 * 2), sArr2[i22]);
                }
                int i23 = this.f35822c;
                int[] iArr = new int[i10 << i23];
                i11 = i20 - ((i10 << i23) * 4);
                int i24 = 0;
                while (true) {
                    i12 = this.f35822c;
                    if (i24 >= (i10 << i12)) {
                        break;
                    }
                    iArr[i24] = l.b(bArr5, (i24 * 4) + i11);
                    i24++;
                }
                sArr = new short[i10 << i12];
                if (p(bArr, bArr2, iArr, sArr, jArr) != -1) {
                    break;
                }
            }
            bArr3 = bArrCopyOfRange;
            bArr6 = bArrCopyOfRange2;
            i15 = i10;
            i14 = 32;
            i16 = 0;
        }
        int i25 = this.f35824e;
        byte[] bArr7 = new byte[i25];
        e(bArr7, sArr, this.f35822c, i10 << r6);
        System.arraycopy(bArr7, 0, bArr2, this.f35823d + 40, i25);
        int i26 = this.f35820a;
        System.arraycopy(bArr5, i11 - (i26 / 8), bArr2, bArr2.length - (i26 / 8), i26 / 8);
        if (this.f35836q) {
            i13 = 32;
            j10 = jArr[0];
        } else {
            j10 = 4294967295L;
            i13 = 32;
        }
        l.e(bArr2, i13, j10);
    }

    public final int o(byte[][] bArr, short[] sArr, long[] jArr) {
        byte[] bArr2;
        long jC;
        int i10 = 64;
        long[] jArr2 = new long[64];
        int i11 = 32;
        long[] jArr3 = new long[32];
        byte[] bArr3 = new byte[9];
        int i12 = this.f35825f - 32;
        int i13 = i12 / 8;
        int i14 = i12 % 8;
        int i15 = 0;
        if (this.f35834o) {
            for (int i16 = 0; i16 < 32; i16++) {
                for (int i17 = 0; i17 < 9; i17++) {
                    bArr3[i17] = bArr[i12 + i16][i13 + i17];
                }
                int i18 = 0;
                while (i18 < 8) {
                    int i19 = i18 + 1;
                    bArr3[i18] = (byte) (((bArr3[i18] & 255) >> i14) | (bArr3[i19] << (8 - i14)));
                    i18 = i19;
                }
                jArr2[i16] = l.c(bArr3, 0);
            }
        } else {
            for (int i20 = 0; i20 < 32; i20++) {
                jArr2[i20] = l.c(bArr[i12 + i20], i13);
            }
        }
        long j10 = 0;
        jArr[0] = 0;
        int i21 = 0;
        while (i21 < 32) {
            long j11 = jArr2[i21];
            int i22 = i21 + 1;
            long j12 = j10;
            for (int i23 = i22; i23 < 32; i23++) {
                j11 |= jArr2[i23];
            }
            if (j11 == j12) {
                return -1;
            }
            int iF = f(j11);
            int i24 = i15;
            long j13 = iF;
            jArr3[i21] = j13;
            jArr[i24] = jArr[i24] | (1 << ((int) j13));
            for (int i25 = i22; i25 < 32; i25++) {
                long j14 = jArr2[i21];
                jArr2[i21] = j14 ^ (jArr2[i25] & (((j14 >> iF) & 1) - 1));
            }
            int i26 = i22;
            while (i26 < 32) {
                long j15 = jArr2[i26];
                jArr2[i26] = j15 ^ (jArr2[i21] & (-((j15 >> iF) & 1)));
                i26++;
                bArr3 = bArr3;
            }
            i15 = i24;
            i21 = i22;
            j10 = j12;
        }
        byte[] bArr4 = bArr3;
        int i27 = i15;
        int i28 = i27;
        while (i28 < 32) {
            int i29 = i28 + 1;
            int i30 = i29;
            while (i30 < i10) {
                int i31 = i12 + i28;
                int i32 = i12 + i30;
                long jS = ((long) (sArr[i31] ^ sArr[i32])) & s((short) i30, (short) jArr3[r20]);
                sArr[i31] = (short) (((long) sArr[i31]) ^ jS);
                sArr[i32] = (short) (jS ^ ((long) sArr[i32]));
                i30++;
                i28 = i28;
                i10 = 64;
            }
            i28 = i29;
        }
        int i33 = i27;
        while (i33 < this.f35825f) {
            if (this.f35834o) {
                for (int i34 = i27; i34 < 9; i34++) {
                    bArr4[i34] = bArr[i33][i13 + i34];
                }
                int i35 = i27;
                while (i35 < 8) {
                    int i36 = i35 + 1;
                    bArr4[i35] = (byte) (((bArr4[i35] & 255) >> i14) | (bArr4[i36] << (8 - i14)));
                    i35 = i36;
                }
                bArr2 = bArr4;
                jC = l.c(bArr2, i27);
            } else {
                bArr2 = bArr4;
                jC = l.c(bArr[i33], i13);
            }
            int i37 = 0;
            while (i37 < i11) {
                long[] jArr4 = jArr3;
                long j16 = jArr4[i37];
                long j17 = ((jC >> i37) ^ (jC >> ((int) j16))) & 1;
                long j18 = ((j17 << ((int) j16)) ^ jC) ^ (j17 << i37);
                i37++;
                jC = j18;
                jArr3 = jArr4;
                i11 = 32;
            }
            long[] jArr5 = jArr3;
            if (this.f35834o) {
                l.e(bArr2, 0, jC);
                byte[] bArr5 = bArr[i33];
                int i38 = i13 + 8;
                int i39 = 8 - i14;
                bArr5[i38] = (byte) ((((bArr5[i38] & 255) >>> i14) << i14) | ((bArr2[7] & 255) >>> i39));
                bArr5[i13] = (byte) (((bArr2[0] & 255) << i14) | (((bArr5[i13] & 255) << i39) >>> i39));
                for (int i40 = 7; i40 >= 1; i40--) {
                    bArr[i33][i13 + i40] = (byte) (((bArr2[i40] & 255) << i14) | ((bArr2[i40 - 1] & 255) >>> i39));
                }
            } else {
                l.e(bArr[i33], i13, jC);
            }
            i33++;
            bArr4 = bArr2;
            jArr3 = jArr5;
            i11 = 32;
            i27 = 0;
        }
        return i27;
    }

    public final int p(byte[] bArr, byte[] bArr2, int[] iArr, short[] sArr, long[] jArr) {
        int i10;
        int i11;
        int i12 = this.f35821b;
        short[] sArr2 = new short[i12 + 1];
        byte b10 = 1;
        sArr2[i12] = 1;
        for (int i13 = 0; i13 < this.f35821b; i13++) {
            sArr2[i13] = l.d(bArr2, (i13 * 2) + 40, this.f35829j);
        }
        int i14 = 1 << this.f35822c;
        long[] jArr2 = new long[i14];
        for (int i15 = 0; i15 < (1 << this.f35822c); i15++) {
            long j10 = iArr[i15];
            jArr2[i15] = j10;
            long j11 = j10 << 31;
            jArr2[i15] = j11;
            long j12 = j11 | ((long) i15);
            jArr2[i15] = j12;
            jArr2[i15] = j12 & LongCompanionObject.MAX_VALUE;
        }
        u(jArr2, 0, i14);
        for (int i16 = 1; i16 < (1 << this.f35822c); i16++) {
            if ((jArr2[i16 - 1] >> 31) == (jArr2[i16] >> 31)) {
                return -1;
            }
        }
        short[] sArr3 = new short[this.f35820a];
        for (int i17 = 0; i17 < (1 << this.f35822c); i17++) {
            sArr[i17] = (short) (jArr2[i17] & ((long) this.f35829j));
        }
        int i18 = 0;
        while (true) {
            i10 = this.f35820a;
            if (i18 >= i10) {
                break;
            }
            sArr3[i18] = l.a(sArr[i18], this.f35822c);
            i18++;
        }
        short[] sArr4 = new short[i10];
        q(sArr4, sArr2, sArr3);
        int i19 = 0;
        while (true) {
            i11 = this.f35820a;
            if (i19 >= i11) {
                break;
            }
            sArr4[i19] = this.f35832m.gf_inv(sArr4[i19]);
            i19++;
        }
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f35825f, i11 / 8);
        for (int i20 = 0; i20 < this.f35825f; i20++) {
            for (int i21 = 0; i21 < this.f35820a / 8; i21++) {
                bArr3[i20][i21] = 0;
            }
        }
        int i22 = 0;
        while (i22 < this.f35821b) {
            for (int i23 = 0; i23 < this.f35820a; i23 += 8) {
                int i24 = 0;
                while (true) {
                    int i25 = this.f35822c;
                    if (i24 < i25) {
                        bArr3[(i25 * i22) + i24][i23 / 8] = (byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) ((sArr4[i23 + 7] >>> i24) & 1)) << 1)) | ((sArr4[i23 + 6] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 5] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 4] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 3] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 2] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 1] >>> i24) & 1))) << 1)) | ((sArr4[i23] >>> i24) & 1));
                        i24++;
                    }
                }
            }
            for (int i26 = 0; i26 < this.f35820a; i26++) {
                sArr4[i26] = this.f35832m.gf_mul(sArr4[i26], sArr3[i26]);
            }
            i22++;
        }
        int i27 = 0;
        while (true) {
            int i28 = this.f35825f;
            if (i27 >= i28) {
                if (bArr != null) {
                    if (!this.f35834o) {
                        int i29 = ((this.f35820a - i28) + 7) / 8;
                        int i30 = 0;
                        while (true) {
                            int i31 = this.f35825f;
                            if (i30 >= i31) {
                                break;
                            }
                            System.arraycopy(bArr3[i30], i31 / 8, bArr, i29 * i30, i29);
                            i30++;
                        }
                    } else {
                        int i32 = i28 % 8;
                        if (i32 != 0) {
                            int i33 = 0;
                            int i34 = 0;
                            while (true) {
                                int i35 = this.f35825f;
                                if (i33 >= i35) {
                                    break;
                                }
                                int i36 = (i35 - 1) / 8;
                                while (i36 < (this.f35820a / 8) - 1) {
                                    byte[] bArr4 = bArr3[i33];
                                    int i37 = (bArr4[i36] & 255) >>> i32;
                                    i36++;
                                    bArr[i34] = (byte) ((bArr4[i36] << (8 - i32)) | i37);
                                    i34++;
                                }
                                bArr[i34] = (byte) ((bArr3[i33][i36] & 255) >>> i32);
                                i33++;
                                i34++;
                            }
                        } else {
                            System.arraycopy(bArr3[i22], (i28 - 1) / 8, bArr, 0, this.f35820a / 8);
                        }
                    }
                }
                return 0;
            }
            i22 = i27 >>> 3;
            int i38 = i27 & 7;
            if (this.f35836q && i27 == i28 - 32) {
                if (o(bArr3, sArr, jArr) != 0) {
                    return -1;
                }
            }
            int i39 = i27 + 1;
            for (int i40 = i39; i40 < this.f35825f; i40++) {
                byte b11 = (byte) (-((byte) (((byte) (((byte) (bArr3[i27][i22] ^ bArr3[i40][i22])) >> i38)) & b10)));
                int i41 = 0;
                while (i41 < this.f35820a / 8) {
                    byte[] bArr5 = bArr3[i27];
                    bArr5[i41] = (byte) (bArr5[i41] ^ (bArr3[i40][i41] & b11));
                    i41++;
                    b10 = b10;
                }
            }
            byte b12 = b10;
            if (((bArr3[i27][i22] >> i38) & 1) == 0) {
                return -1;
            }
            for (int i42 = 0; i42 < this.f35825f; i42++) {
                if (i42 != i27) {
                    byte b13 = (byte) (-((byte) (((byte) (bArr3[i42][i22] >> i38)) & 1)));
                    for (int i43 = 0; i43 < this.f35820a / 8; i43++) {
                        byte[] bArr6 = bArr3[i42];
                        bArr6[i43] = (byte) (bArr6[i43] ^ (bArr3[i27][i43] & b13));
                    }
                }
            }
            i27 = i39;
            b10 = b12;
        }
    }

    public final void q(short[] sArr, short[] sArr2, short[] sArr3) {
        for (int i10 = 0; i10 < this.f35820a; i10++) {
            sArr[i10] = i(sArr2, sArr3[i10]);
        }
    }

    public final void v(short[] sArr, short[] sArr2, short[] sArr3, byte[] bArr) {
        short s10 = (short) (bArr[0] & 1);
        short s11 = sArr3[0];
        short sI = i(sArr2, s11);
        k kVar = this.f35832m;
        short sGf_inv = (short) ((-s10) & kVar.gf_inv(kVar.gf_sq(sI)));
        sArr[0] = sGf_inv;
        for (int i10 = 1; i10 < this.f35821b * 2; i10++) {
            sGf_inv = this.f35832m.gf_mul(sGf_inv, s11);
            sArr[i10] = sGf_inv;
        }
        for (int i11 = 1; i11 < this.f35820a; i11++) {
            short s12 = (short) ((bArr[i11 / 8] >> (i11 % 8)) & 1);
            short s13 = sArr3[i11];
            short sI2 = i(sArr2, s13);
            k kVar2 = this.f35832m;
            short sGf_mul = this.f35832m.gf_mul(kVar2.gf_inv(kVar2.gf_sq(sI2)), s12);
            sArr[0] = (short) (sArr[0] ^ sGf_mul);
            for (int i12 = 1; i12 < this.f35821b * 2; i12++) {
                sGf_mul = this.f35832m.gf_mul(sGf_mul, s13);
                sArr[i12] = (short) (sArr[i12] ^ sGf_mul);
            }
        }
    }

    public final void w(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        short[] sArr = new short[this.f35820a / 8];
        int i10 = this.f35825f % 8;
        for (int i11 = 0; i11 < this.f35828i; i11++) {
            bArr[i11] = 0;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f35825f; i13++) {
            for (int i14 = 0; i14 < this.f35820a / 8; i14++) {
                sArr[i14] = 0;
            }
            int i15 = 0;
            while (true) {
                int i16 = this.f35827h;
                if (i15 >= i16) {
                    break;
                }
                sArr[((this.f35820a / 8) - i16) + i15] = bArr2[i12 + i15];
                i15++;
            }
            if (this.f35834o) {
                for (int i17 = (this.f35820a / 8) - 1; i17 >= (this.f35820a / 8) - this.f35827h; i17--) {
                    sArr[i17] = (short) ((((sArr[i17] & 255) << i10) | ((sArr[i17 - 1] & 255) >>> (8 - i10))) & 255);
                }
            }
            int i18 = i13 / 8;
            int i19 = i13 % 8;
            sArr[i18] = (short) (sArr[i18] | (1 << i19));
            byte b10 = 0;
            for (int i20 = 0; i20 < this.f35820a / 8; i20++) {
                b10 = (byte) (b10 ^ (sArr[i20] & bArr3[i20]));
            }
            byte b11 = (byte) ((b10 >>> 4) ^ b10);
            byte b12 = (byte) (b11 ^ (b11 >>> 2));
            bArr[i18] = (byte) ((((byte) (1 & ((byte) (b12 ^ (b12 >>> 1))))) << i19) | bArr[i18]);
            i12 += this.f35827h;
        }
    }
}
