package kotlin.collections;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p1 {
    public static final int a(long[] jArr, int i10, int i11) {
        long jM5025getsVKNKU = kotlin.s.m5025getsVKNKU(jArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (Long.compare(kotlin.s.m5025getsVKNKU(jArr, i10) ^ Long.MIN_VALUE, jM5025getsVKNKU ^ Long.MIN_VALUE) < 0) {
                i10++;
            }
            while (Long.compare(kotlin.s.m5025getsVKNKU(jArr, i11) ^ Long.MIN_VALUE, jM5025getsVKNKU ^ Long.MIN_VALUE) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                long jM5025getsVKNKU2 = kotlin.s.m5025getsVKNKU(jArr, i10);
                kotlin.s.m5030setk8EXiF4(jArr, i10, kotlin.s.m5025getsVKNKU(jArr, i11));
                kotlin.s.m5030setk8EXiF4(jArr, i11, jM5025getsVKNKU2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    public static final int b(byte[] bArr, int i10, int i11) {
        int i12;
        byte bM4960getw2LRezQ = kotlin.o.m4960getw2LRezQ(bArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (true) {
                i12 = bM4960getw2LRezQ & 255;
                if (Intrinsics.compare(kotlin.o.m4960getw2LRezQ(bArr, i10) & 255, i12) >= 0) {
                    break;
                }
                i10++;
            }
            while (Intrinsics.compare(kotlin.o.m4960getw2LRezQ(bArr, i11) & 255, i12) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                byte bM4960getw2LRezQ2 = kotlin.o.m4960getw2LRezQ(bArr, i10);
                kotlin.o.m4965setVurrAj0(bArr, i10, kotlin.o.m4960getw2LRezQ(bArr, i11));
                kotlin.o.m4965setVurrAj0(bArr, i11, bM4960getw2LRezQ2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    public static final int c(short[] sArr, int i10, int i11) {
        int i12;
        short sM5180getMh2AYeg = kotlin.v.m5180getMh2AYeg(sArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (true) {
                int iM5180getMh2AYeg = kotlin.v.m5180getMh2AYeg(sArr, i10) & kotlin.u.MAX_VALUE;
                i12 = sM5180getMh2AYeg & kotlin.u.MAX_VALUE;
                if (Intrinsics.compare(iM5180getMh2AYeg, i12) >= 0) {
                    break;
                }
                i10++;
            }
            while (Intrinsics.compare(kotlin.v.m5180getMh2AYeg(sArr, i11) & kotlin.u.MAX_VALUE, i12) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                short sM5180getMh2AYeg2 = kotlin.v.m5180getMh2AYeg(sArr, i10);
                kotlin.v.m5185set01HTLdE(sArr, i10, kotlin.v.m5180getMh2AYeg(sArr, i11));
                kotlin.v.m5185set01HTLdE(sArr, i11, sM5180getMh2AYeg2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    public static final int d(int[] iArr, int i10, int i11) {
        int iM4985getpVg5ArA = kotlin.q.m4985getpVg5ArA(iArr, (i10 + i11) / 2);
        while (i10 <= i11) {
            while (Integer.compare(kotlin.q.m4985getpVg5ArA(iArr, i10) ^ Integer.MIN_VALUE, iM4985getpVg5ArA ^ Integer.MIN_VALUE) < 0) {
                i10++;
            }
            while (Integer.compare(kotlin.q.m4985getpVg5ArA(iArr, i11) ^ Integer.MIN_VALUE, iM4985getpVg5ArA ^ Integer.MIN_VALUE) > 0) {
                i11--;
            }
            if (i10 <= i11) {
                int iM4985getpVg5ArA2 = kotlin.q.m4985getpVg5ArA(iArr, i10);
                kotlin.q.m4990setVXSXFK8(iArr, i10, kotlin.q.m4985getpVg5ArA(iArr, i11));
                kotlin.q.m4990setVXSXFK8(iArr, i11, iM4985getpVg5ArA2);
                i10++;
                i11--;
            }
        }
        return i10;
    }

    public static final void e(long[] jArr, int i10, int i11) {
        int iA = a(jArr, i10, i11);
        int i12 = iA - 1;
        if (i10 < i12) {
            e(jArr, i10, i12);
        }
        if (iA < i11) {
            e(jArr, iA, i11);
        }
    }

    public static final void f(byte[] bArr, int i10, int i11) {
        int iB = b(bArr, i10, i11);
        int i12 = iB - 1;
        if (i10 < i12) {
            f(bArr, i10, i12);
        }
        if (iB < i11) {
            f(bArr, iB, i11);
        }
    }

    public static final void g(short[] sArr, int i10, int i11) {
        int iC = c(sArr, i10, i11);
        int i12 = iC - 1;
        if (i10 < i12) {
            g(sArr, i10, i12);
        }
        if (iC < i11) {
            g(sArr, iC, i11);
        }
    }

    public static final void h(int[] iArr, int i10, int i11) {
        int iD = d(iArr, i10, i11);
        int i12 = iD - 1;
        if (i10 < i12) {
            h(iArr, i10, i12);
        }
        if (iD < i11) {
            h(iArr, iD, i11);
        }
    }

    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m4942sortArraynroSd4(@NotNull long[] jArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(jArr, "$v$c$kotlin-ULongArray$-array$0");
        e(jArr, i10, i11 - 1);
    }

    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m4943sortArray4UcCI2c(@NotNull byte[] bArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bArr, "$v$c$kotlin-UByteArray$-array$0");
        f(bArr, i10, i11 - 1);
    }

    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m4944sortArrayAa5vz7o(@NotNull short[] sArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sArr, "$v$c$kotlin-UShortArray$-array$0");
        g(sArr, i10, i11 - 1);
    }

    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m4945sortArrayoBK06Vg(@NotNull int[] iArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(iArr, "$v$c$kotlin-UIntArray$-array$0");
        h(iArr, i10, i11 - 1);
    }
}
