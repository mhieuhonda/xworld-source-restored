package com.ionspin.kotlin.bignum.decimal;

import a2.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f19443f = new b(0, null, 0, 7, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f19444g = new b(30, RoundingMode.ROUND_HALF_AWAY_FROM_ZERO, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoundingMode f19446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19449e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b getDEFAULT() {
            return b.f19443f;
        }

        @NotNull
        public final b getUS_CURRENCY() {
            return b.f19444g;
        }

        public a() {
        }
    }

    public b() {
        this(0L, null, 0L, 7, null);
    }

    public static /* synthetic */ b copy$default(b bVar, long j10, RoundingMode roundingMode, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = bVar.f19445a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            roundingMode = bVar.f19446b;
        }
        RoundingMode roundingMode2 = roundingMode;
        if ((i10 & 4) != 0) {
            j11 = bVar.f19447c;
        }
        return bVar.copy(j12, roundingMode2, j11);
    }

    public final long component1() {
        return this.f19445a;
    }

    @NotNull
    public final RoundingMode component2() {
        return this.f19446b;
    }

    public final long component3() {
        return this.f19447c;
    }

    @NotNull
    public final b copy(long j10, @NotNull RoundingMode roundingMode, long j11) {
        Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
        return new b(j10, roundingMode, j11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f19445a == bVar.f19445a && this.f19446b == bVar.f19446b && this.f19447c == bVar.f19447c;
    }

    public final long getDecimalPrecision() {
        return this.f19445a;
    }

    @NotNull
    public final RoundingMode getRoundingMode() {
        return this.f19446b;
    }

    public final long getScale() {
        return this.f19447c;
    }

    public final boolean getUsingScale() {
        return this.f19449e;
    }

    public int hashCode() {
        return (((k.a(this.f19445a) * 31) + this.f19446b.hashCode()) * 31) + k.a(this.f19447c);
    }

    public final boolean isPrecisionUnlimited() {
        return this.f19448d;
    }

    @NotNull
    public String toString() {
        return "DecimalMode(decimalPrecision=" + this.f19445a + ", roundingMode=" + this.f19446b + ", scale=" + this.f19447c + ')';
    }

    public b(long j10, @NotNull RoundingMode roundingMode, long j11) {
        Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
        this.f19445a = j10;
        this.f19446b = roundingMode;
        this.f19447c = j11;
        this.f19448d = j10 == 0;
        boolean z10 = j11 >= 0;
        this.f19449e = z10;
        if (!z10 && j10 == 0 && roundingMode != RoundingMode.NONE) {
            throw new ArithmeticException("Rounding mode with 0 digits precision.");
        }
        if (j11 < -1) {
            throw new ArithmeticException("Negative Scale is unsupported.");
        }
        if (z10 && roundingMode == RoundingMode.NONE) {
            throw new ArithmeticException("Scale of " + j11 + " digits to the right of the decimal requires a RoundingMode that is not NONE.");
        }
    }

    public /* synthetic */ b(long j10, RoundingMode roundingMode, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? RoundingMode.NONE : roundingMode, (i10 & 4) != 0 ? -1L : j11);
    }
}
