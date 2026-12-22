package com.ionspin.kotlin.bignum.integer;

import kotlin.Pair;
import kotlin.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface b {
    @NotNull
    /* JADX INFO: renamed from: add-j68ebKY */
    long[] mo65addj68ebKY(@NotNull long[] jArr, @NotNull long[] jArr2);

    @NotNull
    /* JADX INFO: renamed from: and-j68ebKY */
    long[] mo67andj68ebKY(@NotNull long[] jArr, @NotNull long[] jArr2);

    /* JADX INFO: renamed from: bitAt-tBf0fek */
    boolean mo76bitAttBf0fek(@NotNull long[] jArr, long j10);

    /* JADX INFO: renamed from: bitLength-QwZRm1k */
    int mo77bitLengthQwZRm1k(@NotNull long[] jArr);

    /* JADX INFO: renamed from: compare-GR1PJdc */
    int mo82compareGR1PJdc(@NotNull long[] jArr, @NotNull long[] jArr2);

    @NotNull
    /* JADX INFO: renamed from: divide-GR1PJdc */
    Pair<s, s> mo96divideGR1PJdc(@NotNull long[] jArr, @NotNull long[] jArr2);

    @NotNull
    /* JADX INFO: renamed from: fromByte-DHQ6RzY */
    long[] mo103fromByteDHQ6RzY(byte b10);

    @NotNull
    /* JADX INFO: renamed from: fromByteArray-DHQ6RzY */
    long[] mo104fromByteArrayDHQ6RzY(@NotNull byte[] bArr);

    @NotNull
    /* JADX INFO: renamed from: fromInt-DHQ6RzY */
    long[] mo105fromIntDHQ6RzY(int i10);

    @NotNull
    /* JADX INFO: renamed from: fromLong-DHQ6RzY */
    long[] mo106fromLongDHQ6RzY(long j10);

    @NotNull
    /* JADX INFO: renamed from: fromShort-DHQ6RzY */
    long[] mo107fromShortDHQ6RzY(short s10);

    @NotNull
    /* JADX INFO: renamed from: fromUByte-ab45Ak8 */
    long[] mo108fromUByteab45Ak8(byte b10);

    @NotNull
    /* JADX INFO: renamed from: fromUByteArray-S4Jqe-A */
    long[] mo109fromUByteArrayS4JqeA(@NotNull byte[] bArr);

    @NotNull
    /* JADX INFO: renamed from: fromUInt-kOc6_GI */
    long[] mo110fromUIntkOc6_GI(int i10);

    @NotNull
    /* JADX INFO: renamed from: fromULong--GCcj4Q */
    long[] mo111fromULongGCcj4Q(long j10);

    @NotNull
    /* JADX INFO: renamed from: fromUShort-jOPi9CM */
    long[] mo112fromUShortjOPi9CM(short s10);

    @NotNull
    /* JADX INFO: renamed from: gcd-j68ebKY */
    long[] mo113gcdj68ebKY(@NotNull long[] jArr, @NotNull long[] jArr2);

    int getBasePowerOfTwo();

    @NotNull
    /* JADX INFO: renamed from: getONE-Y2RjT0g */
    long[] mo118getONEY2RjT0g();

    @NotNull
    /* JADX INFO: renamed from: getTEN-Y2RjT0g */
    long[] mo121getTENY2RjT0g();

    @NotNull
    /* JADX INFO: renamed from: getTWO-Y2RjT0g */
    long[] mo122getTWOY2RjT0g();

    @NotNull
    /* JADX INFO: renamed from: getZERO-Y2RjT0g */
    long[] mo123getZEROY2RjT0g();

    @NotNull
    long[] get_emitLongArray();

    @NotNull
    /* JADX INFO: renamed from: multiply-j68ebKY */
    long[] mo130multiplyj68ebKY(@NotNull long[] jArr, @NotNull long[] jArr2);

    @NotNull
    /* JADX INFO: renamed from: not-JIhQxVY */
    long[] mo133notJIhQxVY(@NotNull long[] jArr);

    /* JADX INFO: renamed from: numberOfDecimalDigits-QwZRm1k */
    long mo134numberOfDecimalDigitsQwZRm1k(@NotNull long[] jArr);

    /* JADX INFO: renamed from: numberOfLeadingZerosInAWord-VKZWuLQ */
    int mo136numberOfLeadingZerosInAWordVKZWuLQ(long j10);

    @NotNull
    /* JADX INFO: renamed from: or-j68ebKY */
    long[] mo139orj68ebKY(@NotNull long[] jArr, @NotNull long[] jArr2);

    @NotNull
    /* JADX INFO: renamed from: parseForBase-_llDaS8 */
    long[] mo140parseForBase_llDaS8(@NotNull String str, int i10);

    @NotNull
    /* JADX INFO: renamed from: pow-GERUpyg */
    long[] mo143powGERUpyg(@NotNull long[] jArr, long j10);

    @NotNull
    /* JADX INFO: renamed from: reciprocal-QwZRm1k */
    Pair<s, s> mo145reciprocalQwZRm1k(@NotNull long[] jArr);

    @NotNull
    /* JADX INFO: renamed from: setBitAt-v3PXmpk */
    long[] mo150setBitAtv3PXmpk(@NotNull long[] jArr, long j10, boolean z10);

    @NotNull
    /* JADX INFO: renamed from: shiftLeft-GERUpyg */
    long[] mo151shiftLeftGERUpyg(@NotNull long[] jArr, int i10);

    @NotNull
    /* JADX INFO: renamed from: shiftRight-GERUpyg */
    long[] mo152shiftRightGERUpyg(@NotNull long[] jArr, int i10);

    @NotNull
    /* JADX INFO: renamed from: sqrt-QwZRm1k */
    Pair<s, s> mo155sqrtQwZRm1k(@NotNull long[] jArr);

    @NotNull
    /* JADX INFO: renamed from: subtract-j68ebKY */
    long[] mo157subtractj68ebKY(@NotNull long[] jArr, @NotNull long[] jArr2);

    @NotNull
    /* JADX INFO: renamed from: toByteArray-QwZRm1k */
    byte[] mo162toByteArrayQwZRm1k(@NotNull long[] jArr);

    @NotNull
    /* JADX INFO: renamed from: toString-tBf0fek */
    String mo163toStringtBf0fek(@NotNull long[] jArr, int i10);

    @NotNull
    /* JADX INFO: renamed from: toUByteArray-cMszsnM */
    byte[] mo164toUByteArraycMszsnM(@NotNull long[] jArr);

    /* JADX INFO: renamed from: trailingZeroBits-QwZRm1k */
    int mo167trailingZeroBitsQwZRm1k(@NotNull long[] jArr);

    @NotNull
    /* JADX INFO: renamed from: xor-j68ebKY */
    long[] mo169xorj68ebKY(@NotNull long[] jArr, @NotNull long[] jArr2);
}
