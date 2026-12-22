package com.ionspin.kotlin.bignum.integer;

import com.ionspin.kotlin.bignum.decimal.BigDecimal;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.n;
import kotlin.p;
import kotlin.r;
import kotlin.s;
import kotlin.text.e0;
import kotlin.u;
import org.jetbrains.annotations.NotNull;
import yb.e;
import z7.a;
import z7.e;

/* JADX INFO: loaded from: classes5.dex */
public final class BigInteger implements z7.a, z7.e, z7.g, z7.b, Comparable, z7.d {

    @NotNull
    public static final c Companion;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.ionspin.kotlin.bignum.integer.b f19450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f19451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f19452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f19453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f19454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final double f19455j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f19456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sign f19457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f19459d;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BigInteger f19460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public BigInteger f19461b;

        public a(@NotNull BigInteger start, @NotNull BigInteger endInclusive) {
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(endInclusive, "endInclusive");
            this.f19460a = endInclusive;
            this.f19461b = start;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f19461b.compareTo(this.f19460a) <= 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        @NotNull
        public BigInteger next() {
            BigInteger bigInteger = this.f19461b;
            this.f19461b = bigInteger.inc();
            return bigInteger;
        }
    }

    public static final class b implements yb.e, Iterable, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BigInteger f19462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BigInteger f19463b;

        public b(@NotNull BigInteger start, @NotNull BigInteger endInclusive) {
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(endInclusive, "endInclusive");
            this.f19462a = start;
            this.f19463b = endInclusive;
        }

        @Override // yb.e
        public boolean contains(@NotNull BigInteger bigInteger) {
            return e.a.contains(this, bigInteger);
        }

        @Override // yb.e
        @NotNull
        public BigInteger getEndInclusive() {
            return this.f19463b;
        }

        @Override // yb.e
        @NotNull
        public BigInteger getStart() {
            return this.f19462a;
        }

        @Override // yb.e
        public boolean isEmpty() {
            return e.a.isEmpty(this);
        }

        @Override // java.lang.Iterable
        @NotNull
        public Iterator<BigInteger> iterator() {
            return new a(getStart(), getEndInclusive());
        }
    }

    public static final class c implements a.InterfaceC0717a, a.c, z7.c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger fromBigInteger(@NotNull BigInteger bigInteger) {
            Intrinsics.checkNotNullParameter(bigInteger, "bigInteger");
            return bigInteger;
        }

        @NotNull
        /* JADX INFO: renamed from: fromWordArray-tBf0fek$bignum, reason: not valid java name */
        public final BigInteger m4090fromWordArraytBf0fek$bignum(@NotNull long[] wordArray, @NotNull Sign sign) {
            Intrinsics.checkNotNullParameter(wordArray, "wordArray");
            Intrinsics.checkNotNullParameter(sign, "sign");
            return new BigInteger(wordArray, sign, null);
        }

        public final double getLOG_10_OF_2() {
            return BigInteger.f19455j;
        }

        public c() {
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger fromByte(byte b10) {
            return new BigInteger(b10);
        }

        @Override // z7.c
        @NotNull
        public BigInteger fromByteArray(@NotNull byte[] source, @NotNull Sign sign) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sign, "sign");
            return new BigInteger(BigInteger.f19450e.mo104fromByteArrayDHQ6RzY(source), sign, null);
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger fromInt(int i10) {
            return new BigInteger(i10);
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger fromLong(long j10) {
            return new BigInteger(j10);
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger fromShort(short s10) {
            return new BigInteger(s10);
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        /* JADX INFO: renamed from: fromUByte-7apg3OU */
        public BigInteger mo3838fromUByte7apg3OU(byte b10) {
            return new BigInteger(BigInteger.f19450e.mo108fromUByteab45Ak8(b10), Sign.POSITIVE, null);
        }

        @Override // z7.c
        @NotNull
        /* JADX INFO: renamed from: fromUByteArray-rto03Yo, reason: not valid java name */
        public BigInteger mo4089fromUByteArrayrto03Yo(@NotNull byte[] source, @NotNull Sign sign) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(sign, "sign");
            return new BigInteger(BigInteger.f19450e.mo109fromUByteArrayS4JqeA(source), sign, null);
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        /* JADX INFO: renamed from: fromUInt-WZ4Q5Ns */
        public BigInteger mo3839fromUIntWZ4Q5Ns(int i10) {
            return new BigInteger(BigInteger.f19450e.mo110fromUIntkOc6_GI(i10), Sign.POSITIVE, null);
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        /* JADX INFO: renamed from: fromULong-VKZWuLQ */
        public BigInteger mo3840fromULongVKZWuLQ(long j10) {
            return new BigInteger(BigInteger.f19450e.mo111fromULongGCcj4Q(j10), Sign.POSITIVE, null);
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        /* JADX INFO: renamed from: fromUShort-xj2QHRw */
        public BigInteger mo3841fromUShortxj2QHRw(short s10) {
            return new BigInteger(BigInteger.f19450e.mo112fromUShortjOPi9CM(s10), Sign.POSITIVE, null);
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger getONE() {
            return BigInteger.f19452g;
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger getTEN() {
            return BigInteger.f19454i;
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger getTWO() {
            return BigInteger.f19453h;
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger getZERO() {
            return BigInteger.f19451f;
        }

        @Override // z7.a.c
        @NotNull
        public BigInteger max(@NotNull BigInteger first, @NotNull BigInteger second) {
            Intrinsics.checkNotNullParameter(first, "first");
            Intrinsics.checkNotNullParameter(second, "second");
            return first.compareTo(second) > 0 ? first : second;
        }

        @Override // z7.a.c
        @NotNull
        public BigInteger min(@NotNull BigInteger first, @NotNull BigInteger second) {
            Intrinsics.checkNotNullParameter(first, "first");
            Intrinsics.checkNotNullParameter(second, "second");
            return first.compareTo(second) < 0 ? first : second;
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger parseString(@NotNull String string, int i10) {
            Intrinsics.checkNotNullParameter(string, "string");
            if (i10 < 2 || i10 > 36) {
                throw new NumberFormatException("Unsupported base: " + i10 + ". Supported base range is from 2 to 36");
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (e0.contains$default((CharSequence) string, he.e.EXTENSION_SEPARATOR, false, 2, (Object) null)) {
                BigDecimal string2 = BigDecimal.Companion.parseString(string);
                if (string2.minus(string2.floor()).compareTo(0) <= 0) {
                    return string2.toBigInteger();
                }
                throw new NumberFormatException("Supplied string is decimal, which cannot be converted to BigInteger without precision loss.");
            }
            if (string.charAt(0) != '-' && string.charAt(0) != '+') {
                return (string.length() == 1 && string.charAt(0) == '0') ? getZERO() : new BigInteger(BigInteger.f19450e.mo140parseForBase_llDaS8(string, i10), Sign.POSITIVE, defaultConstructorMarker);
            }
            if (string.length() == 1) {
                throw new NumberFormatException(Intrinsics.stringPlus("Invalid big integer: ", string));
            }
            Sign sign = string.charAt(0) == '-' ? Sign.NEGATIVE : Sign.POSITIVE;
            if (string.length() == 2 && string.charAt(1) == '0') {
                return getZERO();
            }
            com.ionspin.kotlin.bignum.integer.b bVar = BigInteger.f19450e;
            String strSubstring = string.substring(1, string.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return new BigInteger(bVar.mo140parseForBase_llDaS8(strSubstring, i10), sign, defaultConstructorMarker);
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger tryFromDouble(double d10, boolean z10) {
            double dFloor = d10 - Math.floor(d10);
            BigDecimal bigDecimalFromDouble = BigDecimal.Companion.fromDouble(Math.floor(d10), null);
            if (!z10 || dFloor <= androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
                return bigDecimalFromDouble.toBigInteger();
            }
            throw new ArithmeticException("Cant create BigInteger without precision loss, and exact  value was required");
        }

        @Override // z7.a.InterfaceC0717a
        @NotNull
        public BigInteger tryFromFloat(float f10, boolean z10) {
            double d10 = f10;
            float fFloor = f10 - ((float) Math.floor(d10));
            BigDecimal bigDecimalFromFloat = BigDecimal.Companion.fromFloat((float) Math.floor(d10), null);
            if (!z10 || fFloor <= 0.0f) {
                return bigDecimalFromFloat.toBigInteger();
            }
            throw new ArithmeticException("Cant create BigInteger without precision loss, and exact  value was required");
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BigInteger f19464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BigInteger f19465b;

        public d(@NotNull BigInteger quotient, @NotNull BigInteger remainder) {
            Intrinsics.checkNotNullParameter(quotient, "quotient");
            Intrinsics.checkNotNullParameter(remainder, "remainder");
            this.f19464a = quotient;
            this.f19465b = remainder;
        }

        public static /* synthetic */ d copy$default(d dVar, BigInteger bigInteger, BigInteger bigInteger2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bigInteger = dVar.f19464a;
            }
            if ((i10 & 2) != 0) {
                bigInteger2 = dVar.f19465b;
            }
            return dVar.copy(bigInteger, bigInteger2);
        }

        @NotNull
        public final BigInteger component1() {
            return this.f19464a;
        }

        @NotNull
        public final BigInteger component2() {
            return this.f19465b;
        }

        @NotNull
        public final d copy(@NotNull BigInteger quotient, @NotNull BigInteger remainder) {
            Intrinsics.checkNotNullParameter(quotient, "quotient");
            Intrinsics.checkNotNullParameter(remainder, "remainder");
            return new d(quotient, remainder);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f19464a, dVar.f19464a) && Intrinsics.areEqual(this.f19465b, dVar.f19465b);
        }

        @NotNull
        public final BigInteger getQuotient() {
            return this.f19464a;
        }

        @NotNull
        public final BigInteger getRemainder() {
            return this.f19465b;
        }

        public int hashCode() {
            return (this.f19464a.hashCode() * 31) + this.f19465b.hashCode();
        }

        @NotNull
        public String toString() {
            return "QuotientAndRemainder(quotient=" + this.f19464a + ", remainder=" + this.f19465b + ')';
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BigInteger f19466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BigInteger f19467b;

        public e(@NotNull BigInteger squareRoot, @NotNull BigInteger remainder) {
            Intrinsics.checkNotNullParameter(squareRoot, "squareRoot");
            Intrinsics.checkNotNullParameter(remainder, "remainder");
            this.f19466a = squareRoot;
            this.f19467b = remainder;
        }

        public static /* synthetic */ e copy$default(e eVar, BigInteger bigInteger, BigInteger bigInteger2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bigInteger = eVar.f19466a;
            }
            if ((i10 & 2) != 0) {
                bigInteger2 = eVar.f19467b;
            }
            return eVar.copy(bigInteger, bigInteger2);
        }

        @NotNull
        public final BigInteger component1() {
            return this.f19466a;
        }

        @NotNull
        public final BigInteger component2() {
            return this.f19467b;
        }

        @NotNull
        public final e copy(@NotNull BigInteger squareRoot, @NotNull BigInteger remainder) {
            Intrinsics.checkNotNullParameter(squareRoot, "squareRoot");
            Intrinsics.checkNotNullParameter(remainder, "remainder");
            return new e(squareRoot, remainder);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f19466a, eVar.f19466a) && Intrinsics.areEqual(this.f19467b, eVar.f19467b);
        }

        @NotNull
        public final BigInteger getRemainder() {
            return this.f19467b;
        }

        @NotNull
        public final BigInteger getSquareRoot() {
            return this.f19466a;
        }

        public int hashCode() {
            return (this.f19466a.hashCode() * 31) + this.f19467b.hashCode();
        }

        @NotNull
        public String toString() {
            return "SqareRootAndRemainder(squareRoot=" + this.f19466a + ", remainder=" + this.f19467b + ')';
        }
    }

    public /* synthetic */ class f {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Sign.valuesCustom().length];
            iArr[Sign.POSITIVE.ordinal()] = 1;
            iArr[Sign.NEGATIVE.ordinal()] = 2;
            iArr[Sign.ZERO.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new c(defaultConstructorMarker);
        com.ionspin.kotlin.bignum.integer.b chosenArithmetic = com.ionspin.kotlin.bignum.integer.e.getChosenArithmetic();
        f19450e = chosenArithmetic;
        f19451f = new BigInteger(chosenArithmetic.mo123getZEROY2RjT0g(), Sign.ZERO, defaultConstructorMarker);
        long[] jArrMo118getONEY2RjT0g = chosenArithmetic.mo118getONEY2RjT0g();
        Sign sign = Sign.POSITIVE;
        f19452g = new BigInteger(jArrMo118getONEY2RjT0g, sign, defaultConstructorMarker);
        f19453h = new BigInteger(chosenArithmetic.mo122getTWOY2RjT0g(), sign, defaultConstructorMarker);
        f19454i = new BigInteger(chosenArithmetic.mo121getTENY2RjT0g(), sign, defaultConstructorMarker);
        f19455j = Math.log10(2.0d);
    }

    public /* synthetic */ BigInteger(long[] jArr, Sign sign, DefaultConstructorMarker defaultConstructorMarker) {
        this(jArr, sign);
    }

    private final int b(Number number) {
        return number.floatValue() % ((float) 1) == 0.0f ? compare(Companion.fromLong(number.longValue())) : compareFloatAndBigInt(number.floatValue(), new Function1<BigInteger, Integer>() { // from class: com.ionspin.kotlin.bignum.integer.BigInteger$javascriptNumberComparison$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2(@NotNull BigInteger it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return this.this$0.compare(it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(BigInteger bigInteger) {
                return Integer.valueOf(invoke2(bigInteger));
            }
        });
    }

    public final boolean a(long[] jArr) {
        com.ionspin.kotlin.bignum.integer.b bVar = f19450e;
        return bVar.mo82compareGR1PJdc(jArr, bVar.mo123getZEROY2RjT0g()) == 0;
    }

    @Override // z7.b
    public boolean bitAt(long j10) {
        return f19450e.mo76bitAttBf0fek(m4088getMagnitudeY2RjT0g$bignum(), j10);
    }

    @Override // z7.g
    public byte byteValue(boolean z10) {
        if (!z10 || (compareTo((byte) 127) <= 0 && compareTo((byte) -128) >= 0)) {
            return (byte) (((byte) s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0)) * signum());
        }
        throw new ArithmeticException("Cannot convert to byte and provide exact value");
    }

    public final int compare(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (isZero() && other.isZero()) {
            return 0;
        }
        if (other.isZero() && this.f19457b == Sign.POSITIVE) {
            return 1;
        }
        if (other.isZero() && this.f19457b == Sign.NEGATIVE) {
            return -1;
        }
        if (isZero() && other.f19457b == Sign.POSITIVE) {
            return -1;
        }
        if (isZero() && other.f19457b == Sign.NEGATIVE) {
            return 1;
        }
        Sign sign = this.f19457b;
        if (sign != other.f19457b) {
            return sign == Sign.POSITIVE ? 1 : -1;
        }
        int iMo82compareGR1PJdc = f19450e.mo82compareGR1PJdc(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum());
        Sign sign2 = this.f19457b;
        Sign sign3 = Sign.NEGATIVE;
        return (sign2 == sign3 && other.f19457b == sign3) ? iMo82compareGR1PJdc * (-1) : iMo82compareGR1PJdc;
    }

    public final int compareDoubleAndBigInt(double d10, @NotNull Function1<? super BigInteger, Integer> comparisonBlock) {
        Intrinsics.checkNotNullParameter(comparisonBlock, "comparisonBlock");
        double dFloor = Math.floor(d10);
        double d11 = 1;
        if (d10 % d11 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            return comparisonBlock.invoke(a.InterfaceC0717a.C0718a.tryFromDouble$default(Companion, dFloor, false, 2, null)).intValue();
        }
        int iIntValue = comparisonBlock.invoke(a.InterfaceC0717a.C0718a.tryFromDouble$default(Companion, dFloor + d11, false, 2, null)).intValue();
        if (iIntValue == 0) {
            return 1;
        }
        return iIntValue;
    }

    public final int compareFloatAndBigInt(float f10, @NotNull Function1<? super BigInteger, Integer> comparisonBlock) {
        Intrinsics.checkNotNullParameter(comparisonBlock, "comparisonBlock");
        float fFloor = (float) Math.floor(f10);
        float f11 = 1;
        if (f10 % f11 == 0.0f) {
            return comparisonBlock.invoke(a.InterfaceC0717a.C0718a.tryFromFloat$default(Companion, fFloor, false, 2, null)).intValue();
        }
        int iIntValue = comparisonBlock.invoke(a.InterfaceC0717a.C0718a.tryFromFloat$default(Companion, fFloor + f11, false, 2, null)).intValue();
        if (iIntValue == 0) {
            return 1;
        }
        return iIntValue;
    }

    @Override // z7.a
    public int compareTo(@NotNull Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof Number) {
            Number number = (Number) other;
            if (com.ionspin.kotlin.bignum.integer.d.INSTANCE.isSpecialHandlingForFloatNeeded(number)) {
                return b(number);
            }
        }
        if (other instanceof BigInteger) {
            return compare((BigInteger) other);
        }
        if (other instanceof Long) {
            return compare(Companion.fromLong(((Number) other).longValue()));
        }
        if (other instanceof Integer) {
            return compare(Companion.fromInt(((Number) other).intValue()));
        }
        if (other instanceof Short) {
            return compare(Companion.fromShort(((Number) other).shortValue()));
        }
        if (other instanceof Byte) {
            return compare(Companion.fromByte(((Number) other).byteValue()));
        }
        if (other instanceof r) {
            return compare(Companion.mo3840fromULongVKZWuLQ(((r) other).getData()));
        }
        if (other instanceof p) {
            return compare(Companion.mo3839fromUIntWZ4Q5Ns(((p) other).getData()));
        }
        if (other instanceof u) {
            return compare(Companion.mo3841fromUShortxj2QHRw(((u) other).getData()));
        }
        if (other instanceof n) {
            return compare(Companion.mo3838fromUByte7apg3OU(((n) other).getData()));
        }
        if (other instanceof Float) {
            return compareFloatAndBigInt(((Number) other).floatValue(), new Function1<BigInteger, Integer>() { // from class: com.ionspin.kotlin.bignum.integer.BigInteger.compareTo.1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final int invoke2(@NotNull BigInteger it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return BigInteger.this.compare(it);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Integer invoke(BigInteger bigInteger) {
                    return Integer.valueOf(invoke2(bigInteger));
                }
            });
        }
        if (other instanceof Double) {
            return compareDoubleAndBigInt(((Number) other).doubleValue(), new Function1<BigInteger, Integer>() { // from class: com.ionspin.kotlin.bignum.integer.BigInteger.compareTo.2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final int invoke2(@NotNull BigInteger it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return BigInteger.this.compare(it);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Integer invoke(BigInteger bigInteger) {
                    return Integer.valueOf(invoke2(bigInteger));
                }
            });
        }
        throw new RuntimeException(Intrinsics.stringPlus("Invalid comparison type for BigInteger: ", Reflection.getOrCreateKotlinClass(other.getClass())));
    }

    @NotNull
    public final BigInteger dec() {
        return (BigInteger) minus((z7.a) f19452g);
    }

    @Override // z7.e
    @NotNull
    public BigInteger div(byte b10) {
        return (BigInteger) e.a.div((z7.e) this, b10);
    }

    @NotNull
    public final d divrem(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        Pair<BigInteger, BigInteger> pairDivideAndRemainder = divideAndRemainder(other);
        return new d(pairDivideAndRemainder.getFirst(), pairDivideAndRemainder.getSecond());
    }

    @Override // z7.g
    public double doubleValue(boolean z10) {
        if (!z10 || abs().compareTo(Double.valueOf(Double.MAX_VALUE)) <= 0) {
            return Double.parseDouble(toString());
        }
        throw new ArithmeticException("Cannot convert to float and provide exact value");
    }

    @Override // z7.a
    public boolean equals(Object obj) {
        return (obj instanceof BigInteger ? compare((BigInteger) obj) : obj instanceof Long ? compare(Companion.fromLong(((Number) obj).longValue())) : obj instanceof Integer ? compare(Companion.fromInt(((Number) obj).intValue())) : obj instanceof Short ? compare(Companion.fromShort(((Number) obj).shortValue())) : obj instanceof Byte ? compare(Companion.fromByte(((Number) obj).byteValue())) : obj instanceof r ? compare(Companion.mo3840fromULongVKZWuLQ(((r) obj).getData())) : obj instanceof p ? compare(Companion.mo3839fromUIntWZ4Q5Ns(((p) obj).getData())) : obj instanceof u ? compare(Companion.mo3841fromUShortxj2QHRw(((u) obj).getData())) : obj instanceof n ? compare(Companion.mo3838fromUByte7apg3OU(((n) obj).getData())) : -1) == 0;
    }

    @Override // z7.g
    public float floatValue(boolean z10) {
        if (!z10 || abs().compareTo(Float.valueOf(Float.MAX_VALUE)) <= 0) {
            return Float.parseFloat(toString());
        }
        throw new ArithmeticException("Cannot convert to float and provide exact value");
    }

    @NotNull
    public final BigInteger gcd(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new BigInteger(f19450e.mo113gcdj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()), Sign.POSITIVE, null);
    }

    @Override // z7.a, z7.e
    @NotNull
    public a.InterfaceC0717a getCreator() {
        return Companion;
    }

    @Override // z7.e
    @NotNull
    public BigInteger getInstance() {
        return this;
    }

    @NotNull
    /* JADX INFO: renamed from: getMagnitude-Y2RjT0g$bignum, reason: not valid java name */
    public final long[] m4088getMagnitudeY2RjT0g$bignum() {
        return this.f19456a;
    }

    public final int getNumberOfWords() {
        return this.f19458c;
    }

    @NotNull
    public final Sign getSign$bignum() {
        return this.f19457b;
    }

    public final String getStringRepresentation() {
        return this.f19459d;
    }

    public int hashCode() {
        int iM5000hashCodeimpl = 0;
        for (long j10 : m4088getMagnitudeY2RjT0g$bignum()) {
            iM5000hashCodeimpl += r.m5000hashCodeimpl(j10);
        }
        return iM5000hashCodeimpl + this.f19457b.hashCode();
    }

    @NotNull
    public final BigInteger inc() {
        return (BigInteger) plus((z7.a) f19452g);
    }

    @Override // z7.g
    public int intValue(boolean z10) {
        if (!z10 || (compareTo(Integer.MAX_VALUE) <= 0 && compareTo(Integer.MIN_VALUE) >= 0)) {
            return ((int) s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0)) * signum();
        }
        throw new ArithmeticException("Cannot convert to int and provide exact value");
    }

    @Override // z7.a
    public boolean isNegative() {
        return a.b.isNegative(this);
    }

    @Override // z7.a
    public boolean isPositive() {
        return a.b.isPositive(this);
    }

    @Override // z7.a
    public boolean isZero() {
        return this.f19457b == Sign.ZERO || com.ionspin.kotlin.bignum.integer.e.getChosenArithmetic().mo82compareGR1PJdc(m4088getMagnitudeY2RjT0g$bignum(), com.ionspin.kotlin.bignum.integer.e.getChosenArithmetic().mo123getZEROY2RjT0g()) == 0;
    }

    @Override // z7.g
    public long longValue(boolean z10) {
        if (!z10 || (compareTo(Long.valueOf(LongCompanionObject.MAX_VALUE)) <= 0 && compareTo(Long.MIN_VALUE) >= 0)) {
            return s.m5026getSizeimpl(m4088getMagnitudeY2RjT0g$bignum()) > 1 ? (r.m4997constructorimpl(s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 1) << 63) | s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0)) * ((long) signum()) : s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0);
        }
        throw new ArithmeticException("Cannot convert to long and provide exact value");
    }

    @Override // z7.e
    @NotNull
    public BigInteger minus(byte b10) {
        return (BigInteger) e.a.minus((z7.e) this, b10);
    }

    @NotNull
    public final BigInteger mod(@NotNull BigInteger modulo) {
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        BigInteger bigInteger = (BigInteger) rem((z7.a) modulo);
        return bigInteger.compareTo(0) < 0 ? (BigInteger) bigInteger.plus((z7.a) modulo) : bigInteger;
    }

    @NotNull
    public final BigInteger modInverse(@NotNull BigInteger modulo) {
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        BigInteger bigIntegerGcd = gcd(modulo);
        BigInteger bigInteger = f19452g;
        if (!Intrinsics.areEqual(bigIntegerGcd, bigInteger)) {
            throw new ArithmeticException("BigInteger is not invertible. This and modulus are not relatively prime (coprime)");
        }
        BigInteger bigInteger2 = f19451f;
        BigInteger bigInteger3 = this;
        while (!Intrinsics.areEqual(modulo, f19451f)) {
            d dVarDivrem = bigInteger3.divrem(modulo);
            BigInteger bigIntegerComponent1 = dVarDivrem.component1();
            BigInteger bigIntegerComponent2 = dVarDivrem.component2();
            BigInteger bigInteger4 = (BigInteger) bigInteger.minus(bigIntegerComponent1.times((z7.a) bigInteger2));
            bigInteger3 = modulo;
            modulo = bigIntegerComponent2;
            bigInteger = bigInteger2;
            bigInteger2 = bigInteger4;
        }
        return bigInteger;
    }

    @Override // z7.a
    public long numberOfDecimalDigits() {
        if (isZero()) {
            return 1L;
        }
        int iCeil = (int) Math.ceil(((double) (f19450e.mo77bitLengthQwZRm1k(m4088getMagnitudeY2RjT0g$bignum()) - 1)) * f19455j);
        BigInteger bigInteger = (BigInteger) div((z7.a) com.ionspin.kotlin.bignum.integer.c.toBigInteger(10).pow(iCeil));
        long j10 = 0;
        while (bigInteger.compareTo(0) != 0) {
            bigInteger = (BigInteger) bigInteger.div(10);
            j10++;
        }
        return j10 + ((long) iCeil);
    }

    @Override // z7.e
    @NotNull
    public BigInteger plus(byte b10) {
        return (BigInteger) e.a.plus((z7.e) this, b10);
    }

    @NotNull
    public final b rangeTo(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new b(this, other);
    }

    @Override // z7.e
    @NotNull
    public BigInteger rem(byte b10) {
        return (BigInteger) e.a.rem((z7.e) this, b10);
    }

    @Override // z7.a
    public void secureOverwrite() {
        int iM5026getSizeimpl = s.m5026getSizeimpl(m4088getMagnitudeY2RjT0g$bignum());
        if (iM5026getSizeimpl <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            s.m5030setk8EXiF4(m4088getMagnitudeY2RjT0g$bignum(), i10, 0L);
            if (i11 >= iM5026getSizeimpl) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    public final void setStringRepresentation(String str) {
        this.f19459d = str;
    }

    @Override // z7.g
    public short shortValue(boolean z10) {
        if (!z10 || (compareTo(Short.valueOf(ShortCompanionObject.MAX_VALUE)) <= 0 && compareTo(Short.valueOf(ShortCompanionObject.MIN_VALUE)) >= 0)) {
            return (short) (((short) s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0)) * signum());
        }
        throw new ArithmeticException("Cannot convert to short and provide exact value");
    }

    @Override // z7.a
    public int signum() {
        int i10 = f.$EnumSwitchMapping$0[this.f19457b.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return -1;
        }
        if (i10 == 3) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final BigInteger sqrt() {
        return new BigInteger(f19450e.mo155sqrtQwZRm1k(m4088getMagnitudeY2RjT0g$bignum()).getFirst().m5034unboximpl(), this.f19457b, null);
    }

    @NotNull
    public final e sqrtAndRemainder() {
        com.ionspin.kotlin.bignum.integer.b bVar = f19450e;
        DefaultConstructorMarker defaultConstructorMarker = null;
        return new e(new BigInteger(bVar.mo155sqrtQwZRm1k(m4088getMagnitudeY2RjT0g$bignum()).getFirst().m5034unboximpl(), this.f19457b, defaultConstructorMarker), new BigInteger(bVar.mo155sqrtQwZRm1k(m4088getMagnitudeY2RjT0g$bignum()).getSecond().m5034unboximpl(), this.f19457b, defaultConstructorMarker));
    }

    @Override // z7.e
    @NotNull
    public BigInteger times(byte b10) {
        return (BigInteger) e.a.times((z7.e) this, b10);
    }

    @Override // z7.d
    @NotNull
    public byte[] toByteArray() {
        return f19450e.mo162toByteArrayQwZRm1k(m4088getMagnitudeY2RjT0g$bignum());
    }

    @NotNull
    public final b8.a toModularBigInteger(@NotNull BigInteger modulo) {
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        return (b8.a) b8.a.Companion.creatorForModulo(modulo).fromBigInteger(this);
    }

    @Override // z7.a
    @NotNull
    public String toString() {
        return toString(10);
    }

    @NotNull
    public final String toStringWithoutSign$bignum(int i10) {
        return f19450e.mo163toStringtBf0fek(m4088getMagnitudeY2RjT0g$bignum(), i10);
    }

    @Override // z7.d
    @NotNull
    /* JADX INFO: renamed from: toUByteArray-TcUX1vc */
    public byte[] mo3829toUByteArrayTcUX1vc() {
        return f19450e.mo164toUByteArraycMszsnM(m4088getMagnitudeY2RjT0g$bignum());
    }

    @Override // z7.g
    /* JADX INFO: renamed from: ubyteValue-Wa3L5BU */
    public byte mo3830ubyteValueWa3L5BU(boolean z10) {
        if (!z10 || (compareTo(p.m4971boximpl(p.m4972constructorimpl(255))) <= 0 && !isNegative())) {
            return n.m4947constructorimpl((byte) s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0));
        }
        throw new ArithmeticException("Cannot convert to unsigned byte and provide exact value");
    }

    @Override // z7.g
    /* JADX INFO: renamed from: uintValue-OGnWXxg */
    public int mo3831uintValueOGnWXxg(boolean z10) {
        if (!z10 || (compareTo(p.m4971boximpl(-1)) <= 0 && !isNegative())) {
            return p.m4972constructorimpl((int) s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0));
        }
        throw new ArithmeticException("Cannot convert to unsigned int and provide exact value");
    }

    @Override // z7.g
    /* JADX INFO: renamed from: ulongValue-I7RO_PI */
    public long mo3832ulongValueI7RO_PI(boolean z10) {
        if (!z10 || (compareTo(r.m4996boximpl(-1L)) <= 0 && !isNegative())) {
            return s.m5026getSizeimpl(m4088getMagnitudeY2RjT0g$bignum()) > 1 ? r.m4997constructorimpl(r.m4997constructorimpl(s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 1) << 63) | s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0)) : s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0);
        }
        throw new ArithmeticException("Cannot convert to unsigned long and provide exact value");
    }

    @Override // z7.g
    /* JADX INFO: renamed from: ushortValue-BwKQO78 */
    public short mo3833ushortValueBwKQO78(boolean z10) {
        if ((!z10 || compareTo(p.m4971boximpl(p.m4972constructorimpl(65535))) <= 0) && !isNegative()) {
            return u.m5164constructorimpl((short) s.m5025getsVKNKU(m4088getMagnitudeY2RjT0g$bignum(), 0));
        }
        throw new ArithmeticException("Cannot convert to unsigned short and provide exact value");
    }

    public BigInteger(long[] jArr, Sign sign) {
        Sign sign2 = Sign.ZERO;
        if (sign == sign2 && !a(jArr)) {
            throw new IllegalArgumentException("sign should be Sign.ZERO iff magnitude has a value of 0");
        }
        this.f19456a = a8.c.INSTANCE.m149removeLeadingZerosJIhQxVY(jArr);
        this.f19457b = a(m4088getMagnitudeY2RjT0g$bignum()) ? sign2 : sign;
        this.f19458c = s.m5026getSizeimpl(m4088getMagnitudeY2RjT0g$bignum());
    }

    @Override // z7.a
    @NotNull
    public BigInteger abs() {
        return new BigInteger(m4088getMagnitudeY2RjT0g$bignum(), Sign.POSITIVE, null);
    }

    @Override // z7.a
    @NotNull
    public BigInteger add(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        com.ionspin.kotlin.bignum.integer.b bVar = f19450e;
        int iMo82compareGR1PJdc = bVar.mo82compareGR1PJdc(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum());
        DefaultConstructorMarker defaultConstructorMarker = null;
        return other.f19457b == this.f19457b ? new BigInteger(bVar.mo65addj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()), this.f19457b, defaultConstructorMarker) : iMo82compareGR1PJdc > 0 ? new BigInteger(bVar.mo157subtractj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()), this.f19457b, defaultConstructorMarker) : iMo82compareGR1PJdc < 0 ? new BigInteger(bVar.mo157subtractj68ebKY(other.m4088getMagnitudeY2RjT0g$bignum(), m4088getMagnitudeY2RjT0g$bignum()), other.f19457b, defaultConstructorMarker) : f19451f;
    }

    @Override // z7.b
    @NotNull
    public BigInteger and(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new BigInteger(f19450e.mo67andj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()), this.f19457b, null);
    }

    @Override // z7.e
    @NotNull
    public BigInteger div(int i10) {
        return (BigInteger) e.a.div((z7.e) this, i10);
    }

    @Override // z7.a
    @NotNull
    public BigInteger divide(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!other.isZero()) {
            com.ionspin.kotlin.bignum.integer.b bVar = f19450e;
            long[] jArrM5034unboximpl = bVar.mo96divideGR1PJdc(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()).getFirst().m5034unboximpl();
            if (s.m5024equalsimpl0(jArrM5034unboximpl, bVar.mo123getZEROY2RjT0g())) {
                return f19451f;
            }
            return new BigInteger(jArrM5034unboximpl, this.f19457b != other.f19457b ? Sign.NEGATIVE : Sign.POSITIVE, null);
        }
        throw new ArithmeticException("Division by zero! " + this + " / " + other);
    }

    @Override // z7.a
    @NotNull
    public Pair<BigInteger, BigInteger> divideAndRemainder(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!other.isZero()) {
            Sign sign = this.f19457b != other.f19457b ? Sign.NEGATIVE : Sign.POSITIVE;
            com.ionspin.kotlin.bignum.integer.b bVar = f19450e;
            Pair<s, s> pairMo96divideGR1PJdc = bVar.mo96divideGR1PJdc(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum());
            DefaultConstructorMarker defaultConstructorMarker = null;
            return new Pair<>(s.m5024equalsimpl0(pairMo96divideGR1PJdc.getFirst().m5034unboximpl(), bVar.mo123getZEROY2RjT0g()) ? f19451f : new BigInteger(pairMo96divideGR1PJdc.getFirst().m5034unboximpl(), sign, defaultConstructorMarker), s.m5024equalsimpl0(pairMo96divideGR1PJdc.getSecond().m5034unboximpl(), bVar.mo123getZEROY2RjT0g()) ? f19451f : new BigInteger(pairMo96divideGR1PJdc.getSecond().m5034unboximpl(), this.f19457b, defaultConstructorMarker));
        }
        throw new ArithmeticException("Division by zero! " + this + " / " + other);
    }

    @Override // z7.e
    @NotNull
    public BigInteger minus(int i10) {
        return (BigInteger) e.a.minus((z7.e) this, i10);
    }

    @Override // z7.a
    @NotNull
    public BigInteger multiply(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (isZero() || other.isZero()) {
            return f19451f;
        }
        if (Intrinsics.areEqual(other, f19452g)) {
            return this;
        }
        Sign sign = this.f19457b != other.f19457b ? Sign.NEGATIVE : Sign.POSITIVE;
        DefaultConstructorMarker defaultConstructorMarker = null;
        return sign == Sign.POSITIVE ? new BigInteger(f19450e.mo130multiplyj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()), sign, defaultConstructorMarker) : new BigInteger(f19450e.mo130multiplyj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()), sign, defaultConstructorMarker);
    }

    @Override // z7.a
    @NotNull
    public BigInteger negate() {
        return new BigInteger(m4088getMagnitudeY2RjT0g$bignum(), this.f19457b.not(), null);
    }

    @Override // z7.b
    @NotNull
    public BigInteger not() {
        return new BigInteger(f19450e.mo133notJIhQxVY(m4088getMagnitudeY2RjT0g$bignum()), this.f19457b, null);
    }

    @Override // z7.b
    @NotNull
    public BigInteger or(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new BigInteger(f19450e.mo139orj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()), this.f19457b, null);
    }

    @Override // z7.e
    @NotNull
    public BigInteger plus(int i10) {
        return (BigInteger) e.a.plus((z7.e) this, i10);
    }

    @Override // z7.e
    @NotNull
    public BigInteger rem(int i10) {
        return (BigInteger) e.a.rem((z7.e) this, i10);
    }

    @Override // z7.a
    @NotNull
    public BigInteger remainder(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other.isZero()) {
            throw new ArithmeticException("Division by zero! " + this + " / " + other);
        }
        Sign sign = this.f19457b != other.f19457b ? Sign.NEGATIVE : Sign.POSITIVE;
        com.ionspin.kotlin.bignum.integer.b bVar = f19450e;
        long[] jArrM5034unboximpl = bVar.mo96divideGR1PJdc(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()).getSecond().m5034unboximpl();
        if (s.m5024equalsimpl0(jArrM5034unboximpl, bVar.mo123getZEROY2RjT0g())) {
            sign = Sign.ZERO;
        }
        return new BigInteger(jArrM5034unboximpl, sign, null);
    }

    @Override // z7.b
    @NotNull
    public BigInteger setBitAt(long j10, boolean z10) {
        return new BigInteger(f19450e.mo150setBitAtv3PXmpk(m4088getMagnitudeY2RjT0g$bignum(), j10, z10), this.f19457b, null);
    }

    @Override // z7.b
    @NotNull
    public BigInteger shl(int i10) {
        return new BigInteger(f19450e.mo151shiftLeftGERUpyg(m4088getMagnitudeY2RjT0g$bignum(), i10), this.f19457b, null);
    }

    @Override // z7.b
    @NotNull
    public BigInteger shr(int i10) {
        com.ionspin.kotlin.bignum.integer.b bVar = f19450e;
        BigInteger bigInteger = new BigInteger(bVar.mo152shiftRightGERUpyg(m4088getMagnitudeY2RjT0g$bignum(), i10), this.f19457b, null);
        return s.m5024equalsimpl0(bigInteger.m4088getMagnitudeY2RjT0g$bignum(), bVar.mo123getZEROY2RjT0g()) ? f19451f : bigInteger;
    }

    @Override // z7.a
    @NotNull
    public BigInteger subtract(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        com.ionspin.kotlin.bignum.integer.b bVar = f19450e;
        int iMo82compareGR1PJdc = bVar.mo82compareGR1PJdc(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum());
        BigInteger bigInteger = f19451f;
        if (Intrinsics.areEqual(this, bigInteger)) {
            return other.negate();
        }
        if (Intrinsics.areEqual(other, bigInteger)) {
            return this;
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        return other.f19457b == this.f19457b ? iMo82compareGR1PJdc > 0 ? new BigInteger(bVar.mo157subtractj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()), this.f19457b, defaultConstructorMarker) : iMo82compareGR1PJdc < 0 ? new BigInteger(bVar.mo157subtractj68ebKY(other.m4088getMagnitudeY2RjT0g$bignum(), m4088getMagnitudeY2RjT0g$bignum()), this.f19457b.not(), defaultConstructorMarker) : bigInteger : new BigInteger(bVar.mo65addj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum()), this.f19457b, defaultConstructorMarker);
    }

    @Override // z7.e
    @NotNull
    public BigInteger times(int i10) {
        return (BigInteger) e.a.times((z7.e) this, i10);
    }

    @Override // z7.a
    @NotNull
    public String toString(int i10) {
        return Intrinsics.stringPlus(this.f19457b == Sign.NEGATIVE ? "-" : "", toStringWithoutSign$bignum(i10));
    }

    @Override // z7.a
    @NotNull
    public BigInteger unaryMinus() {
        return negate();
    }

    @Override // z7.b
    @NotNull
    public BigInteger xor(@NotNull BigInteger other) {
        Intrinsics.checkNotNullParameter(other, "other");
        long[] jArrMo169xorj68ebKY = f19450e.mo169xorj68ebKY(m4088getMagnitudeY2RjT0g$bignum(), other.m4088getMagnitudeY2RjT0g$bignum());
        return new BigInteger(jArrMo169xorj68ebKY, other.isNegative() ^ isNegative() ? Sign.NEGATIVE : a(jArrMo169xorj68ebKY) ? Sign.ZERO : Sign.POSITIVE, null);
    }

    @Override // z7.e
    @NotNull
    public BigInteger div(long j10) {
        return (BigInteger) e.a.div(this, j10);
    }

    @Override // z7.e
    @NotNull
    public BigInteger minus(long j10) {
        return (BigInteger) e.a.minus(this, j10);
    }

    @Override // z7.e
    @NotNull
    public BigInteger plus(long j10) {
        return (BigInteger) e.a.plus(this, j10);
    }

    @NotNull
    public final BigInteger pow(@NotNull BigInteger exponent) {
        Intrinsics.checkNotNullParameter(exponent, "exponent");
        if (exponent.compareTo(Long.valueOf(LongCompanionObject.MAX_VALUE)) <= 0) {
            return pow(s.m5025getsVKNKU(exponent.m4088getMagnitudeY2RjT0g$bignum(), 0));
        }
        BigInteger bigInteger = f19452g;
        while (exponent.compareTo(0) > 0) {
            exponent = exponent.dec();
            bigInteger = (BigInteger) bigInteger.times((z7.a) this);
        }
        return bigInteger;
    }

    @Override // z7.e
    @NotNull
    public BigInteger rem(long j10) {
        return (BigInteger) e.a.rem(this, j10);
    }

    @Override // z7.e
    @NotNull
    public BigInteger times(long j10) {
        return (BigInteger) e.a.times(this, j10);
    }

    @Override // z7.e
    @NotNull
    public BigInteger div(@NotNull BigInteger bigInteger) {
        return (BigInteger) e.a.div(this, bigInteger);
    }

    @Override // z7.e
    @NotNull
    public BigInteger minus(@NotNull BigInteger bigInteger) {
        return (BigInteger) e.a.minus(this, bigInteger);
    }

    @Override // z7.e
    @NotNull
    public BigInteger plus(@NotNull BigInteger bigInteger) {
        return (BigInteger) e.a.plus(this, bigInteger);
    }

    @Override // z7.e
    @NotNull
    public BigInteger rem(@NotNull BigInteger bigInteger) {
        return (BigInteger) e.a.rem(this, bigInteger);
    }

    @Override // z7.e
    @NotNull
    public BigInteger times(@NotNull BigInteger bigInteger) {
        return (BigInteger) e.a.times(this, bigInteger);
    }

    @Override // z7.e
    @NotNull
    public BigInteger div(short s10) {
        return (BigInteger) e.a.div((z7.e) this, s10);
    }

    @Override // z7.e
    @NotNull
    public BigInteger minus(short s10) {
        return (BigInteger) e.a.minus((z7.e) this, s10);
    }

    @Override // z7.e
    @NotNull
    public BigInteger plus(short s10) {
        return (BigInteger) e.a.plus((z7.e) this, s10);
    }

    @Override // z7.e
    @NotNull
    public BigInteger rem(short s10) {
        return (BigInteger) e.a.rem((z7.e) this, s10);
    }

    @Override // z7.e
    @NotNull
    public BigInteger times(short s10) {
        return (BigInteger) e.a.times((z7.e) this, s10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BigInteger(long j10) {
        Sign sign;
        long[] jArrMo106fromLongDHQ6RzY = f19450e.mo106fromLongDHQ6RzY(j10);
        Number numberValueOf = Long.valueOf(j10);
        kotlin.reflect.d orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            if (numberValueOf.longValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.longValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            if (numberValueOf.intValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.intValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
            if (numberValueOf.shortValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.shortValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
            if (numberValueOf.byteValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.byteValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else {
            throw new RuntimeException(Intrinsics.stringPlus("Unsupported type ", Reflection.getOrCreateKotlinClass(Long.class)));
        }
        this(jArrMo106fromLongDHQ6RzY, sign, null);
    }

    @Override // z7.a
    @NotNull
    public BigInteger pow(long j10) {
        if (j10 >= 0) {
            BigInteger bigInteger = f19451f;
            if (Intrinsics.areEqual(this, bigInteger)) {
                return bigInteger;
            }
            BigInteger bigInteger2 = f19452g;
            if (Intrinsics.areEqual(this, bigInteger2)) {
                return bigInteger2;
            }
            Sign sign = this.f19457b;
            Sign sign2 = Sign.NEGATIVE;
            if (sign != sign2 || j10 % ((long) 2) == 0) {
                sign2 = Sign.POSITIVE;
            }
            return new BigInteger(f19450e.mo143powGERUpyg(m4088getMagnitudeY2RjT0g$bignum(), j10), sign2, null);
        }
        throw new ArithmeticException("Negative exponent not supported with BigInteger");
    }

    @NotNull
    public final String times(char c10) {
        if (compareTo(0) >= 0) {
            StringBuilder sb2 = new StringBuilder();
            for (BigInteger bigIntegerDec = this; bigIntegerDec.compareTo(0) > 0; bigIntegerDec = bigIntegerDec.dec()) {
                sb2.append(c10);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
            return string;
        }
        throw new RuntimeException("Char cannot be multiplied with negative number");
    }

    @Override // z7.a
    @NotNull
    public BigInteger pow(int i10) {
        return pow(i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BigInteger(int i10) {
        Sign sign;
        long[] jArrMo105fromIntDHQ6RzY = f19450e.mo105fromIntDHQ6RzY(i10);
        Number numberValueOf = Integer.valueOf(i10);
        kotlin.reflect.d orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            if (numberValueOf.longValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.longValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            if (numberValueOf.intValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.intValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
            if (numberValueOf.shortValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.shortValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
            if (numberValueOf.byteValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.byteValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else {
            throw new RuntimeException(Intrinsics.stringPlus("Unsupported type ", Reflection.getOrCreateKotlinClass(Integer.class)));
        }
        this(jArrMo105fromIntDHQ6RzY, sign, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BigInteger(short s10) {
        Sign sign;
        long[] jArrMo107fromShortDHQ6RzY = f19450e.mo107fromShortDHQ6RzY(s10);
        Number numberValueOf = Short.valueOf(s10);
        kotlin.reflect.d orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Short.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            if (numberValueOf.longValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.longValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            if (numberValueOf.intValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.intValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
            if (numberValueOf.shortValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.shortValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
            if (numberValueOf.byteValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.byteValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else {
            throw new RuntimeException(Intrinsics.stringPlus("Unsupported type ", Reflection.getOrCreateKotlinClass(Short.class)));
        }
        this(jArrMo107fromShortDHQ6RzY, sign, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BigInteger(byte b10) {
        Sign sign;
        long[] jArrMo103fromByteDHQ6RzY = f19450e.mo103fromByteDHQ6RzY(b10);
        Number numberValueOf = Byte.valueOf(b10);
        kotlin.reflect.d orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Byte.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            if (numberValueOf.longValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.longValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            if (numberValueOf.intValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.intValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
            if (numberValueOf.shortValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.shortValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
            if (numberValueOf.byteValue() < 0) {
                sign = Sign.NEGATIVE;
            } else {
                sign = numberValueOf.byteValue() > 0 ? Sign.POSITIVE : Sign.ZERO;
            }
        } else {
            throw new RuntimeException(Intrinsics.stringPlus("Unsupported type ", Reflection.getOrCreateKotlinClass(Byte.class)));
        }
        this(jArrMo103fromByteDHQ6RzY, sign, null);
    }
}
