package com.ionspin.kotlin.bignum.integer;

import com.ionspin.kotlin.bignum.Endianness;
import kotlin.Pair;
import kotlin.n;
import kotlin.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    @NotNull
    /* JADX INFO: renamed from: add-0-0sMy4, reason: not valid java name */
    int[] mo4091add00sMy4(@NotNull int[] iArr, @NotNull int[] iArr2);

    @NotNull
    /* JADX INFO: renamed from: and-0-0sMy4, reason: not valid java name */
    int[] mo4092and00sMy4(@NotNull int[] iArr, @NotNull int[] iArr2);

    /* JADX INFO: renamed from: bitAt-LpG4sQ0, reason: not valid java name */
    boolean mo4093bitAtLpG4sQ0(@NotNull int[] iArr, long j10);

    /* JADX INFO: renamed from: bitLength--ajY-9A, reason: not valid java name */
    int mo4094bitLengthajY9A(@NotNull int[] iArr);

    /* JADX INFO: renamed from: compare-Ynv0uTE, reason: not valid java name */
    int mo4095compareYnv0uTE(@NotNull int[] iArr, @NotNull int[] iArr2);

    @NotNull
    /* JADX INFO: renamed from: divide-Ynv0uTE, reason: not valid java name */
    Pair<q, q> mo4096divideYnv0uTE(@NotNull int[] iArr, @NotNull int[] iArr2);

    @NotNull
    /* JADX INFO: renamed from: fromByte-g_c56RQ, reason: not valid java name */
    int[] mo4097fromByteg_c56RQ(byte b10);

    @NotNull
    Pair<q, Sign> fromByteArray(@NotNull byte[] bArr);

    @NotNull
    /* JADX INFO: renamed from: fromInt-g_c56RQ, reason: not valid java name */
    int[] mo4098fromIntg_c56RQ(int i10);

    @NotNull
    /* JADX INFO: renamed from: fromLong-g_c56RQ, reason: not valid java name */
    int[] mo4099fromLongg_c56RQ(long j10);

    @NotNull
    /* JADX INFO: renamed from: fromShort-g_c56RQ, reason: not valid java name */
    int[] mo4100fromShortg_c56RQ(short s10);

    @NotNull
    /* JADX INFO: renamed from: fromUByte-W6sApTE, reason: not valid java name */
    int[] mo4101fromUByteW6sApTE(byte b10);

    @NotNull
    /* JADX INFO: renamed from: fromUByteArray-GBYM_sE, reason: not valid java name */
    Pair<q, Sign> mo4102fromUByteArrayGBYM_sE(@NotNull byte[] bArr);

    @NotNull
    /* JADX INFO: renamed from: fromUInt-Ezf8eIQ, reason: not valid java name */
    int[] mo4103fromUIntEzf8eIQ(int i10);

    @NotNull
    /* JADX INFO: renamed from: fromULong-owt3UmA, reason: not valid java name */
    int[] mo4104fromULongowt3UmA(long j10);

    @NotNull
    /* JADX INFO: renamed from: fromUShort-y3OBVxU, reason: not valid java name */
    int[] mo4105fromUShorty3OBVxU(short s10);

    @NotNull
    /* JADX INFO: renamed from: gcd-0-0sMy4, reason: not valid java name */
    int[] mo4106gcd00sMy4(@NotNull int[] iArr, @NotNull int[] iArr2);

    int getBasePowerOfTwo();

    @NotNull
    /* JADX INFO: renamed from: getONE--hP7Qyg, reason: not valid java name */
    int[] mo4107getONEhP7Qyg();

    @NotNull
    /* JADX INFO: renamed from: getTEN--hP7Qyg, reason: not valid java name */
    int[] mo4108getTENhP7Qyg();

    @NotNull
    /* JADX INFO: renamed from: getTWO--hP7Qyg, reason: not valid java name */
    int[] mo4109getTWOhP7Qyg();

    @NotNull
    /* JADX INFO: renamed from: getZERO--hP7Qyg, reason: not valid java name */
    int[] mo4110getZEROhP7Qyg();

    @NotNull
    int[] get_emitIntArray();

    @NotNull
    /* JADX INFO: renamed from: multiply-0-0sMy4, reason: not valid java name */
    int[] mo4111multiply00sMy4(@NotNull int[] iArr, @NotNull int[] iArr2);

    @NotNull
    /* JADX INFO: renamed from: not-hkIa6DI, reason: not valid java name */
    int[] mo4112nothkIa6DI(@NotNull int[] iArr);

    /* JADX INFO: renamed from: numberOfDecimalDigits--ajY-9A, reason: not valid java name */
    long mo4113numberOfDecimalDigitsajY9A(@NotNull int[] iArr);

    /* JADX INFO: renamed from: numberOfLeadingZerosInAWord-WZ4Q5Ns, reason: not valid java name */
    int mo4114numberOfLeadingZerosInAWordWZ4Q5Ns(int i10);

    @NotNull
    /* JADX INFO: renamed from: or-0-0sMy4, reason: not valid java name */
    int[] mo4115or00sMy4(@NotNull int[] iArr, @NotNull int[] iArr2);

    @NotNull
    /* JADX INFO: renamed from: parseForBase-g-PCqec, reason: not valid java name */
    int[] mo4116parseForBasegPCqec(@NotNull String str, int i10);

    @NotNull
    /* JADX INFO: renamed from: pow-Wj2uyrI, reason: not valid java name */
    int[] mo4117powWj2uyrI(@NotNull int[] iArr, long j10);

    @NotNull
    /* JADX INFO: renamed from: reciprocal--ajY-9A, reason: not valid java name */
    Pair<q, q> mo4118reciprocalajY9A(@NotNull int[] iArr);

    @NotNull
    /* JADX INFO: renamed from: setBitAt-WiAKJ7k, reason: not valid java name */
    int[] mo4119setBitAtWiAKJ7k(@NotNull int[] iArr, long j10, boolean z10);

    @NotNull
    /* JADX INFO: renamed from: shiftLeft-Wj2uyrI, reason: not valid java name */
    int[] mo4120shiftLeftWj2uyrI(@NotNull int[] iArr, int i10);

    @NotNull
    /* JADX INFO: renamed from: shiftRight-Wj2uyrI, reason: not valid java name */
    int[] mo4121shiftRightWj2uyrI(@NotNull int[] iArr, int i10);

    @NotNull
    /* JADX INFO: renamed from: sqrt--ajY-9A, reason: not valid java name */
    Pair<q, q> mo4122sqrtajY9A(@NotNull int[] iArr);

    @NotNull
    /* JADX INFO: renamed from: subtract-0-0sMy4, reason: not valid java name */
    int[] mo4123subtract00sMy4(@NotNull int[] iArr, @NotNull int[] iArr2);

    @NotNull
    /* JADX INFO: renamed from: toByteArray--ajY-9A, reason: not valid java name */
    byte[] mo4124toByteArrayajY9A(@NotNull int[] iArr);

    @NotNull
    /* JADX INFO: renamed from: toString-LpG4sQ0, reason: not valid java name */
    String mo4125toStringLpG4sQ0(@NotNull int[] iArr, int i10);

    @NotNull
    /* JADX INFO: renamed from: toUByteArray-CMMTdXw, reason: not valid java name */
    byte[] mo4126toUByteArrayCMMTdXw(@NotNull int[] iArr);

    @NotNull
    /* JADX INFO: renamed from: toUIntArrayRepresentedAsTypedUByteArray-LpG4sQ0, reason: not valid java name */
    n[] mo4127toUIntArrayRepresentedAsTypedUByteArrayLpG4sQ0(@NotNull int[] iArr, @NotNull Endianness endianness);

    @NotNull
    /* JADX INFO: renamed from: toUIntArrayRepresentedAsUByteArray-1NjfPbc, reason: not valid java name */
    byte[] mo4128toUIntArrayRepresentedAsUByteArray1NjfPbc(@NotNull int[] iArr, @NotNull Endianness endianness);

    /* JADX INFO: renamed from: trailingZeroBits--ajY-9A, reason: not valid java name */
    int mo4129trailingZeroBitsajY9A(@NotNull int[] iArr);

    @NotNull
    /* JADX INFO: renamed from: xor-0-0sMy4, reason: not valid java name */
    int[] mo4130xor00sMy4(@NotNull int[] iArr, @NotNull int[] iArr2);
}
