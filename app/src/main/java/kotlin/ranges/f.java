package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.a;
import kotlin.ranges.c;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import yb.l;
import yb.m;

/* JADX INFO: loaded from: classes6.dex */
public class f extends m {
    public static final /* synthetic */ boolean byteRangeContains(yb.e eVar, double d10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(d10);
        if (byteExactOrNull != null) {
            return eVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static final byte coerceAtLeast(byte b10, byte b11) {
        return b10 < b11 ? b11 : b10;
    }

    public static final byte coerceAtMost(byte b10, byte b11) {
        return b10 > b11 ? b11 : b10;
    }

    @NotNull
    public static final <T extends Comparable<? super T>> T coerceIn(@NotNull T t10, T t11, T t12) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        if (t11 == null || t12 == null) {
            if (t11 != null && t10.compareTo(t11) < 0) {
                return t11;
            }
            if (t12 != null && t10.compareTo(t12) > 0) {
                return t12;
            }
        } else {
            if (t11.compareTo(t12) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t12 + " is less than minimum " + t11 + he.e.EXTENSION_SEPARATOR);
            }
            if (t10.compareTo(t11) < 0) {
                return t11;
            }
            if (t10.compareTo(t12) > 0) {
                return t12;
            }
        }
        return t10;
    }

    public static final /* synthetic */ boolean doubleRangeContains(yb.e eVar, byte b10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Double.valueOf(b10));
    }

    @NotNull
    public static final c downTo(int i10, byte b10) {
        return c.INSTANCE.fromClosedRange(i10, b10, -1);
    }

    public static final int first(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (!cVar.isEmpty()) {
            return cVar.getFirst();
        }
        throw new NoSuchElementException("Progression " + cVar + " is empty.");
    }

    public static final Integer firstOrNull(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar.isEmpty()) {
            return null;
        }
        return Integer.valueOf(cVar.getFirst());
    }

    public static final /* synthetic */ boolean floatRangeContains(yb.e eVar, byte b10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Float.valueOf(b10));
    }

    public static final boolean intRangeContains(@NotNull yb.e eVar, byte b10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Integer.valueOf(b10));
    }

    public static final int last(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (!cVar.isEmpty()) {
            return cVar.getLast();
        }
        throw new NoSuchElementException("Progression " + cVar + " is empty.");
    }

    public static final Integer lastOrNull(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar.isEmpty()) {
            return null;
        }
        return Integer.valueOf(cVar.getLast());
    }

    public static final boolean longRangeContains(@NotNull yb.e eVar, byte b10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Long.valueOf(b10));
    }

    public static int random(@NotNull IntRange intRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return kotlin.random.d.nextInt(random, intRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public static final Integer randomOrNull(@NotNull IntRange intRange, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (intRange.isEmpty()) {
            return null;
        }
        return Integer.valueOf(kotlin.random.d.nextInt(random, intRange));
    }

    @NotNull
    public static c reversed(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return c.INSTANCE.fromClosedRange(cVar.getLast(), cVar.getFirst(), -cVar.getStep());
    }

    public static final boolean shortRangeContains(@NotNull yb.e eVar, byte b10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Short.valueOf(b10));
    }

    @NotNull
    public static c step(@NotNull c cVar, int i10) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        m.checkStepIsPositive(i10 > 0, Integer.valueOf(i10));
        c.Companion aVar = c.INSTANCE;
        int first = cVar.getFirst();
        int last = cVar.getLast();
        if (cVar.getStep() <= 0) {
            i10 = -i10;
        }
        return aVar.fromClosedRange(first, last, i10);
    }

    public static final Byte toByteExactOrNull(int i10) {
        if (-128 > i10 || i10 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) i10);
    }

    public static final Integer toIntExactOrNull(long j10) {
        if (-2147483648L > j10 || j10 >= IjkMediaMeta.AV_CH_WIDE_LEFT) {
            return null;
        }
        return Integer.valueOf((int) j10);
    }

    public static final Long toLongExactOrNull(double d10) {
        if (-9.223372036854776E18d > d10 || d10 > 9.223372036854776E18d) {
            return null;
        }
        return Long.valueOf((long) d10);
    }

    public static final Short toShortExactOrNull(int i10) {
        if (-32768 > i10 || i10 >= 32768) {
            return null;
        }
        return Short.valueOf((short) i10);
    }

    @NotNull
    public static final IntRange until(int i10, byte b10) {
        return new IntRange(i10, b10 - 1);
    }

    public static final /* synthetic */ boolean byteRangeContains(yb.e eVar, float f10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(f10);
        if (byteExactOrNull != null) {
            return eVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static final double coerceAtLeast(double d10, double d11) {
        return d10 < d11 ? d11 : d10;
    }

    public static double coerceAtMost(double d10, double d11) {
        return d10 > d11 ? d11 : d10;
    }

    public static final boolean doubleRangeContains(@NotNull yb.e eVar, float f10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Double.valueOf(f10));
    }

    @NotNull
    public static final d downTo(long j10, byte b10) {
        return d.INSTANCE.fromClosedRange(j10, b10, -1L);
    }

    public static final Long firstOrNull(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (dVar.isEmpty()) {
            return null;
        }
        return Long.valueOf(dVar.getFirst());
    }

    public static final boolean floatRangeContains(@NotNull yb.e eVar, double d10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Float.valueOf((float) d10));
    }

    public static final boolean intRangeContains(@NotNull l lVar, byte b10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        return lVar.contains(Integer.valueOf(b10));
    }

    public static final Long lastOrNull(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (dVar.isEmpty()) {
            return null;
        }
        return Long.valueOf(dVar.getLast());
    }

    public static final boolean longRangeContains(@NotNull l lVar, byte b10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        return lVar.contains(Long.valueOf(b10));
    }

    @NotNull
    public static final d reversed(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return d.INSTANCE.fromClosedRange(dVar.getLast(), dVar.getFirst(), -dVar.getStep());
    }

    public static final boolean shortRangeContains(@NotNull l lVar, byte b10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        return lVar.contains(Short.valueOf(b10));
    }

    public static final Byte toByteExactOrNull(long j10) {
        if (-128 > j10 || j10 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) j10);
    }

    public static final Integer toIntExactOrNull(double d10) {
        if (-2.147483648E9d > d10 || d10 > 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) d10);
    }

    public static final Long toLongExactOrNull(float f10) {
        if (-9.223372E18f > f10 || f10 > 9.223372E18f) {
            return null;
        }
        return Long.valueOf((long) f10);
    }

    public static final Short toShortExactOrNull(long j10) {
        if (-32768 > j10 || j10 >= 32768) {
            return null;
        }
        return Short.valueOf((short) j10);
    }

    @NotNull
    public static final e until(long j10, byte b10) {
        return new e(j10, ((long) b10) - 1);
    }

    public static final boolean byteRangeContains(@NotNull yb.e eVar, int i10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(i10);
        if (byteExactOrNull != null) {
            return eVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static float coerceAtLeast(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    public static float coerceAtMost(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    public static final boolean doubleRangeContains(@NotNull l lVar, float f10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        return lVar.contains(Double.valueOf(f10));
    }

    @NotNull
    public static final c downTo(byte b10, byte b11) {
        return c.INSTANCE.fromClosedRange(b10, b11, -1);
    }

    public static final Character firstOrNull(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar.isEmpty()) {
            return null;
        }
        return Character.valueOf(aVar.getFirst());
    }

    public static final /* synthetic */ boolean floatRangeContains(yb.e eVar, int i10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Float.valueOf(i10));
    }

    public static final /* synthetic */ boolean intRangeContains(yb.e eVar, double d10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Integer intExactOrNull = toIntExactOrNull(d10);
        if (intExactOrNull != null) {
            return eVar.contains(intExactOrNull);
        }
        return false;
    }

    public static final Character lastOrNull(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar.isEmpty()) {
            return null;
        }
        return Character.valueOf(aVar.getLast());
    }

    public static final /* synthetic */ boolean longRangeContains(yb.e eVar, double d10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Long longExactOrNull = toLongExactOrNull(d10);
        if (longExactOrNull != null) {
            return eVar.contains(longExactOrNull);
        }
        return false;
    }

    public static final long random(@NotNull e eVar, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return kotlin.random.d.nextLong(random, eVar);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public static final Long randomOrNull(@NotNull e eVar, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (eVar.isEmpty()) {
            return null;
        }
        return Long.valueOf(kotlin.random.d.nextLong(random, eVar));
    }

    @NotNull
    public static final a reversed(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return a.INSTANCE.fromClosedRange(aVar.getLast(), aVar.getFirst(), -aVar.getStep());
    }

    public static final /* synthetic */ boolean shortRangeContains(yb.e eVar, double d10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Short shortExactOrNull = toShortExactOrNull(d10);
        if (shortExactOrNull != null) {
            return eVar.contains(shortExactOrNull);
        }
        return false;
    }

    @NotNull
    public static final d step(@NotNull d dVar, long j10) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        m.checkStepIsPositive(j10 > 0, Long.valueOf(j10));
        d.Companion aVar = d.INSTANCE;
        long first = dVar.getFirst();
        long last = dVar.getLast();
        if (dVar.getStep() <= 0) {
            j10 = -j10;
        }
        return aVar.fromClosedRange(first, last, j10);
    }

    public static final Byte toByteExactOrNull(short s10) {
        if (-128 > s10 || s10 >= 128) {
            return null;
        }
        return Byte.valueOf((byte) s10);
    }

    public static final Integer toIntExactOrNull(float f10) {
        if (-2.1474836E9f > f10 || f10 > 2.1474836E9f) {
            return null;
        }
        return Integer.valueOf((int) f10);
    }

    public static final Short toShortExactOrNull(double d10) {
        if (-32768.0d > d10 || d10 > 32767.0d) {
            return null;
        }
        return Short.valueOf((short) d10);
    }

    @NotNull
    public static final IntRange until(byte b10, byte b11) {
        return new IntRange(b10, b11 - 1);
    }

    public static final boolean byteRangeContains(@NotNull l lVar, int i10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(i10);
        if (byteExactOrNull != null) {
            return lVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static int coerceAtLeast(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    public static int coerceAtMost(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    public static final /* synthetic */ boolean doubleRangeContains(yb.e eVar, int i10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Double.valueOf(i10));
    }

    @NotNull
    public static final c downTo(short s10, byte b10) {
        return c.INSTANCE.fromClosedRange(s10, b10, -1);
    }

    public static final long first(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (!dVar.isEmpty()) {
            return dVar.getFirst();
        }
        throw new NoSuchElementException("Progression " + dVar + " is empty.");
    }

    public static final /* synthetic */ boolean floatRangeContains(yb.e eVar, long j10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Float.valueOf(j10));
    }

    public static final /* synthetic */ boolean intRangeContains(yb.e eVar, float f10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Integer intExactOrNull = toIntExactOrNull(f10);
        if (intExactOrNull != null) {
            return eVar.contains(intExactOrNull);
        }
        return false;
    }

    public static final long last(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (!dVar.isEmpty()) {
            return dVar.getLast();
        }
        throw new NoSuchElementException("Progression " + dVar + " is empty.");
    }

    public static final /* synthetic */ boolean longRangeContains(yb.e eVar, float f10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Long longExactOrNull = toLongExactOrNull(f10);
        if (longExactOrNull != null) {
            return eVar.contains(longExactOrNull);
        }
        return false;
    }

    public static final /* synthetic */ boolean shortRangeContains(yb.e eVar, float f10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Short shortExactOrNull = toShortExactOrNull(f10);
        if (shortExactOrNull != null) {
            return eVar.contains(shortExactOrNull);
        }
        return false;
    }

    public static final Byte toByteExactOrNull(double d10) {
        if (-128.0d > d10 || d10 > 127.0d) {
            return null;
        }
        return Byte.valueOf((byte) d10);
    }

    public static final Short toShortExactOrNull(float f10) {
        if (-32768.0f > f10 || f10 > 32767.0f) {
            return null;
        }
        return Short.valueOf((short) f10);
    }

    @NotNull
    public static final IntRange until(short s10, byte b10) {
        return new IntRange(s10, b10 - 1);
    }

    public static final boolean byteRangeContains(@NotNull yb.e eVar, long j10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(j10);
        if (byteExactOrNull != null) {
            return eVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static long coerceAtLeast(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    public static long coerceAtMost(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    public static final /* synthetic */ boolean doubleRangeContains(yb.e eVar, long j10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Double.valueOf(j10));
    }

    @NotNull
    public static final a downTo(char c10, char c11) {
        return a.INSTANCE.fromClosedRange(c10, c11, -1);
    }

    public static final /* synthetic */ boolean floatRangeContains(yb.e eVar, short s10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Float.valueOf(s10));
    }

    public static final boolean intRangeContains(@NotNull yb.e eVar, long j10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Integer intExactOrNull = toIntExactOrNull(j10);
        if (intExactOrNull != null) {
            return eVar.contains(intExactOrNull);
        }
        return false;
    }

    public static final boolean longRangeContains(@NotNull yb.e eVar, int i10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Long.valueOf(i10));
    }

    public static final char random(@NotNull b bVar, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return (char) random.nextInt(bVar.getFirst(), bVar.getLast() + 1);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    public static final Character randomOrNull(@NotNull b bVar, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (bVar.isEmpty()) {
            return null;
        }
        return Character.valueOf((char) random.nextInt(bVar.getFirst(), bVar.getLast() + 1));
    }

    public static final boolean shortRangeContains(@NotNull yb.e eVar, int i10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Short shortExactOrNull = toShortExactOrNull(i10);
        if (shortExactOrNull != null) {
            return eVar.contains(shortExactOrNull);
        }
        return false;
    }

    @NotNull
    public static final a step(@NotNull a aVar, int i10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        m.checkStepIsPositive(i10 > 0, Integer.valueOf(i10));
        a.Companion c0416a = a.INSTANCE;
        char first = aVar.getFirst();
        char last = aVar.getLast();
        if (aVar.getStep() <= 0) {
            i10 = -i10;
        }
        return c0416a.fromClosedRange(first, last, i10);
    }

    public static final Byte toByteExactOrNull(float f10) {
        if (-128.0f > f10 || f10 > 127.0f) {
            return null;
        }
        return Byte.valueOf((byte) f10);
    }

    @NotNull
    public static final b until(char c10, char c11) {
        return Intrinsics.compare((int) c11, 0) <= 0 ? b.INSTANCE.getEMPTY() : new b(c10, (char) (c11 - 1));
    }

    public static final boolean byteRangeContains(@NotNull l lVar, long j10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(j10);
        if (byteExactOrNull != null) {
            return lVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static final short coerceAtLeast(short s10, short s11) {
        return s10 < s11 ? s11 : s10;
    }

    public static final short coerceAtMost(short s10, short s11) {
        return s10 > s11 ? s11 : s10;
    }

    public static final /* synthetic */ boolean doubleRangeContains(yb.e eVar, short s10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Double.valueOf(s10));
    }

    @NotNull
    public static c downTo(int i10, int i11) {
        return c.INSTANCE.fromClosedRange(i10, i11, -1);
    }

    public static final boolean intRangeContains(@NotNull l lVar, long j10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Integer intExactOrNull = toIntExactOrNull(j10);
        if (intExactOrNull != null) {
            return lVar.contains(intExactOrNull);
        }
        return false;
    }

    public static final boolean longRangeContains(@NotNull l lVar, int i10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        return lVar.contains(Long.valueOf(i10));
    }

    public static final boolean shortRangeContains(@NotNull l lVar, int i10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Short shortExactOrNull = toShortExactOrNull(i10);
        if (shortExactOrNull != null) {
            return lVar.contains(shortExactOrNull);
        }
        return false;
    }

    public static final boolean byteRangeContains(@NotNull yb.e eVar, short s10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(s10);
        if (byteExactOrNull != null) {
            return eVar.contains(byteExactOrNull);
        }
        return false;
    }

    @NotNull
    public static final <T extends Comparable<? super T>> T coerceAtLeast(@NotNull T t10, @NotNull T minimumValue) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(minimumValue, "minimumValue");
        return t10.compareTo(minimumValue) < 0 ? minimumValue : t10;
    }

    @NotNull
    public static <T extends Comparable<? super T>> T coerceAtMost(@NotNull T t10, @NotNull T maximumValue) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(maximumValue, "maximumValue");
        return t10.compareTo(maximumValue) > 0 ? maximumValue : t10;
    }

    public static final byte coerceIn(byte b10, byte b11, byte b12) {
        if (b11 <= b12) {
            return b10 < b11 ? b11 : b10 > b12 ? b12 : b10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) b12) + " is less than minimum " + ((int) b11) + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static d downTo(long j10, int i10) {
        return d.INSTANCE.fromClosedRange(j10, i10, -1L);
    }

    public static final char first(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (!aVar.isEmpty()) {
            return aVar.getFirst();
        }
        throw new NoSuchElementException("Progression " + aVar + " is empty.");
    }

    public static final boolean intRangeContains(@NotNull yb.e eVar, short s10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Integer.valueOf(s10));
    }

    public static final char last(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (!aVar.isEmpty()) {
            return aVar.getLast();
        }
        throw new NoSuchElementException("Progression " + aVar + " is empty.");
    }

    public static final boolean longRangeContains(@NotNull yb.e eVar, short s10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.contains(Long.valueOf(s10));
    }

    public static final boolean shortRangeContains(@NotNull yb.e eVar, long j10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Short shortExactOrNull = toShortExactOrNull(j10);
        if (shortExactOrNull != null) {
            return eVar.contains(shortExactOrNull);
        }
        return false;
    }

    @NotNull
    public static IntRange until(int i10, int i11) {
        if (i11 <= Integer.MIN_VALUE) {
            return IntRange.INSTANCE.getEMPTY();
        }
        return new IntRange(i10, i11 - 1);
    }

    public static final boolean byteRangeContains(@NotNull l lVar, short s10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Byte byteExactOrNull = toByteExactOrNull(s10);
        if (byteExactOrNull != null) {
            return lVar.contains(byteExactOrNull);
        }
        return false;
    }

    public static final short coerceIn(short s10, short s11, short s12) {
        if (s11 <= s12) {
            return s10 < s11 ? s11 : s10 > s12 ? s12 : s10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) s12) + " is less than minimum " + ((int) s11) + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static final c downTo(byte b10, int i10) {
        return c.INSTANCE.fromClosedRange(b10, i10, -1);
    }

    public static final boolean intRangeContains(@NotNull l lVar, short s10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        return lVar.contains(Integer.valueOf(s10));
    }

    public static final boolean longRangeContains(@NotNull l lVar, short s10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        return lVar.contains(Long.valueOf(s10));
    }

    public static final boolean shortRangeContains(@NotNull l lVar, long j10) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Short shortExactOrNull = toShortExactOrNull(j10);
        if (shortExactOrNull != null) {
            return lVar.contains(shortExactOrNull);
        }
        return false;
    }

    public static int coerceIn(int i10, int i11, int i12) {
        if (i11 <= i12) {
            return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static final c downTo(short s10, int i10) {
        return c.INSTANCE.fromClosedRange(s10, i10, -1);
    }

    @NotNull
    public static final e until(long j10, int i10) {
        return new e(j10, ((long) i10) - 1);
    }

    public static long coerceIn(long j10, long j11, long j12) {
        if (j11 <= j12) {
            return j10 < j11 ? j11 : j10 > j12 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j12 + " is less than minimum " + j11 + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static final d downTo(int i10, long j10) {
        return d.INSTANCE.fromClosedRange(i10, j10, -1L);
    }

    @NotNull
    public static final IntRange until(byte b10, int i10) {
        if (i10 <= Integer.MIN_VALUE) {
            return IntRange.INSTANCE.getEMPTY();
        }
        return new IntRange(b10, i10 - 1);
    }

    public static float coerceIn(float f10, float f11, float f12) {
        if (f11 <= f12) {
            return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static final d downTo(long j10, long j11) {
        return d.INSTANCE.fromClosedRange(j10, j11, -1L);
    }

    public static double coerceIn(double d10, double d11, double d12) {
        if (d11 <= d12) {
            return d10 < d11 ? d11 : d10 > d12 ? d12 : d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static final d downTo(byte b10, long j10) {
        return d.INSTANCE.fromClosedRange(b10, j10, -1L);
    }

    @NotNull
    public static final IntRange until(short s10, int i10) {
        if (i10 <= Integer.MIN_VALUE) {
            return IntRange.INSTANCE.getEMPTY();
        }
        return new IntRange(s10, i10 - 1);
    }

    @NotNull
    public static <T extends Comparable<? super T>> T coerceIn(@NotNull T t10, @NotNull yb.d range) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            return (!range.lessThanOrEquals(t10, range.getStart()) || range.lessThanOrEquals(range.getStart(), t10)) ? (!range.lessThanOrEquals(range.getEndInclusive(), t10) || range.lessThanOrEquals(t10, range.getEndInclusive())) ? t10 : (T) range.getEndInclusive() : (T) range.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static final d downTo(short s10, long j10) {
        return d.INSTANCE.fromClosedRange(s10, j10, -1L);
    }

    @NotNull
    public static final c downTo(int i10, short s10) {
        return c.INSTANCE.fromClosedRange(i10, s10, -1);
    }

    @NotNull
    public static final e until(int i10, long j10) {
        if (j10 <= Long.MIN_VALUE) {
            return e.INSTANCE.getEMPTY();
        }
        return new e(i10, j10 - 1);
    }

    @NotNull
    public static final d downTo(long j10, short s10) {
        return d.INSTANCE.fromClosedRange(j10, s10, -1L);
    }

    @NotNull
    public static final c downTo(byte b10, short s10) {
        return c.INSTANCE.fromClosedRange(b10, s10, -1);
    }

    @NotNull
    public static final e until(long j10, long j11) {
        if (j11 <= Long.MIN_VALUE) {
            return e.INSTANCE.getEMPTY();
        }
        return new e(j10, j11 - 1);
    }

    @NotNull
    public static final <T extends Comparable<? super T>> T coerceIn(@NotNull T t10, @NotNull yb.e range) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof yb.d) {
            return (T) coerceIn((Comparable) t10, (yb.d) range);
        }
        if (!range.isEmpty()) {
            return t10.compareTo(range.getStart()) < 0 ? (T) range.getStart() : t10.compareTo(range.getEndInclusive()) > 0 ? (T) range.getEndInclusive() : t10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static final c downTo(short s10, short s11) {
        return c.INSTANCE.fromClosedRange(s10, s11, -1);
    }

    @NotNull
    public static final e until(byte b10, long j10) {
        if (j10 <= Long.MIN_VALUE) {
            return e.INSTANCE.getEMPTY();
        }
        return new e(b10, j10 - 1);
    }

    @NotNull
    public static final e until(short s10, long j10) {
        if (j10 <= Long.MIN_VALUE) {
            return e.INSTANCE.getEMPTY();
        }
        return new e(s10, j10 - 1);
    }

    @NotNull
    public static final IntRange until(int i10, short s10) {
        return new IntRange(i10, s10 - 1);
    }

    public static int coerceIn(int i10, @NotNull yb.e range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof yb.d) {
            return ((Number) coerceIn(Integer.valueOf(i10), (yb.d) range)).intValue();
        }
        if (!range.isEmpty()) {
            return i10 < ((Number) range.getStart()).intValue() ? ((Number) range.getStart()).intValue() : i10 > ((Number) range.getEndInclusive()).intValue() ? ((Number) range.getEndInclusive()).intValue() : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + he.e.EXTENSION_SEPARATOR);
    }

    @NotNull
    public static final e until(long j10, short s10) {
        return new e(j10, ((long) s10) - 1);
    }

    @NotNull
    public static final IntRange until(byte b10, short s10) {
        return new IntRange(b10, s10 - 1);
    }

    @NotNull
    public static final IntRange until(short s10, short s11) {
        return new IntRange(s10, s11 - 1);
    }

    public static long coerceIn(long j10, @NotNull yb.e range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof yb.d) {
            return ((Number) coerceIn(Long.valueOf(j10), (yb.d) range)).longValue();
        }
        if (!range.isEmpty()) {
            return j10 < ((Number) range.getStart()).longValue() ? ((Number) range.getStart()).longValue() : j10 > ((Number) range.getEndInclusive()).longValue() ? ((Number) range.getEndInclusive()).longValue() : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + he.e.EXTENSION_SEPARATOR);
    }
}
