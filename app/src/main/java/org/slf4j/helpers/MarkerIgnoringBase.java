package org.slf4j.helpers;

import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MarkerIgnoringBase extends NamedLoggerBase implements hk.d {
    private static final long serialVersionUID = 9044267456635152283L;

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atDebug() {
        return hk.c.a(this);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atError() {
        return hk.c.b(this);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atInfo() {
        return hk.c.c(this);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atLevel(Level level) {
        return hk.c.d(this, level);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atTrace() {
        return hk.c.e(this);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atWarn() {
        return hk.c.f(this);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void debug(String str);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void debug(String str, Object obj);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void debug(String str, Throwable th2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void debug(String str, Object... objArr);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void debug(Marker marker, String str) {
        debug(str);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void error(String str);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void error(String str, Object obj);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void error(String str, Throwable th2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void error(String str, Object... objArr);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void error(Marker marker, String str) {
        error(str);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void info(String str);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void info(String str, Object obj);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void info(String str, Throwable th2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void info(String str, Object... objArr);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void info(Marker marker, String str) {
        info(str);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ boolean isDebugEnabled();

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public boolean isDebugEnabled(Marker marker) {
        return isDebugEnabled();
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ boolean isEnabledForLevel(Level level) {
        return hk.c.g(this, level);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ boolean isErrorEnabled();

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public boolean isErrorEnabled(Marker marker) {
        return isErrorEnabled();
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ boolean isInfoEnabled();

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public boolean isInfoEnabled(Marker marker) {
        return isInfoEnabled();
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ boolean isTraceEnabled();

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public boolean isTraceEnabled(Marker marker) {
        return isTraceEnabled();
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ boolean isWarnEnabled();

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public boolean isWarnEnabled(Marker marker) {
        return isWarnEnabled();
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c makeLoggingEventBuilder(Level level) {
        return hk.c.h(this, level);
    }

    public String toString() {
        return getClass().getName() + "(" + getName() + ")";
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void trace(String str);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void trace(String str, Object obj);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void trace(String str, Throwable th2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void trace(String str, Object... objArr);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void trace(Marker marker, String str) {
        trace(str);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void warn(String str);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void warn(String str, Object obj);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void warn(String str, Throwable th2);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public abstract /* synthetic */ void warn(String str, Object... objArr);

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void warn(Marker marker, String str) {
        warn(str);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void debug(Marker marker, String str, Object obj) {
        debug(str, obj);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void error(Marker marker, String str, Object obj) {
        error(str, obj);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void info(Marker marker, String str, Object obj) {
        info(str, obj);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void trace(Marker marker, String str, Object obj) {
        trace(str, obj);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void warn(Marker marker, String str, Object obj) {
        warn(str, obj);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void debug(Marker marker, String str, Object obj, Object obj2) {
        debug(str, obj, obj2);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void error(Marker marker, String str, Object obj, Object obj2) {
        error(str, obj, obj2);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void info(Marker marker, String str, Object obj, Object obj2) {
        info(str, obj, obj2);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void trace(Marker marker, String str, Object obj, Object obj2) {
        trace(str, obj, obj2);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void warn(Marker marker, String str, Object obj, Object obj2) {
        warn(str, obj, obj2);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void debug(Marker marker, String str, Object... objArr) {
        debug(str, objArr);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void error(Marker marker, String str, Object... objArr) {
        error(str, objArr);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void info(Marker marker, String str, Object... objArr) {
        info(str, objArr);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void trace(Marker marker, String str, Object... objArr) {
        trace(str, objArr);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void warn(Marker marker, String str, Object... objArr) {
        warn(str, objArr);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void debug(Marker marker, String str, Throwable th2) {
        debug(str, th2);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void error(Marker marker, String str, Throwable th2) {
        error(str, th2);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void info(Marker marker, String str, Throwable th2) {
        info(str, th2);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void trace(Marker marker, String str, Throwable th2) {
        trace(str, th2);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public void warn(Marker marker, String str, Throwable th2) {
        warn(str, th2);
    }
}
