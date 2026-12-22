package io.adjoe.logger;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.c1;
import kotlin.collections.k0;
import kotlin.collections.m1;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\u0012\u0010\u000e\u001a\u00060\u000fR\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u0012\u0010\u0012\u001a\u00060\u000fR\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u0012\u0010\u0013\u001a\u00060\u000fR\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u0012\u0010\u0014\u001a\u00060\u000fR\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0004J\u0006\u0010\u0018\u001a\u00020\fJ\u000e\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\u0012\u0010\u001a\u001a\u00060\u000fR\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u0012\u0010\u001b\u001a\u00060\u000fR\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lio/adjoe/logger/JoeLogger;", "", "levelFilter", "Lio/adjoe/logger/LogLevel;", "parent", "executor", "Ljava/util/concurrent/Executor;", "(Lio/adjoe/logger/LogLevel;Lio/adjoe/logger/JoeLogger;Ljava/util/concurrent/Executor;)V", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lio/adjoe/logger/LogListener;", "addListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "critical", "Lio/adjoe/logger/JoeLogger$Log;", "message", "", TapjoyConstants.TJC_DEBUG, "error", TJAdUnitConstants.String.VIDEO_INFO, "log", "logItem", "Lio/adjoe/logger/JoeLogger$LogItem;", "removeAllListeners", "removeListener", "trace", "warn", "Log", "LogItem", "joelogger_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class JoeLogger {
    private final Executor executor;
    private final LogLevel levelFilter;
    private final CopyOnWriteArrayList<LogListener> listeners;
    private final JoeLogger parent;

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0010\u001a\u00020\u0011J?\u0010\u0012\u001a\u00060\u0000R\u00020\u00132.\u0010\u0014\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00160\u0015\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0012\u001a\u00060\u0000R\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001J \u0010\u0012\u001a\u00060\u0000R\u00020\u00132\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bJ\u0012\u0010\u001c\u001a\u00060\u0000R\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000fJ#\u0010\u001d\u001a\u00060\u0000R\u00020\u00132\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0015\"\u00020\r¢\u0006\u0002\u0010\u001fJ\u0018\u0010\u001d\u001a\u00060\u0000R\u00020\u00132\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lio/adjoe/logger/JoeLogger$Log;", "", FirebaseAnalytics.Param.LEVEL, "Lio/adjoe/logger/LogLevel;", "message", "", TapjoyConstants.TJC_TIMESTAMP, "Lio/adjoe/utils/Time;", "(Lio/adjoe/logger/JoeLogger;Lio/adjoe/logger/LogLevel;Ljava/lang/String;Lio/adjoe/utils/Time;)V", "logData", "", "tags", "", "Lio/adjoe/logger/LogTag;", "throwable", "", "log", "", "withData", "Lio/adjoe/logger/JoeLogger;", "data", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Lio/adjoe/logger/JoeLogger$Log;", v8.a.DID_METHOD_KEY, "value", "map", "", "withError", "withTag", "values", "([Lio/adjoe/logger/LogTag;)Lio/adjoe/logger/JoeLogger$Log;", "", "joelogger_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class Log {
        private final LogLevel level;
        private Map<String, Object> logData;
        private final String message;
        private final Set<LogTag> tags;
        final /* synthetic */ JoeLogger this$0;
        private Throwable throwable;
        private final Time timestamp;

        public Log(JoeLogger joeLogger, LogLevel level, String message, Time timestamp) {
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(timestamp, "timestamp");
            this.this$0 = joeLogger;
            this.level = level;
            this.message = message;
            this.timestamp = timestamp;
            this.tags = new LinkedHashSet();
            this.logData = new LinkedHashMap();
        }

        public final void log() {
            this.this$0.log(new LogItem(this.timestamp, this.level, this.message, p0.toSet(this.tags), this.throwable, c1.toMap(this.logData)));
        }

        public final Log withData(String key, Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.logData.put(key, value);
            return this;
        }

        public final Log withError(Throwable value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.throwable = value;
            return this;
        }

        public final Log withTag(LogTag... values) {
            Intrinsics.checkNotNullParameter(values, "values");
            k0.addAll(this.tags, values);
            return this;
        }

        public final Log withData(Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.logData.putAll(map);
            return this;
        }

        public final Log withTag(List<LogTag> tags) {
            Intrinsics.checkNotNullParameter(tags, "tags");
            this.tags.addAll(tags);
            return this;
        }

        public final Log withData(Pair<String, ? extends Object>... data) {
            Intrinsics.checkNotNullParameter(data, "data");
            for (Pair<String, ? extends Object> pair : data) {
                withData(pair.component1(), pair.component2());
            }
            return this;
        }

        public /* synthetic */ Log(JoeLogger joeLogger, LogLevel logLevel, String str, Time time, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(joeLogger, logLevel, str, (i10 & 4) != 0 ? TimeKt.now() : time);
        }
    }

    public JoeLogger(LogLevel levelFilter, JoeLogger joeLogger, Executor executor) {
        Intrinsics.checkNotNullParameter(levelFilter, "levelFilter");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.levelFilter = levelFilter;
        this.parent = joeLogger;
        this.executor = executor;
        this.listeners = new CopyOnWriteArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log$lambda$1(LogItem logItem, JoeLogger this$0) {
        Intrinsics.checkNotNullParameter(logItem, "$logItem");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (logItem.getLevel().compareTo(this$0.levelFilter) < 0) {
            return;
        }
        Iterator<T> it = this$0.listeners.iterator();
        while (it.hasNext()) {
            ((LogListener) it.next()).onLog(logItem);
        }
        JoeLogger joeLogger = this$0.parent;
        if (joeLogger != null) {
            joeLogger.log(logItem);
        }
    }

    public final void addListener(LogListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final Log critical(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new Log(this, LogLevel.CRITICAL, message, null, 4, null);
    }

    public final Log debug(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new Log(this, LogLevel.DEBUG, message, null, 4, null);
    }

    public final Log error(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new Log(this, LogLevel.ERROR, message, null, 4, null);
    }

    public final Log info(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new Log(this, LogLevel.INFO, message, null, 4, null);
    }

    public final void log(final LogItem logItem) {
        Intrinsics.checkNotNullParameter(logItem, "logItem");
        this.executor.execute(new Runnable() { // from class: io.adjoe.logger.a
            @Override // java.lang.Runnable
            public final void run() {
                JoeLogger.log$lambda$1(logItem, this);
            }
        });
    }

    public final void removeAllListeners() {
        this.listeners.clear();
    }

    public final void removeListener(LogListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    public final Log trace(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new Log(this, LogLevel.TRACE, message, null, 4, null);
    }

    public final Log warn(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new Log(this, LogLevel.WARN, message, null, 4, null);
    }

    public /* synthetic */ JoeLogger(LogLevel logLevel, JoeLogger joeLogger, Executor executor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? LogLevel.TRACE : logLevel, (i10 & 2) != 0 ? null : joeLogger, executor);
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003J\u0017\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eHÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lio/adjoe/logger/JoeLogger$LogItem;", "", TapjoyConstants.TJC_TIMESTAMP, "Lio/adjoe/utils/Time;", FirebaseAnalytics.Param.LEVEL, "Lio/adjoe/logger/LogLevel;", "message", "", "tags", "", "Lio/adjoe/logger/LogTag;", "throwable", "", "logData", "", "(Lio/adjoe/utils/Time;Lio/adjoe/logger/LogLevel;Ljava/lang/String;Ljava/util/Set;Ljava/lang/Throwable;Ljava/util/Map;)V", "getLevel", "()Lio/adjoe/logger/LogLevel;", "getLogData", "()Ljava/util/Map;", "getMessage", "()Ljava/lang/String;", "getTags", "()Ljava/util/Set;", "getThrowable", "()Ljava/lang/Throwable;", "getTimestamp", "()Lio/adjoe/utils/Time;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "joelogger_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class LogItem {
        private final LogLevel level;
        private final Map<String, Object> logData;
        private final String message;
        private final Set<LogTag> tags;
        private final Throwable throwable;
        private final Time timestamp;

        public LogItem(Time timestamp, LogLevel level, String message, Set<LogTag> tags, Throwable th2, Map<String, ? extends Object> logData) {
            Intrinsics.checkNotNullParameter(timestamp, "timestamp");
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(logData, "logData");
            this.timestamp = timestamp;
            this.level = level;
            this.message = message;
            this.tags = tags;
            this.throwable = th2;
            this.logData = logData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LogItem copy$default(LogItem logItem, Time time, LogLevel logLevel, String str, Set set, Throwable th2, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                time = logItem.timestamp;
            }
            if ((i10 & 2) != 0) {
                logLevel = logItem.level;
            }
            if ((i10 & 4) != 0) {
                str = logItem.message;
            }
            if ((i10 & 8) != 0) {
                set = logItem.tags;
            }
            if ((i10 & 16) != 0) {
                th2 = logItem.throwable;
            }
            if ((i10 & 32) != 0) {
                map = logItem.logData;
            }
            Throwable th3 = th2;
            Map map2 = map;
            return logItem.copy(time, logLevel, str, set, th3, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Time getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LogLevel getLevel() {
            return this.level;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Set<LogTag> component4() {
            return this.tags;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final Map<String, Object> component6() {
            return this.logData;
        }

        public final LogItem copy(Time timestamp, LogLevel level, String message, Set<LogTag> tags, Throwable throwable, Map<String, ? extends Object> logData) {
            Intrinsics.checkNotNullParameter(timestamp, "timestamp");
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(logData, "logData");
            return new LogItem(timestamp, level, message, tags, throwable, logData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogItem)) {
                return false;
            }
            LogItem logItem = (LogItem) other;
            return Intrinsics.areEqual(this.timestamp, logItem.timestamp) && this.level == logItem.level && Intrinsics.areEqual(this.message, logItem.message) && Intrinsics.areEqual(this.tags, logItem.tags) && Intrinsics.areEqual(this.throwable, logItem.throwable) && Intrinsics.areEqual(this.logData, logItem.logData);
        }

        public final LogLevel getLevel() {
            return this.level;
        }

        public final Map<String, Object> getLogData() {
            return this.logData;
        }

        public final String getMessage() {
            return this.message;
        }

        public final Set<LogTag> getTags() {
            return this.tags;
        }

        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final Time getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            int iHashCode = (this.tags.hashCode() + ((this.message.hashCode() + ((this.level.hashCode() + (this.timestamp.hashCode() * 31)) * 31)) * 31)) * 31;
            Throwable th2 = this.throwable;
            return this.logData.hashCode() + ((iHashCode + (th2 == null ? 0 : th2.hashCode())) * 31);
        }

        public String toString() {
            return "LogItem(timestamp=" + this.timestamp + ", level=" + this.level + ", message=" + this.message + ", tags=" + this.tags + ", throwable=" + this.throwable + ", logData=" + this.logData + ')';
        }

        public /* synthetic */ LogItem(Time time, LogLevel logLevel, String str, Set set, Throwable th2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? TimeKt.now() : time, logLevel, str, (i10 & 8) != 0 ? m1.emptySet() : set, (i10 & 16) != 0 ? null : th2, (i10 & 32) != 0 ? c1.emptyMap() : map);
        }
    }
}
