package androidx.compose.material3;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f7759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f7760b = new LinkedHashMap();

    public x(@NotNull Locale locale) {
        this.f7759a = locale;
    }

    public static /* synthetic */ String formatWithSkeleton$default(x xVar, b0 b0Var, String str, Locale locale, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatWithSkeleton");
        }
        if ((i10 & 4) != 0) {
            locale = xVar.f7759a;
        }
        return xVar.formatWithSkeleton(b0Var, str, locale);
    }

    public static /* synthetic */ m0 getDateInputFormat$default(x xVar, Locale locale, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDateInputFormat");
        }
        if ((i10 & 1) != 0) {
            locale = xVar.f7759a;
        }
        return xVar.getDateInputFormat(locale);
    }

    @NotNull
    public abstract String formatWithPattern(long j10, @NotNull String str, @NotNull Locale locale);

    @NotNull
    public final String formatWithSkeleton(@NotNull b0 b0Var, @NotNull String str, @NotNull Locale locale) {
        return a0.formatWithSkeleton(b0Var.getStartUtcTimeMillis(), str, locale, this.f7760b);
    }

    @NotNull
    public abstract w getCanonicalDate(long j10);

    @NotNull
    public abstract m0 getDateInputFormat(@NotNull Locale locale);

    public abstract int getDayOfWeek(@NotNull w wVar);

    public abstract int getFirstDayOfWeek();

    @NotNull
    public final Map<String, Object> getFormatterCache$material3_release() {
        return this.f7760b;
    }

    @NotNull
    public final Locale getLocale() {
        return this.f7759a;
    }

    @NotNull
    public abstract b0 getMonth(int i10, int i11);

    @NotNull
    public abstract b0 getMonth(long j10);

    @NotNull
    public abstract b0 getMonth(@NotNull w wVar);

    @NotNull
    public abstract w getToday();

    @NotNull
    public abstract List<Pair<String, String>> getWeekdayNames();

    @NotNull
    public abstract b0 minusMonths(@NotNull b0 b0Var, int i10);

    public abstract w parse(@NotNull String str, @NotNull String str2);

    @NotNull
    public abstract b0 plusMonths(@NotNull b0 b0Var, int i10);

    @NotNull
    public final String formatWithSkeleton(@NotNull w wVar, @NotNull String str, @NotNull Locale locale) {
        return a0.formatWithSkeleton(wVar.getUtcTimeMillis(), str, locale, this.f7760b);
    }

    public static /* synthetic */ String formatWithSkeleton$default(x xVar, w wVar, String str, Locale locale, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatWithSkeleton");
        }
        if ((i10 & 4) != 0) {
            locale = xVar.f7759a;
        }
        return xVar.formatWithSkeleton(wVar, str, locale);
    }
}
