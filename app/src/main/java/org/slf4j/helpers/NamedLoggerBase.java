package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes7.dex */
abstract class NamedLoggerBase implements hk.d, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    protected String name;

    @Override // hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atDebug() {
        return hk.c.a(this);
    }

    @Override // hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atError() {
        return hk.c.b(this);
    }

    @Override // hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atInfo() {
        return hk.c.c(this);
    }

    @Override // hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atLevel(Level level) {
        return hk.c.d(this, level);
    }

    @Override // hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atTrace() {
        return hk.c.e(this);
    }

    @Override // hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atWarn() {
        return hk.c.f(this);
    }

    @Override // hk.d
    public abstract /* synthetic */ void debug(String str);

    @Override // hk.d
    public abstract /* synthetic */ void debug(String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void debug(String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void debug(String str, Object... objArr);

    @Override // hk.d
    public abstract /* synthetic */ void debug(Marker marker, String str);

    @Override // hk.d
    public abstract /* synthetic */ void debug(Marker marker, String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void debug(Marker marker, String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void debug(Marker marker, String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void debug(Marker marker, String str, Object... objArr);

    @Override // hk.d
    public abstract /* synthetic */ void error(String str);

    @Override // hk.d
    public abstract /* synthetic */ void error(String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void error(String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void error(String str, Object... objArr);

    @Override // hk.d
    public abstract /* synthetic */ void error(Marker marker, String str);

    @Override // hk.d
    public abstract /* synthetic */ void error(Marker marker, String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void error(Marker marker, String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void error(Marker marker, String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void error(Marker marker, String str, Object... objArr);

    @Override // hk.d
    public String getName() {
        return this.name;
    }

    @Override // hk.d
    public abstract /* synthetic */ void info(String str);

    @Override // hk.d
    public abstract /* synthetic */ void info(String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void info(String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void info(String str, Object... objArr);

    @Override // hk.d
    public abstract /* synthetic */ void info(Marker marker, String str);

    @Override // hk.d
    public abstract /* synthetic */ void info(Marker marker, String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void info(Marker marker, String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void info(Marker marker, String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void info(Marker marker, String str, Object... objArr);

    @Override // hk.d
    public abstract /* synthetic */ boolean isDebugEnabled();

    @Override // hk.d
    public abstract /* synthetic */ boolean isDebugEnabled(Marker marker);

    @Override // hk.d
    public /* bridge */ /* synthetic */ boolean isEnabledForLevel(Level level) {
        return hk.c.g(this, level);
    }

    @Override // hk.d
    public abstract /* synthetic */ boolean isErrorEnabled();

    @Override // hk.d
    public abstract /* synthetic */ boolean isErrorEnabled(Marker marker);

    @Override // hk.d
    public abstract /* synthetic */ boolean isInfoEnabled();

    @Override // hk.d
    public abstract /* synthetic */ boolean isInfoEnabled(Marker marker);

    @Override // hk.d
    public abstract /* synthetic */ boolean isTraceEnabled();

    @Override // hk.d
    public abstract /* synthetic */ boolean isTraceEnabled(Marker marker);

    @Override // hk.d
    public abstract /* synthetic */ boolean isWarnEnabled();

    @Override // hk.d
    public abstract /* synthetic */ boolean isWarnEnabled(Marker marker);

    @Override // hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c makeLoggingEventBuilder(Level level) {
        return hk.c.h(this, level);
    }

    public Object readResolve() throws ObjectStreamException {
        return hk.e.getLogger(getName());
    }

    @Override // hk.d
    public abstract /* synthetic */ void trace(String str);

    @Override // hk.d
    public abstract /* synthetic */ void trace(String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void trace(String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void trace(String str, Object... objArr);

    @Override // hk.d
    public abstract /* synthetic */ void trace(Marker marker, String str);

    @Override // hk.d
    public abstract /* synthetic */ void trace(Marker marker, String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void trace(Marker marker, String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void trace(Marker marker, String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void trace(Marker marker, String str, Object... objArr);

    @Override // hk.d
    public abstract /* synthetic */ void warn(String str);

    @Override // hk.d
    public abstract /* synthetic */ void warn(String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void warn(String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void warn(String str, Object... objArr);

    @Override // hk.d
    public abstract /* synthetic */ void warn(Marker marker, String str);

    @Override // hk.d
    public abstract /* synthetic */ void warn(Marker marker, String str, Object obj);

    @Override // hk.d
    public abstract /* synthetic */ void warn(Marker marker, String str, Object obj, Object obj2);

    @Override // hk.d
    public abstract /* synthetic */ void warn(Marker marker, String str, Throwable th2);

    @Override // hk.d
    public abstract /* synthetic */ void warn(Marker marker, String str, Object... objArr);
}
