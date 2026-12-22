package com.ionspin.kotlin.bignum.decimal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    @NotNull
    public static final BigDecimal div(long j10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(j10, (Long) null, (b) null, 3, (Object) null).div(other);
    }

    @NotNull
    public static final BigDecimal minus(long j10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(j10, (Long) null, (b) null, 3, (Object) null).minus(other);
    }

    @NotNull
    public static final BigDecimal plus(long j10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(j10, (Long) null, (b) null, 3, (Object) null).plus(other);
    }

    @NotNull
    public static final BigDecimal rem(long j10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(j10, (Long) null, (b) null, 3, (Object) null).rem(other);
    }

    @NotNull
    public static final BigDecimal times(long j10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(j10, (Long) null, (b) null, 3, (Object) null).times(other);
    }

    @NotNull
    public static final BigDecimal toBigDecimal(long j10, Long l10, b bVar) {
        return BigDecimal.Companion.fromLong(j10, bVar).moveDecimalPoint(l10 == null ? 0L : l10.longValue());
    }

    public static /* synthetic */ BigDecimal toBigDecimal$default(long j10, Long l10, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimal(j10, l10, bVar);
    }

    @NotNull
    public static final BigDecimal toBigDecimalUsingSignificandAndExponent(long j10, long j11, b bVar) {
        return BigDecimal.Companion.fromLongWithExponent(j10, j11, bVar);
    }

    public static /* synthetic */ BigDecimal toBigDecimalUsingSignificandAndExponent$default(long j10, long j11, b bVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimalUsingSignificandAndExponent(j10, j11, bVar);
    }

    @NotNull
    public static final BigDecimal div(int i10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(i10, (Long) null, (b) null, 3, (Object) null).div(other);
    }

    @NotNull
    public static final BigDecimal minus(int i10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(i10, (Long) null, (b) null, 3, (Object) null).minus(other);
    }

    @NotNull
    public static final BigDecimal plus(int i10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(i10, (Long) null, (b) null, 3, (Object) null).plus(other);
    }

    @NotNull
    public static final BigDecimal rem(int i10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(i10, (Long) null, (b) null, 3, (Object) null).rem(other);
    }

    @NotNull
    public static final BigDecimal times(int i10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(i10, (Long) null, (b) null, 3, (Object) null).times(other);
    }

    @NotNull
    public static final BigDecimal toBigDecimal(int i10, Long l10, b bVar) {
        return BigDecimal.Companion.fromInt(i10, bVar).moveDecimalPoint(l10 == null ? 0L : l10.longValue());
    }

    public static /* synthetic */ BigDecimal toBigDecimal$default(int i10, Long l10, b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            l10 = null;
        }
        if ((i11 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimal(i10, l10, bVar);
    }

    @NotNull
    public static final BigDecimal toBigDecimalUsingSignificandAndExponent(int i10, long j10, b bVar) {
        return BigDecimal.Companion.fromIntWithExponent(i10, j10, bVar);
    }

    public static /* synthetic */ BigDecimal toBigDecimalUsingSignificandAndExponent$default(int i10, long j10, b bVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimalUsingSignificandAndExponent(i10, j10, bVar);
    }

    @NotNull
    public static final BigDecimal div(short s10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(s10, (Long) null, (b) null, 3, (Object) null).div(other);
    }

    @NotNull
    public static final BigDecimal minus(short s10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(s10, (Long) null, (b) null, 3, (Object) null).minus(other);
    }

    @NotNull
    public static final BigDecimal plus(short s10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(s10, (Long) null, (b) null, 3, (Object) null).plus(other);
    }

    @NotNull
    public static final BigDecimal rem(short s10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(s10, (Long) null, (b) null, 3, (Object) null).rem(other);
    }

    @NotNull
    public static final BigDecimal times(short s10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(s10, (Long) null, (b) null, 3, (Object) null).times(other);
    }

    @NotNull
    public static final BigDecimal toBigDecimal(short s10, Long l10, b bVar) {
        return BigDecimal.Companion.fromShort(s10, bVar).moveDecimalPoint(l10 == null ? 0L : l10.longValue());
    }

    public static /* synthetic */ BigDecimal toBigDecimal$default(short s10, Long l10, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimal(s10, l10, bVar);
    }

    @NotNull
    public static final BigDecimal toBigDecimalUsingSignificandAndExponent(short s10, long j10, b bVar) {
        return BigDecimal.Companion.fromShortWithExponent(s10, j10, bVar);
    }

    public static /* synthetic */ BigDecimal toBigDecimalUsingSignificandAndExponent$default(short s10, long j10, b bVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimalUsingSignificandAndExponent(s10, j10, bVar);
    }

    @NotNull
    public static final BigDecimal div(byte b10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(b10, (Long) null, (b) null, 3, (Object) null).div(other);
    }

    @NotNull
    public static final BigDecimal minus(byte b10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(b10, (Long) null, (b) null, 3, (Object) null).minus(other);
    }

    @NotNull
    public static final BigDecimal plus(byte b10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(b10, (Long) null, (b) null, 3, (Object) null).plus(other);
    }

    @NotNull
    public static final BigDecimal rem(byte b10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(b10, (Long) null, (b) null, 3, (Object) null).rem(other);
    }

    @NotNull
    public static final BigDecimal times(byte b10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(b10, (Long) null, (b) null, 3, (Object) null).times(other);
    }

    @NotNull
    public static final BigDecimal toBigDecimal(byte b10, Long l10, b bVar) {
        return BigDecimal.Companion.fromByte(b10, bVar).moveDecimalPoint(l10 == null ? 0L : l10.longValue());
    }

    public static /* synthetic */ BigDecimal toBigDecimal$default(byte b10, Long l10, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimal(b10, l10, bVar);
    }

    @NotNull
    public static final BigDecimal toBigDecimalUsingSignificandAndExponent(byte b10, long j10, b bVar) {
        return BigDecimal.Companion.fromByteWithExponent(b10, j10, bVar);
    }

    public static /* synthetic */ BigDecimal toBigDecimalUsingSignificandAndExponent$default(byte b10, long j10, b bVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimalUsingSignificandAndExponent(b10, j10, bVar);
    }

    @NotNull
    public static final BigDecimal div(double d10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(d10, (Long) null, (b) null, 3, (Object) null).div(other);
    }

    @NotNull
    public static final BigDecimal minus(double d10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(d10, (Long) null, (b) null, 3, (Object) null).minus(other);
    }

    @NotNull
    public static final BigDecimal plus(double d10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(d10, (Long) null, (b) null, 3, (Object) null).plus(other);
    }

    @NotNull
    public static final BigDecimal rem(double d10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(d10, (Long) null, (b) null, 3, (Object) null).rem(other);
    }

    @NotNull
    public static final BigDecimal times(double d10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(d10, (Long) null, (b) null, 3, (Object) null).times(other);
    }

    @NotNull
    public static final BigDecimal toBigDecimal(@NotNull String str, Long l10, b bVar) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return BigDecimal.Companion.parseStringWithMode(str, bVar).moveDecimalPoint(l10 == null ? 0L : l10.longValue());
    }

    public static /* synthetic */ BigDecimal toBigDecimal$default(String str, Long l10, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimal(str, l10, bVar);
    }

    @NotNull
    public static final BigDecimal div(float f10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(f10, (Long) null, (b) null, 3, (Object) null).div(other);
    }

    @NotNull
    public static final BigDecimal minus(float f10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(f10, (Long) null, (b) null, 3, (Object) null).minus(other);
    }

    @NotNull
    public static final BigDecimal plus(float f10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(f10, (Long) null, (b) null, 3, (Object) null).plus(other);
    }

    @NotNull
    public static final BigDecimal rem(float f10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(f10, (Long) null, (b) null, 3, (Object) null).rem(other);
    }

    @NotNull
    public static final BigDecimal times(float f10, @NotNull BigDecimal other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return toBigDecimal$default(f10, (Long) null, (b) null, 3, (Object) null).times(other);
    }

    @NotNull
    public static final BigDecimal toBigDecimal(float f10, Long l10, b bVar) {
        return BigDecimal.Companion.fromFloat(f10, bVar).moveDecimalPoint(l10 == null ? 0L : l10.longValue());
    }

    public static /* synthetic */ BigDecimal toBigDecimal$default(float f10, Long l10, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimal(f10, l10, bVar);
    }

    @NotNull
    public static final BigDecimal toBigDecimal(double d10, Long l10, b bVar) {
        return BigDecimal.Companion.fromDouble(d10, bVar).moveDecimalPoint(l10 == null ? 0L : l10.longValue());
    }

    public static /* synthetic */ BigDecimal toBigDecimal$default(double d10, Long l10, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        return toBigDecimal(d10, l10, bVar);
    }
}
