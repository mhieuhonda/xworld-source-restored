package hk;

import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c {
    public static org.slf4j.spi.c a(d dVar) {
        return dVar.isDebugEnabled() ? dVar.makeLoggingEventBuilder(Level.DEBUG) : org.slf4j.spi.e.singleton();
    }

    public static org.slf4j.spi.c b(d dVar) {
        return dVar.isErrorEnabled() ? dVar.makeLoggingEventBuilder(Level.ERROR) : org.slf4j.spi.e.singleton();
    }

    public static org.slf4j.spi.c c(d dVar) {
        return dVar.isInfoEnabled() ? dVar.makeLoggingEventBuilder(Level.INFO) : org.slf4j.spi.e.singleton();
    }

    public static org.slf4j.spi.c d(d dVar, Level level) {
        return dVar.makeLoggingEventBuilder(level);
    }

    public static org.slf4j.spi.c e(d dVar) {
        return dVar.isTraceEnabled() ? dVar.makeLoggingEventBuilder(Level.TRACE) : org.slf4j.spi.e.singleton();
    }

    public static org.slf4j.spi.c f(d dVar) {
        return dVar.isWarnEnabled() ? dVar.makeLoggingEventBuilder(Level.WARN) : org.slf4j.spi.e.singleton();
    }

    public static boolean g(d dVar, Level level) {
        int i10 = level.toInt();
        if (i10 == 0) {
            return dVar.isTraceEnabled();
        }
        if (i10 == 10) {
            return dVar.isDebugEnabled();
        }
        if (i10 == 20) {
            return dVar.isInfoEnabled();
        }
        if (i10 == 30) {
            return dVar.isWarnEnabled();
        }
        if (i10 == 40) {
            return dVar.isErrorEnabled();
        }
        throw new IllegalArgumentException("Level [" + level + "] not recognized.");
    }

    public static org.slf4j.spi.c h(d dVar, Level level) {
        return dVar.isEnabledForLevel(level) ? new org.slf4j.spi.b(dVar, level) : org.slf4j.spi.e.singleton();
    }
}
