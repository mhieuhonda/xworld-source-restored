package b8;

import com.ionspin.kotlin.bignum.integer.BigInteger;
import com.ionspin.kotlin.bignum.integer.Sign;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import z7.a;
import z7.d;
import z7.e;
import z7.f;
import z7.g;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements z7.a, e, g, d {

    @NotNull
    public static final C0243a Companion = new C0243a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f16142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.InterfaceC0717a f16143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BigInteger f16144c;

    /* JADX INFO: renamed from: b8.a$a, reason: collision with other inner class name */
    public static final class C0243a {

        /* JADX INFO: renamed from: b8.a$a$a, reason: collision with other inner class name */
        public static final class C0244a implements a.InterfaceC0717a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a f16145a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final a f16146b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final a f16147c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final a f16148d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ BigInteger f16149e;

            /* JADX INFO: renamed from: b8.a$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C0245a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Sign.valuesCustom().length];
                    iArr[Sign.POSITIVE.ordinal()] = 1;
                    iArr[Sign.NEGATIVE.ordinal()] = 2;
                    iArr[Sign.ZERO.ordinal()] = 3;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public C0244a(BigInteger bigInteger) {
                this.f16149e = bigInteger;
                BigInteger.c cVar = BigInteger.Companion;
                DefaultConstructorMarker defaultConstructorMarker = null;
                this.f16145a = new a(cVar.getZERO(), bigInteger, this, defaultConstructorMarker);
                this.f16146b = new a(cVar.getONE(), bigInteger, this, defaultConstructorMarker);
                this.f16147c = new a(cVar.getTWO(), bigInteger, this, defaultConstructorMarker);
                this.f16148d = new a(cVar.getTEN(), bigInteger, this, defaultConstructorMarker);
            }

            public final BigInteger a(BigInteger bigInteger) {
                BigInteger bigInteger2 = (BigInteger) bigInteger.rem((z7.a) this.f16149e);
                int i10 = C0245a.$EnumSwitchMapping$0[bigInteger2.getSign$bignum().ordinal()];
                if (i10 == 1) {
                    return bigInteger2;
                }
                if (i10 == 2) {
                    return (BigInteger) bigInteger2.plus((z7.a) this.f16149e);
                }
                if (i10 == 3) {
                    return BigInteger.Companion.getZERO();
                }
                throw new NoWhenBranchMatchedException();
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a fromBigInteger(@NotNull BigInteger bigInteger) {
                Intrinsics.checkNotNullParameter(bigInteger, "bigInteger");
                return new a(a(bigInteger), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a fromByte(byte b10) {
                return new a(a(BigInteger.Companion.fromByte(b10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a fromInt(int i10) {
                return new a(a(BigInteger.Companion.fromInt(i10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a fromLong(long j10) {
                return new a(a(BigInteger.Companion.fromLong(j10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a fromShort(short s10) {
                return new a(a(BigInteger.Companion.fromShort(s10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            /* JADX INFO: renamed from: fromUByte-7apg3OU, reason: not valid java name */
            public a mo3838fromUByte7apg3OU(byte b10) {
                return new a(a(BigInteger.Companion.mo3838fromUByte7apg3OU(b10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            /* JADX INFO: renamed from: fromUInt-WZ4Q5Ns, reason: not valid java name */
            public a mo3839fromUIntWZ4Q5Ns(int i10) {
                return new a(a(BigInteger.Companion.mo3839fromUIntWZ4Q5Ns(i10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            /* JADX INFO: renamed from: fromULong-VKZWuLQ, reason: not valid java name */
            public a mo3840fromULongVKZWuLQ(long j10) {
                return new a(a(BigInteger.Companion.mo3840fromULongVKZWuLQ(j10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            /* JADX INFO: renamed from: fromUShort-xj2QHRw, reason: not valid java name */
            public a mo3841fromUShortxj2QHRw(short s10) {
                return new a(a(BigInteger.Companion.mo3841fromUShortxj2QHRw(s10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a getONE() {
                return this.f16146b;
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a getTEN() {
                return this.f16148d;
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a getTWO() {
                return this.f16147c;
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a getZERO() {
                return this.f16145a;
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a parseString(@NotNull String string, int i10) {
                Intrinsics.checkNotNullParameter(string, "string");
                return new a(a(BigInteger.Companion.parseString(string, i10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a tryFromDouble(double d10, boolean z10) {
                return new a(a(BigInteger.Companion.tryFromDouble(d10, z10)), this.f16149e, this, null);
            }

            @Override // z7.a.InterfaceC0717a
            @NotNull
            public a tryFromFloat(float f10, boolean z10) {
                return new a(a(BigInteger.Companion.tryFromFloat(f10, z10)), this.f16149e, this, null);
            }
        }

        public /* synthetic */ C0243a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a.InterfaceC0717a creatorForModulo(long j10) {
            return creatorForModulo(BigInteger.Companion.fromLong(j10));
        }

        @NotNull
        /* JADX INFO: renamed from: creatorForModulo-7apg3OU, reason: not valid java name */
        public final a.InterfaceC0717a m3834creatorForModulo7apg3OU(byte b10) {
            return creatorForModulo(BigInteger.Companion.mo3838fromUByte7apg3OU(b10));
        }

        @NotNull
        /* JADX INFO: renamed from: creatorForModulo-VKZWuLQ, reason: not valid java name */
        public final a.InterfaceC0717a m3835creatorForModuloVKZWuLQ(long j10) {
            return creatorForModulo(BigInteger.Companion.mo3840fromULongVKZWuLQ(j10));
        }

        @NotNull
        /* JADX INFO: renamed from: creatorForModulo-WZ4Q5Ns, reason: not valid java name */
        public final a.InterfaceC0717a m3836creatorForModuloWZ4Q5Ns(int i10) {
            return creatorForModulo(BigInteger.Companion.mo3839fromUIntWZ4Q5Ns(i10));
        }

        @NotNull
        /* JADX INFO: renamed from: creatorForModulo-xj2QHRw, reason: not valid java name */
        public final a.InterfaceC0717a m3837creatorForModuloxj2QHRw(short s10) {
            return creatorForModulo(BigInteger.Companion.mo3841fromUShortxj2QHRw(s10));
        }

        public C0243a() {
        }

        @NotNull
        public final a.InterfaceC0717a creatorForModulo(int i10) {
            return creatorForModulo(BigInteger.Companion.fromInt(i10));
        }

        @NotNull
        public final a.InterfaceC0717a creatorForModulo(short s10) {
            return creatorForModulo(BigInteger.Companion.fromShort(s10));
        }

        @NotNull
        public final a.InterfaceC0717a creatorForModulo(byte b10) {
            return creatorForModulo(BigInteger.Companion.fromByte(b10));
        }

        @NotNull
        public final a.InterfaceC0717a creatorForModulo(@NotNull BigInteger modulo) {
            Intrinsics.checkNotNullParameter(modulo, "modulo");
            return new C0244a(modulo);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Sign.valuesCustom().length];
            iArr[Sign.POSITIVE.ordinal()] = 1;
            iArr[Sign.NEGATIVE.ordinal()] = 2;
            iArr[Sign.ZERO.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ a(BigInteger bigInteger, BigInteger bigInteger2, a.InterfaceC0717a interfaceC0717a, DefaultConstructorMarker defaultConstructorMarker) {
        this(bigInteger, bigInteger2, interfaceC0717a);
    }

    public static /* synthetic */ String toStringWithModulo$default(a aVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 10;
        }
        return aVar.toStringWithModulo(i10);
    }

    public final void a(a aVar) {
        if (Intrinsics.areEqual(this.f16142a, aVar.f16142a)) {
            return;
        }
        throw new RuntimeException("Different moduli! This " + this.f16142a + "\n Other " + aVar.f16142a);
    }

    public final void b(a aVar) {
        if (!Intrinsics.areEqual(aVar.f16144c.gcd(this.f16142a), BigInteger.Companion.getONE())) {
            throw new ArithmeticException("BigInteger is not invertible. Operand and modulus are not relatively prime (coprime)");
        }
    }

    @Override // z7.g
    public byte byteValue(boolean z10) {
        if (!z10 || this.f16144c.compareTo(p.m4971boximpl(p.m4972constructorimpl(127))) <= 0) {
            return this.f16144c.byteValue(z10);
        }
        throw new ArithmeticException("Cannot convert to byte and provide exact value");
    }

    public final boolean checkIfDivisibleBoolean$bignum(@NotNull a first, @NotNull a second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return Intrinsics.areEqual(second.f16144c.gcd(first.f16142a), BigInteger.Companion.getONE());
    }

    public final int compare(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        a(other);
        return this.f16144c.compareTo(other.f16144c);
    }

    @Override // z7.a
    public int compareTo(@NotNull Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof a) {
            return compare((a) other);
        }
        if (other instanceof BigInteger) {
            return this.f16144c.compare((BigInteger) other);
        }
        if (other instanceof Long) {
            return compare((a) this.f16143b.fromLong(((Number) other).longValue()));
        }
        if (other instanceof Integer) {
            return compare((a) this.f16143b.fromInt(((Number) other).intValue()));
        }
        if (other instanceof Short) {
            return compare((a) this.f16143b.fromShort(((Number) other).shortValue()));
        }
        if (other instanceof Byte) {
            return compare((a) this.f16143b.fromByte(((Number) other).byteValue()));
        }
        throw new RuntimeException(Intrinsics.stringPlus("Invalid comparison type for BigInteger: ", other));
    }

    @Override // z7.e
    @NotNull
    public a div(byte b10) {
        return (a) e.a.div((e) this, b10);
    }

    @NotNull
    public final f divrem(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        Pair<a, a> pairDivideAndRemainder = divideAndRemainder(other);
        return new f(pairDivideAndRemainder.getFirst(), pairDivideAndRemainder.getSecond());
    }

    @Override // z7.g
    public double doubleValue(boolean z10) {
        return g.a.doubleValue$default(this.f16144c, false, 1, null);
    }

    @Override // z7.a
    public boolean equals(Object obj) {
        return obj != null && compareTo(obj) == 0;
    }

    @Override // z7.g
    public float floatValue(boolean z10) {
        return g.a.floatValue$default(this.f16144c, false, 1, null);
    }

    @Override // z7.a, z7.e
    @NotNull
    public a.InterfaceC0717a getCreator() {
        return this.f16143b;
    }

    @NotNull
    public final BigInteger getModulus() {
        return this.f16142a;
    }

    @NotNull
    public final BigInteger getResidue() {
        return this.f16144c;
    }

    @Override // z7.g
    public int intValue(boolean z10) {
        if (!z10 || this.f16144c.compareTo(p.m4971boximpl(p.m4972constructorimpl(Integer.MAX_VALUE))) <= 0) {
            return this.f16144c.intValue(z10);
        }
        throw new ArithmeticException("Cannot convert to int and provide exact value");
    }

    @NotNull
    public final a inverse() {
        return new a(this.f16144c.modInverse(this.f16142a), this.f16142a, this.f16143b);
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
        return this.f16144c.isZero();
    }

    @Override // z7.g
    public long longValue(boolean z10) {
        if (!z10 || this.f16144c.compareTo(p.m4971boximpl(p.m4972constructorimpl((int) LongCompanionObject.MAX_VALUE))) <= 0) {
            return this.f16144c.longValue(z10);
        }
        throw new ArithmeticException("Cannot convert to long and provide exact value");
    }

    @Override // z7.e
    @NotNull
    public a minus(byte b10) {
        return (a) e.a.minus((e) this, b10);
    }

    @Override // z7.a
    public long numberOfDecimalDigits() {
        return this.f16144c.numberOfDecimalDigits();
    }

    @Override // z7.e
    @NotNull
    public a plus(byte b10) {
        return (a) e.a.plus((e) this, b10);
    }

    @Override // z7.e
    @NotNull
    public a rem(byte b10) {
        return (a) e.a.rem((e) this, b10);
    }

    @Override // z7.a
    public void secureOverwrite() {
        this.f16144c.secureOverwrite();
    }

    @Override // z7.g
    public short shortValue(boolean z10) {
        if (!z10 || this.f16144c.compareTo(p.m4971boximpl(p.m4972constructorimpl(32767))) <= 0) {
            return this.f16144c.shortValue(z10);
        }
        throw new ArithmeticException("Cannot convert to short and provide exact value");
    }

    @Override // z7.a
    public int signum() {
        return this.f16144c.signum();
    }

    @Override // z7.e
    @NotNull
    public a times(byte b10) {
        return (a) e.a.times((e) this, b10);
    }

    @NotNull
    public final BigInteger toBigInteger() {
        return this.f16144c;
    }

    @Override // z7.d
    @NotNull
    public byte[] toByteArray() {
        return this.f16144c.toByteArray();
    }

    @Override // z7.a
    @NotNull
    public String toString() {
        return this.f16144c.toString();
    }

    @NotNull
    public final String toStringWithModulo(int i10) {
        return this.f16144c.toString(i10) + " mod " + this.f16142a.toString(i10);
    }

    @Override // z7.d
    @NotNull
    /* JADX INFO: renamed from: toUByteArray-TcUX1vc, reason: not valid java name */
    public byte[] mo3829toUByteArrayTcUX1vc() {
        return this.f16144c.mo3829toUByteArrayTcUX1vc();
    }

    @Override // z7.g
    /* JADX INFO: renamed from: ubyteValue-Wa3L5BU, reason: not valid java name */
    public byte mo3830ubyteValueWa3L5BU(boolean z10) {
        if (!z10 || this.f16144c.compareTo(p.m4971boximpl(p.m4972constructorimpl(255))) <= 0) {
            return this.f16144c.mo3830ubyteValueWa3L5BU(z10);
        }
        throw new ArithmeticException("Cannot convert to unsigned byte and provide exact value");
    }

    @Override // z7.g
    /* JADX INFO: renamed from: uintValue-OGnWXxg, reason: not valid java name */
    public int mo3831uintValueOGnWXxg(boolean z10) {
        if (!z10 || this.f16144c.compareTo(p.m4971boximpl(-1)) <= 0) {
            return this.f16144c.mo3831uintValueOGnWXxg(z10);
        }
        throw new ArithmeticException("Cannot convert to unsigned int and provide exact value");
    }

    @Override // z7.g
    /* JADX INFO: renamed from: ulongValue-I7RO_PI, reason: not valid java name */
    public long mo3832ulongValueI7RO_PI(boolean z10) {
        if (!z10 || this.f16144c.compareTo(p.m4971boximpl(p.m4972constructorimpl((int) (-1)))) <= 0) {
            return this.f16144c.mo3832ulongValueI7RO_PI(z10);
        }
        throw new ArithmeticException("Cannot convert to unsigned long and provide exact value");
    }

    @Override // z7.g
    /* JADX INFO: renamed from: ushortValue-BwKQO78, reason: not valid java name */
    public short mo3833ushortValueBwKQO78(boolean z10) {
        if (!z10 || this.f16144c.compareTo(p.m4971boximpl(p.m4972constructorimpl(65535))) <= 0) {
            return this.f16144c.mo3833ushortValueBwKQO78(z10);
        }
        throw new ArithmeticException("Cannot convert to unsigned short and provide exact value");
    }

    public a(BigInteger bigInteger, BigInteger bigInteger2, a.InterfaceC0717a interfaceC0717a) {
        this.f16142a = bigInteger2;
        this.f16143b = interfaceC0717a;
        int i10 = b.$EnumSwitchMapping$0[bigInteger.getSign$bignum().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                bigInteger = (BigInteger) bigInteger.plus((z7.a) bigInteger2);
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                bigInteger = BigInteger.Companion.getZERO();
            }
        }
        this.f16144c = bigInteger;
        if (bigInteger2.getSign$bignum() == Sign.NEGATIVE) {
            throw new ArithmeticException("Modulus must be a positive number");
        }
    }

    @Override // z7.a
    @NotNull
    public a abs() {
        return this;
    }

    @Override // z7.a
    @NotNull
    public a add(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        a(other);
        return new a((BigInteger) ((BigInteger) this.f16144c.plus((z7.a) other.f16144c)).rem((z7.a) this.f16142a), this.f16142a, this.f16143b);
    }

    @Override // z7.e
    @NotNull
    public a div(int i10) {
        return (a) e.a.div((e) this, i10);
    }

    @Override // z7.a
    @NotNull
    public a divide(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        a(other);
        return new a((BigInteger) ((BigInteger) other.f16144c.modInverse(this.f16142a).times((z7.a) this.f16144c)).rem((z7.a) this.f16142a), this.f16142a, this.f16143b);
    }

    @Override // z7.a
    @NotNull
    public Pair<a, a> divideAndRemainder(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        a(other);
        b(other);
        BigInteger.d dVarDivrem = this.f16144c.divrem(other.f16144c);
        return new Pair<>(new a((BigInteger) dVarDivrem.getQuotient().rem((z7.a) this.f16142a), this.f16142a, this.f16143b), new a((BigInteger) dVarDivrem.getRemainder().rem((z7.a) this.f16142a), this.f16142a, this.f16143b));
    }

    @Override // z7.e
    @NotNull
    public a getInstance() {
        return this;
    }

    @Override // z7.e
    @NotNull
    public a minus(int i10) {
        return (a) e.a.minus((e) this, i10);
    }

    @Override // z7.a
    @NotNull
    public a multiply(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        a(other);
        return new a((BigInteger) ((BigInteger) this.f16144c.times((z7.a) other.f16144c)).rem((z7.a) this.f16142a), this.f16142a, this.f16143b);
    }

    @Override // z7.a
    @NotNull
    public a negate() {
        return this;
    }

    @Override // z7.e
    @NotNull
    public a plus(int i10) {
        return (a) e.a.plus((e) this, i10);
    }

    @Override // z7.e
    @NotNull
    public a rem(int i10) {
        return (a) e.a.rem((e) this, i10);
    }

    @Override // z7.a
    @NotNull
    public a remainder(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        a(other);
        b(other);
        return new a((BigInteger) ((BigInteger) this.f16144c.rem((z7.a) other.f16144c)).rem((z7.a) this.f16142a), this.f16142a, this.f16143b);
    }

    @Override // z7.a
    @NotNull
    public a subtract(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        a(other);
        return new a((BigInteger) ((BigInteger) this.f16144c.minus((z7.a) other.f16144c)).rem((z7.a) this.f16142a), this.f16142a, this.f16143b);
    }

    @Override // z7.e
    @NotNull
    public a times(int i10) {
        return (a) e.a.times((e) this, i10);
    }

    @Override // z7.a
    @NotNull
    public String toString(int i10) {
        return this.f16144c.toString(i10);
    }

    @Override // z7.a
    @NotNull
    public a unaryMinus() {
        return negate();
    }

    @Override // z7.e
    @NotNull
    public a div(long j10) {
        return (a) e.a.div(this, j10);
    }

    @Override // z7.e
    @NotNull
    public a minus(long j10) {
        return (a) e.a.minus(this, j10);
    }

    @Override // z7.e
    @NotNull
    public a plus(long j10) {
        return (a) e.a.plus(this, j10);
    }

    @NotNull
    public final a pow(@NotNull a exponent) {
        Intrinsics.checkNotNullParameter(exponent, "exponent");
        return pow(exponent.f16144c);
    }

    @Override // z7.e
    @NotNull
    public a rem(long j10) {
        return (a) e.a.rem(this, j10);
    }

    @Override // z7.e
    @NotNull
    public a times(long j10) {
        return (a) e.a.times(this, j10);
    }

    @Override // z7.e
    @NotNull
    public a div(@NotNull a aVar) {
        return (a) e.a.div(this, aVar);
    }

    @Override // z7.e
    @NotNull
    public a minus(@NotNull a aVar) {
        return (a) e.a.minus(this, aVar);
    }

    @Override // z7.e
    @NotNull
    public a plus(@NotNull a aVar) {
        return (a) e.a.plus(this, aVar);
    }

    @NotNull
    public final a pow(@NotNull BigInteger exponent) {
        Intrinsics.checkNotNullParameter(exponent, "exponent");
        BigInteger bigInteger = this.f16142a;
        BigInteger.c cVar = BigInteger.Companion;
        if (Intrinsics.areEqual(bigInteger, cVar.getONE())) {
            return (a) this.f16143b.getZERO();
        }
        BigInteger one = cVar.getONE();
        BigInteger bigInteger2 = this.f16144c;
        while (exponent.compareTo(0) > 0) {
            if (Intrinsics.areEqual(exponent.rem(2), BigInteger.Companion.getONE())) {
                one = (BigInteger) ((BigInteger) one.times((z7.a) bigInteger2)).rem((z7.a) this.f16142a);
            }
            exponent = exponent.shr(1);
            bigInteger2 = (BigInteger) bigInteger2.pow(2).rem((z7.a) this.f16142a);
        }
        return new a(one, this.f16142a, this.f16143b);
    }

    @Override // z7.e
    @NotNull
    public a rem(short s10) {
        return (a) e.a.rem((e) this, s10);
    }

    @Override // z7.e
    @NotNull
    public a times(@NotNull a aVar) {
        return (a) e.a.times(this, aVar);
    }

    @Override // z7.e
    @NotNull
    public a div(short s10) {
        return (a) e.a.div((e) this, s10);
    }

    @Override // z7.e
    @NotNull
    public a minus(short s10) {
        return (a) e.a.minus((e) this, s10);
    }

    @Override // z7.e
    @NotNull
    public a plus(short s10) {
        return (a) e.a.plus((e) this, s10);
    }

    @Override // z7.e
    @NotNull
    public a times(short s10) {
        return (a) e.a.times((e) this, s10);
    }

    @Override // z7.e
    @NotNull
    public a rem(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return remainder(other);
    }

    @Override // z7.a
    @NotNull
    public a pow(long j10) {
        return new a((BigInteger) this.f16144c.pow(j10).rem((z7.a) this.f16142a), this.f16142a, this.f16143b);
    }

    @Override // z7.a
    @NotNull
    public a pow(int i10) {
        return new a((BigInteger) this.f16144c.pow(i10).rem((z7.a) this.f16142a), this.f16142a, this.f16143b);
    }
}
