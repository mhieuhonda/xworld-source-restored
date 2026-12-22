package io.adjoe.logger;

import kotlin.Metadata;
import nd.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lio/adjoe/logger/LogLevel;", "", "(Ljava/lang/String;I)V", "TRACE", e.LEVEL_NAME_DEBUG, e.LEVEL_NAME_INFO, "WARN", "ERROR", "CRITICAL", "joelogger_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LogLevel {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ LogLevel[] $VALUES;
    public static final LogLevel TRACE = new LogLevel("TRACE", 0);
    public static final LogLevel DEBUG = new LogLevel(e.LEVEL_NAME_DEBUG, 1);
    public static final LogLevel INFO = new LogLevel(e.LEVEL_NAME_INFO, 2);
    public static final LogLevel WARN = new LogLevel("WARN", 3);
    public static final LogLevel ERROR = new LogLevel("ERROR", 4);
    public static final LogLevel CRITICAL = new LogLevel("CRITICAL", 5);

    private static final /* synthetic */ LogLevel[] $values() {
        return new LogLevel[]{TRACE, DEBUG, INFO, WARN, ERROR, CRITICAL};
    }

    static {
        LogLevel[] logLevelArr$values = $values();
        $VALUES = logLevelArr$values;
        $ENTRIES = kotlin.enums.b.enumEntries(logLevelArr$values);
    }

    private LogLevel(String str, int i10) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }
}
