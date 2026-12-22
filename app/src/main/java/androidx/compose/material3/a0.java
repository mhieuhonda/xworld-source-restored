package androidx.compose.material3;

import android.os.Build;
import android.text.format.DateFormat;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    @NotNull
    public static final x createCalendarModel(@NotNull Locale locale) {
        return Build.VERSION.SDK_INT >= 26 ? new y(locale) : new p1(locale);
    }

    @NotNull
    public static final String formatWithSkeleton(long j10, @NotNull String str, @NotNull Locale locale, @NotNull Map<String, Object> map) {
        String str2 = "S:" + str + locale.toLanguageTag();
        Object bestDateTimePattern = map.get(str2);
        if (bestDateTimePattern == null) {
            bestDateTimePattern = DateFormat.getBestDateTimePattern(locale, str);
            map.put(str2, bestDateTimePattern);
        }
        String string = bestDateTimePattern.toString();
        return Build.VERSION.SDK_INT >= 26 ? y.Companion.formatWithPattern(j10, string, locale, map) : p1.Companion.formatWithPattern(j10, string, locale, map);
    }
}
