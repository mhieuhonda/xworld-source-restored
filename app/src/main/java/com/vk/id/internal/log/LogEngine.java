package com.vk.id.internal.log;

import kotlin.Metadata;
import nd.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface LogEngine {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/vk/id/internal/log/LogEngine$LogLevel;", "", "(Ljava/lang/String;I)V", e.LEVEL_NAME_INFO, e.LEVEL_NAME_DEBUG, "ERROR", "vkid_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class LogLevel {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ LogLevel[] $VALUES;
        public static final LogLevel INFO = new LogLevel(e.LEVEL_NAME_INFO, 0);
        public static final LogLevel DEBUG = new LogLevel(e.LEVEL_NAME_DEBUG, 1);
        public static final LogLevel ERROR = new LogLevel("ERROR", 2);

        private static final /* synthetic */ LogLevel[] $values() {
            return new LogLevel[]{INFO, DEBUG, ERROR};
        }

        static {
            LogLevel[] logLevelArr$values = $values();
            $VALUES = logLevelArr$values;
            $ENTRIES = kotlin.enums.b.enumEntries(logLevelArr$values);
        }

        private LogLevel(String str, int i10) {
        }

        @NotNull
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

    void log(@NotNull LogLevel logLevel, @NotNull String str, @NotNull String str2, Throwable th2);
}
