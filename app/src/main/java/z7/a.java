package z7;

import com.ionspin.kotlin.bignum.integer.BigInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface a {

    /* JADX INFO: renamed from: z7.a$a, reason: collision with other inner class name */
    public interface InterfaceC0717a {

        /* JADX INFO: renamed from: z7.a$a$a, reason: collision with other inner class name */
        public static final class C0718a {
            public static /* synthetic */ Object parseString$default(InterfaceC0717a interfaceC0717a, String str, int i10, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseString");
                }
                if ((i11 & 2) != 0) {
                    i10 = 10;
                }
                return interfaceC0717a.parseString(str, i10);
            }

            public static /* synthetic */ Object tryFromDouble$default(InterfaceC0717a interfaceC0717a, double d10, boolean z10, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryFromDouble");
                }
                if ((i10 & 2) != 0) {
                    z10 = false;
                }
                return interfaceC0717a.tryFromDouble(d10, z10);
            }

            public static /* synthetic */ Object tryFromFloat$default(InterfaceC0717a interfaceC0717a, float f10, boolean z10, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryFromFloat");
                }
                if ((i10 & 2) != 0) {
                    z10 = false;
                }
                return interfaceC0717a.tryFromFloat(f10, z10);
            }
        }

        Object fromBigInteger(@NotNull BigInteger bigInteger);

        Object fromByte(byte b10);

        Object fromInt(int i10);

        Object fromLong(long j10);

        Object fromShort(short s10);

        /* JADX INFO: renamed from: fromUByte-7apg3OU */
        Object mo3838fromUByte7apg3OU(byte b10);

        /* JADX INFO: renamed from: fromUInt-WZ4Q5Ns */
        Object mo3839fromUIntWZ4Q5Ns(int i10);

        /* JADX INFO: renamed from: fromULong-VKZWuLQ */
        Object mo3840fromULongVKZWuLQ(long j10);

        /* JADX INFO: renamed from: fromUShort-xj2QHRw */
        Object mo3841fromUShortxj2QHRw(short s10);

        Object getONE();

        Object getTEN();

        Object getTWO();

        Object getZERO();

        Object parseString(@NotNull String str, int i10);

        Object tryFromDouble(double d10, boolean z10);

        Object tryFromFloat(float f10, boolean z10);
    }

    public static final class b {
        public static <BigType extends a> boolean isNegative(@NotNull a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "this");
            return aVar.signum() < 0;
        }

        public static <BigType extends a> boolean isPositive(@NotNull a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "this");
            return aVar.signum() > 0;
        }
    }

    public interface c {
        Object max(Object obj, Object obj2);

        Object min(Object obj, Object obj2);
    }

    @NotNull
    a abs();

    @NotNull
    a add(@NotNull a aVar);

    int compareTo(@NotNull Object obj);

    @NotNull
    a divide(@NotNull a aVar);

    @NotNull
    Pair<a, a> divideAndRemainder(@NotNull a aVar);

    boolean equals(Object obj);

    @NotNull
    InterfaceC0717a getCreator();

    boolean isNegative();

    boolean isPositive();

    boolean isZero();

    @NotNull
    a multiply(@NotNull a aVar);

    @NotNull
    a negate();

    long numberOfDecimalDigits();

    @NotNull
    a pow(int i10);

    @NotNull
    a pow(long j10);

    @NotNull
    a remainder(@NotNull a aVar);

    void secureOverwrite();

    int signum();

    @NotNull
    a subtract(@NotNull a aVar);

    @NotNull
    String toString();

    @NotNull
    String toString(int i10);

    @NotNull
    a unaryMinus();
}
