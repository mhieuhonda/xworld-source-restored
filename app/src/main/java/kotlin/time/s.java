package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.time.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s {
    public static final long a(long j10, long j11, long j12) {
        if (!e.m5085isInfiniteimpl(j11) || (j10 ^ j12) >= 0) {
            return j10;
        }
        throw new IllegalArgumentException("Summing infinities of different signs");
    }

    public static final long b(long j10) {
        return j10 < 0 ? e.INSTANCE.m5129getNEG_INFINITEUwyO8pc$kotlin_stdlib() : e.INSTANCE.m5128getINFINITEUwyO8pc();
    }

    public static final long c(long j10, DurationUnit durationUnit, long j11) {
        long jM5068divUwyO8pc = e.m5068divUwyO8pc(j11, 2);
        long jM5099toLongimpl = e.m5099toLongimpl(jM5068divUwyO8pc, durationUnit);
        return (1 | (jM5099toLongimpl - 1)) == LongCompanionObject.MAX_VALUE ? jM5099toLongimpl : m5135saturatingAddNuflL3o(m5135saturatingAddNuflL3o(j10, durationUnit, jM5068divUwyO8pc), durationUnit, e.m5088minusLRDsOJo(j11, jM5068divUwyO8pc));
    }

    public static final long d(long j10, long j11, DurationUnit durationUnit) {
        long j12 = j10 - j11;
        if (((j12 ^ j10) & (~(j12 ^ j11))) >= 0) {
            return g.toDuration(j12, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return e.m5104unaryMinusUwyO8pc(b(j12));
        }
        long jConvertDurationUnit = h.convertDurationUnit(1L, durationUnit2, durationUnit);
        long j13 = (j10 / jConvertDurationUnit) - (j11 / jConvertDurationUnit);
        long j14 = (j10 % jConvertDurationUnit) - (j11 % jConvertDurationUnit);
        e.Companion companion = e.INSTANCE;
        return e.m5089plusLRDsOJo(g.toDuration(j13, durationUnit2), g.toDuration(j14, durationUnit));
    }

    public static final boolean isSaturated(long j10) {
        return ((j10 - 1) | 1) == LongCompanionObject.MAX_VALUE;
    }

    /* JADX INFO: renamed from: saturatingAdd-NuflL3o, reason: not valid java name */
    public static final long m5135saturatingAddNuflL3o(long j10, @NotNull DurationUnit unit, long j11) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        long jM5099toLongimpl = e.m5099toLongimpl(j11, unit);
        if (((j10 - 1) | 1) == LongCompanionObject.MAX_VALUE) {
            return a(j10, j11, jM5099toLongimpl);
        }
        if (((jM5099toLongimpl - 1) | 1) == LongCompanionObject.MAX_VALUE) {
            return c(j10, unit, j11);
        }
        long j12 = j10 + jM5099toLongimpl;
        if (((j10 ^ j12) & (jM5099toLongimpl ^ j12)) >= 0) {
            return j12;
        }
        if (j10 < 0) {
            return Long.MIN_VALUE;
        }
        return LongCompanionObject.MAX_VALUE;
    }

    public static final long saturatingDiff(long j10, long j11, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (1 | (j11 - 1)) == LongCompanionObject.MAX_VALUE ? e.m5104unaryMinusUwyO8pc(b(j11)) : d(j10, j11, unit);
    }

    public static final long saturatingOriginsDiff(long j10, long j11, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return ((j11 - 1) | 1) == LongCompanionObject.MAX_VALUE ? j10 == j11 ? e.INSTANCE.m5130getZEROUwyO8pc() : e.m5104unaryMinusUwyO8pc(b(j11)) : (1 | (j10 - 1)) == LongCompanionObject.MAX_VALUE ? b(j10) : d(j10, j11, unit);
    }
}
