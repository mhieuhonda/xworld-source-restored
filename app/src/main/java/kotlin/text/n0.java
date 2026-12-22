package kotlin.text;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n0 {
    @NotNull
    /* JADX INFO: renamed from: toString-JSWoG40, reason: not valid java name */
    public static final String m5048toStringJSWoG40(long j10, int i10) {
        return kotlin.w.ulongToString(j10, CharsKt__CharJVMKt.checkRadix(i10));
    }

    @NotNull
    /* JADX INFO: renamed from: toString-LxnNnR4, reason: not valid java name */
    public static final String m5049toStringLxnNnR4(byte b10, int i10) {
        String string = Integer.toString(b10 & 255, CharsKt__CharJVMKt.checkRadix(i10));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-V7xB4Y4, reason: not valid java name */
    public static final String m5050toStringV7xB4Y4(int i10, int i11) {
        return kotlin.w.ulongToString(((long) i10) & 4294967295L, CharsKt__CharJVMKt.checkRadix(i11));
    }

    @NotNull
    /* JADX INFO: renamed from: toString-olVBNx4, reason: not valid java name */
    public static final String m5051toStringolVBNx4(short s10, int i10) {
        String string = Integer.toString(s10 & kotlin.u.MAX_VALUE, CharsKt__CharJVMKt.checkRadix(i10));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final byte toUByte(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.n uByteOrNull = toUByteOrNull(str);
        if (uByteOrNull != null) {
            return uByteOrNull.getData();
        }
        y.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final kotlin.n toUByteOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toUByteOrNull(str, 10);
    }

    public static final int toUInt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.p uIntOrNull = toUIntOrNull(str);
        if (uIntOrNull != null) {
            return uIntOrNull.getData();
        }
        y.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final kotlin.p toUIntOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toUIntOrNull(str, 10);
    }

    public static final long toULong(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.r uLongOrNull = toULongOrNull(str);
        if (uLongOrNull != null) {
            return uLongOrNull.getData();
        }
        y.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final kotlin.r toULongOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toULongOrNull(str, 10);
    }

    public static final short toUShort(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.u uShortOrNull = toUShortOrNull(str);
        if (uShortOrNull != null) {
            return uShortOrNull.getData();
        }
        y.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final kotlin.u toUShortOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toUShortOrNull(str, 10);
    }

    public static final byte toUByte(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.n uByteOrNull = toUByteOrNull(str, i10);
        if (uByteOrNull != null) {
            return uByteOrNull.getData();
        }
        y.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final kotlin.n toUByteOrNull(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.p uIntOrNull = toUIntOrNull(str, i10);
        if (uIntOrNull == null) {
            return null;
        }
        int data = uIntOrNull.getData();
        if (Integer.compare(data ^ Integer.MIN_VALUE, kotlin.p.m4972constructorimpl(255) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return kotlin.n.m4946boximpl(kotlin.n.m4947constructorimpl((byte) data));
    }

    public static final int toUInt(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.p uIntOrNull = toUIntOrNull(str, i10);
        if (uIntOrNull != null) {
            return uIntOrNull.getData();
        }
        y.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final kotlin.p toUIntOrNull(@NotNull String str, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int iM4972constructorimpl = kotlin.p.m4972constructorimpl(i10);
        int iA = 119304647;
        while (i11 < length) {
            int iDigitOf = CharsKt__CharJVMKt.digitOf(str.charAt(i11), i10);
            if (iDigitOf < 0) {
                return null;
            }
            if (Integer.compare(i12 ^ Integer.MIN_VALUE, iA ^ Integer.MIN_VALUE) > 0) {
                if (iA == 119304647) {
                    iA = com.ionspin.kotlin.bignum.integer.base32.a.a(-1, iM4972constructorimpl);
                    if (Integer.compare(i12 ^ Integer.MIN_VALUE, iA ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int iM4972constructorimpl2 = kotlin.p.m4972constructorimpl(i12 * iM4972constructorimpl);
            int iM4972constructorimpl3 = kotlin.p.m4972constructorimpl(kotlin.p.m4972constructorimpl(iDigitOf) + iM4972constructorimpl2);
            if (Integer.compare(iM4972constructorimpl3 ^ Integer.MIN_VALUE, iM4972constructorimpl2 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i11++;
            i12 = iM4972constructorimpl3;
        }
        return kotlin.p.m4971boximpl(i12);
    }

    public static final long toULong(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.r uLongOrNull = toULongOrNull(str, i10);
        if (uLongOrNull != null) {
            return uLongOrNull.getData();
        }
        y.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final kotlin.r toULongOrNull(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jM4997constructorimpl = kotlin.r.m4997constructorimpl(i10);
        long j10 = 0;
        long jA = 512409557603043100L;
        while (i11 < length) {
            int iDigitOf = CharsKt__CharJVMKt.digitOf(str.charAt(i11), i10);
            if (iDigitOf < 0) {
                return null;
            }
            if (Long.compare(j10 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                if (jA == 512409557603043100L) {
                    jA = a8.a.a(-1L, jM4997constructorimpl);
                    if (Long.compare(j10 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jM4997constructorimpl2 = kotlin.r.m4997constructorimpl(j10 * jM4997constructorimpl);
            long jM4997constructorimpl3 = kotlin.r.m4997constructorimpl(kotlin.r.m4997constructorimpl(((long) kotlin.p.m4972constructorimpl(iDigitOf)) & 4294967295L) + jM4997constructorimpl2);
            if (Long.compare(jM4997constructorimpl3 ^ Long.MIN_VALUE, jM4997constructorimpl2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i11++;
            j10 = jM4997constructorimpl3;
        }
        return kotlin.r.m4996boximpl(j10);
    }

    public static final short toUShort(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.u uShortOrNull = toUShortOrNull(str, i10);
        if (uShortOrNull != null) {
            return uShortOrNull.getData();
        }
        y.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final kotlin.u toUShortOrNull(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.p uIntOrNull = toUIntOrNull(str, i10);
        if (uIntOrNull == null) {
            return null;
        }
        int data = uIntOrNull.getData();
        if (Integer.compare(data ^ Integer.MIN_VALUE, kotlin.p.m4972constructorimpl(65535) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return kotlin.u.m5163boximpl(kotlin.u.m5164constructorimpl((short) data));
    }
}
