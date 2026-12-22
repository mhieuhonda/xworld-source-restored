package nb;

import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import kotlin.q;
import kotlin.s;
import kotlin.u;
import kotlin.v;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class m {
    /* JADX INFO: renamed from: maxOf-5PvTz6A, reason: not valid java name */
    public static final short m5534maxOf5PvTz6A(short s10, short s11) {
        return Intrinsics.compare(s10 & u.MAX_VALUE, 65535 & s11) >= 0 ? s10 : s11;
    }

    /* JADX INFO: renamed from: maxOf-J1ME1BU, reason: not valid java name */
    public static final int m5535maxOfJ1ME1BU(int i10, int i11) {
        return Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) >= 0 ? i10 : i11;
    }

    /* JADX INFO: renamed from: maxOf-Kr8caGY, reason: not valid java name */
    public static final byte m5536maxOfKr8caGY(byte b10, byte b11) {
        return Intrinsics.compare(b10 & 255, b11 & 255) >= 0 ? b10 : b11;
    }

    /* JADX INFO: renamed from: maxOf-Md2H83M, reason: not valid java name */
    public static final int m5537maxOfMd2H83M(int i10, @NotNull int... iArr) {
        Intrinsics.checkNotNullParameter(iArr, "$v$c$kotlin-UIntArray$-other$0");
        int iM4986getSizeimpl = q.m4986getSizeimpl(iArr);
        for (int i11 = 0; i11 < iM4986getSizeimpl; i11++) {
            i10 = m5535maxOfJ1ME1BU(i10, q.m4985getpVg5ArA(iArr, i11));
        }
        return i10;
    }

    /* JADX INFO: renamed from: maxOf-R03FKyM, reason: not valid java name */
    public static final long m5538maxOfR03FKyM(long j10, @NotNull long... jArr) {
        Intrinsics.checkNotNullParameter(jArr, "$v$c$kotlin-ULongArray$-other$0");
        int iM5026getSizeimpl = s.m5026getSizeimpl(jArr);
        for (int i10 = 0; i10 < iM5026getSizeimpl; i10++) {
            j10 = m5540maxOfeb3DHEI(j10, s.m5025getsVKNKU(jArr, i10));
        }
        return j10;
    }

    /* JADX INFO: renamed from: maxOf-Wr6uiD8, reason: not valid java name */
    public static final byte m5539maxOfWr6uiD8(byte b10, @NotNull byte... bArr) {
        Intrinsics.checkNotNullParameter(bArr, "$v$c$kotlin-UByteArray$-other$0");
        int iM4961getSizeimpl = o.m4961getSizeimpl(bArr);
        for (int i10 = 0; i10 < iM4961getSizeimpl; i10++) {
            b10 = m5536maxOfKr8caGY(b10, o.m4960getw2LRezQ(bArr, i10));
        }
        return b10;
    }

    /* JADX INFO: renamed from: maxOf-eb3DHEI, reason: not valid java name */
    public static final long m5540maxOfeb3DHEI(long j10, long j11) {
        return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) >= 0 ? j10 : j11;
    }

    /* JADX INFO: renamed from: maxOf-t1qELG4, reason: not valid java name */
    public static final short m5541maxOft1qELG4(short s10, @NotNull short... sArr) {
        Intrinsics.checkNotNullParameter(sArr, "$v$c$kotlin-UShortArray$-other$0");
        int iM5181getSizeimpl = v.m5181getSizeimpl(sArr);
        for (int i10 = 0; i10 < iM5181getSizeimpl; i10++) {
            s10 = m5534maxOf5PvTz6A(s10, v.m5180getMh2AYeg(sArr, i10));
        }
        return s10;
    }

    /* JADX INFO: renamed from: minOf-5PvTz6A, reason: not valid java name */
    public static final short m5542minOf5PvTz6A(short s10, short s11) {
        return Intrinsics.compare(s10 & u.MAX_VALUE, 65535 & s11) <= 0 ? s10 : s11;
    }

    /* JADX INFO: renamed from: minOf-J1ME1BU, reason: not valid java name */
    public static final int m5543minOfJ1ME1BU(int i10, int i11) {
        return Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) <= 0 ? i10 : i11;
    }

    /* JADX INFO: renamed from: minOf-Kr8caGY, reason: not valid java name */
    public static final byte m5544minOfKr8caGY(byte b10, byte b11) {
        return Intrinsics.compare(b10 & 255, b11 & 255) <= 0 ? b10 : b11;
    }

    /* JADX INFO: renamed from: minOf-Md2H83M, reason: not valid java name */
    public static final int m5545minOfMd2H83M(int i10, @NotNull int... iArr) {
        Intrinsics.checkNotNullParameter(iArr, "$v$c$kotlin-UIntArray$-other$0");
        int iM4986getSizeimpl = q.m4986getSizeimpl(iArr);
        for (int i11 = 0; i11 < iM4986getSizeimpl; i11++) {
            i10 = m5543minOfJ1ME1BU(i10, q.m4985getpVg5ArA(iArr, i11));
        }
        return i10;
    }

    /* JADX INFO: renamed from: minOf-R03FKyM, reason: not valid java name */
    public static final long m5546minOfR03FKyM(long j10, @NotNull long... jArr) {
        Intrinsics.checkNotNullParameter(jArr, "$v$c$kotlin-ULongArray$-other$0");
        int iM5026getSizeimpl = s.m5026getSizeimpl(jArr);
        for (int i10 = 0; i10 < iM5026getSizeimpl; i10++) {
            j10 = m5548minOfeb3DHEI(j10, s.m5025getsVKNKU(jArr, i10));
        }
        return j10;
    }

    /* JADX INFO: renamed from: minOf-Wr6uiD8, reason: not valid java name */
    public static final byte m5547minOfWr6uiD8(byte b10, @NotNull byte... bArr) {
        Intrinsics.checkNotNullParameter(bArr, "$v$c$kotlin-UByteArray$-other$0");
        int iM4961getSizeimpl = o.m4961getSizeimpl(bArr);
        for (int i10 = 0; i10 < iM4961getSizeimpl; i10++) {
            b10 = m5544minOfKr8caGY(b10, o.m4960getw2LRezQ(bArr, i10));
        }
        return b10;
    }

    /* JADX INFO: renamed from: minOf-eb3DHEI, reason: not valid java name */
    public static long m5548minOfeb3DHEI(long j10, long j11) {
        return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) <= 0 ? j10 : j11;
    }

    /* JADX INFO: renamed from: minOf-t1qELG4, reason: not valid java name */
    public static final short m5549minOft1qELG4(short s10, @NotNull short... sArr) {
        Intrinsics.checkNotNullParameter(sArr, "$v$c$kotlin-UShortArray$-other$0");
        int iM5181getSizeimpl = v.m5181getSizeimpl(sArr);
        for (int i10 = 0; i10 < iM5181getSizeimpl; i10++) {
            s10 = m5542minOf5PvTz6A(s10, v.m5180getMh2AYeg(sArr, i10));
        }
        return s10;
    }
}
