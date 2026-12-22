package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractLogger implements hk.d, Serializable {
    private static final long serialVersionUID = -2529255052481744503L;
    protected String name;

    private void handle2ArgsCall(Level level, Marker marker, String str, Object obj, Object obj2) {
        if (obj2 instanceof Throwable) {
            handleNormalizedLoggingCall(level, marker, str, new Object[]{obj}, (Throwable) obj2);
        } else {
            handleNormalizedLoggingCall(level, marker, str, new Object[]{obj, obj2}, null);
        }
    }

    private void handleArgArrayCall(Level level, Marker marker, String str, Object[] objArr) {
        Throwable throwableCandidate = d.getThrowableCandidate(objArr);
        if (throwableCandidate != null) {
            handleNormalizedLoggingCall(level, marker, str, d.trimmedCopy(objArr), throwableCandidate);
        } else {
            handleNormalizedLoggingCall(level, marker, str, objArr, null);
        }
    }

    private void handle_0ArgsCall(Level level, Marker marker, String str, Throwable th2) {
        handleNormalizedLoggingCall(level, marker, str, null, th2);
    }

    private void handle_1ArgsCall(Level level, Marker marker, String str, Object obj) {
        handleNormalizedLoggingCall(level, marker, str, new Object[]{obj}, null);
    }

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
    public void debug(String str) {
        if (isDebugEnabled()) {
            handle_0ArgsCall(Level.DEBUG, null, str, null);
        }
    }

    @Override // hk.d
    public void error(String str) {
        if (isErrorEnabled()) {
            handle_0ArgsCall(Level.ERROR, null, str, null);
        }
    }

    public abstract String getFullyQualifiedCallerName();

    @Override // hk.d
    public String getName() {
        return this.name;
    }

    public abstract void handleNormalizedLoggingCall(Level level, Marker marker, String str, Object[] objArr, Throwable th2);

    @Override // hk.d
    public void info(String str) {
        if (isInfoEnabled()) {
            handle_0ArgsCall(Level.INFO, null, str, null);
        }
    }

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
    public void trace(String str) {
        if (isTraceEnabled()) {
            handle_0ArgsCall(Level.TRACE, null, str, null);
        }
    }

    @Override // hk.d
    public void warn(String str) {
        if (isWarnEnabled()) {
            handle_0ArgsCall(Level.WARN, null, str, null);
        }
    }

    @Override // hk.d
    public void debug(String str, Object obj) {
        if (isDebugEnabled()) {
            handle_1ArgsCall(Level.DEBUG, null, str, obj);
        }
    }

    @Override // hk.d
    public void error(String str, Object obj) {
        if (isErrorEnabled()) {
            handle_1ArgsCall(Level.ERROR, null, str, obj);
        }
    }

    @Override // hk.d
    public void info(String str, Object obj) {
        if (isInfoEnabled()) {
            handle_1ArgsCall(Level.INFO, null, str, obj);
        }
    }

    @Override // hk.d
    public void trace(String str, Object obj) {
        if (isTraceEnabled()) {
            handle_1ArgsCall(Level.TRACE, null, str, obj);
        }
    }

    @Override // hk.d
    public void warn(String str, Object obj) {
        if (isWarnEnabled()) {
            handle_1ArgsCall(Level.WARN, null, str, obj);
        }
    }

    @Override // hk.d
    public void debug(String str, Object obj, Object obj2) {
        if (isDebugEnabled()) {
            handle2ArgsCall(Level.DEBUG, null, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void error(String str, Object obj, Object obj2) {
        if (isErrorEnabled()) {
            handle2ArgsCall(Level.ERROR, null, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void info(String str, Object obj, Object obj2) {
        if (isInfoEnabled()) {
            handle2ArgsCall(Level.INFO, null, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void trace(String str, Object obj, Object obj2) {
        if (isTraceEnabled()) {
            handle2ArgsCall(Level.TRACE, null, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void warn(String str, Object obj, Object obj2) {
        if (isWarnEnabled()) {
            handle2ArgsCall(Level.WARN, null, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void debug(String str, Object... objArr) {
        if (isDebugEnabled()) {
            handleArgArrayCall(Level.DEBUG, null, str, objArr);
        }
    }

    @Override // hk.d
    public void error(String str, Object... objArr) {
        if (isErrorEnabled()) {
            handleArgArrayCall(Level.ERROR, null, str, objArr);
        }
    }

    @Override // hk.d
    public void info(String str, Object... objArr) {
        if (isInfoEnabled()) {
            handleArgArrayCall(Level.INFO, null, str, objArr);
        }
    }

    @Override // hk.d
    public void trace(String str, Object... objArr) {
        if (isTraceEnabled()) {
            handleArgArrayCall(Level.TRACE, null, str, objArr);
        }
    }

    @Override // hk.d
    public void warn(String str, Object... objArr) {
        if (isWarnEnabled()) {
            handleArgArrayCall(Level.WARN, null, str, objArr);
        }
    }

    @Override // hk.d
    public void debug(String str, Throwable th2) {
        if (isDebugEnabled()) {
            handle_0ArgsCall(Level.DEBUG, null, str, th2);
        }
    }

    @Override // hk.d
    public void error(String str, Throwable th2) {
        if (isErrorEnabled()) {
            handle_0ArgsCall(Level.ERROR, null, str, th2);
        }
    }

    @Override // hk.d
    public void info(String str, Throwable th2) {
        if (isInfoEnabled()) {
            handle_0ArgsCall(Level.INFO, null, str, th2);
        }
    }

    @Override // hk.d
    public void trace(String str, Throwable th2) {
        if (isTraceEnabled()) {
            handle_0ArgsCall(Level.TRACE, null, str, th2);
        }
    }

    @Override // hk.d
    public void warn(String str, Throwable th2) {
        if (isWarnEnabled()) {
            handle_0ArgsCall(Level.WARN, null, str, th2);
        }
    }

    @Override // hk.d
    public void debug(Marker marker, String str) {
        if (isDebugEnabled(marker)) {
            handle_0ArgsCall(Level.DEBUG, marker, str, null);
        }
    }

    @Override // hk.d
    public void error(Marker marker, String str) {
        if (isErrorEnabled(marker)) {
            handle_0ArgsCall(Level.ERROR, marker, str, null);
        }
    }

    @Override // hk.d
    public void info(Marker marker, String str) {
        if (isInfoEnabled(marker)) {
            handle_0ArgsCall(Level.INFO, marker, str, null);
        }
    }

    @Override // hk.d
    public void trace(Marker marker, String str) {
        if (isTraceEnabled(marker)) {
            handle_0ArgsCall(Level.TRACE, marker, str, null);
        }
    }

    @Override // hk.d
    public void warn(Marker marker, String str) {
        if (isWarnEnabled(marker)) {
            handle_0ArgsCall(Level.WARN, marker, str, null);
        }
    }

    @Override // hk.d
    public void debug(Marker marker, String str, Object obj) {
        if (isDebugEnabled(marker)) {
            handle_1ArgsCall(Level.DEBUG, marker, str, obj);
        }
    }

    @Override // hk.d
    public void error(Marker marker, String str, Object obj) {
        if (isErrorEnabled(marker)) {
            handle_1ArgsCall(Level.ERROR, marker, str, obj);
        }
    }

    @Override // hk.d
    public void info(Marker marker, String str, Object obj) {
        if (isInfoEnabled(marker)) {
            handle_1ArgsCall(Level.INFO, marker, str, obj);
        }
    }

    @Override // hk.d
    public void trace(Marker marker, String str, Object obj) {
        if (isTraceEnabled(marker)) {
            handle_1ArgsCall(Level.TRACE, marker, str, obj);
        }
    }

    @Override // hk.d
    public void warn(Marker marker, String str, Object obj) {
        if (isWarnEnabled(marker)) {
            handle_1ArgsCall(Level.WARN, marker, str, obj);
        }
    }

    @Override // hk.d
    public void debug(Marker marker, String str, Object obj, Object obj2) {
        if (isDebugEnabled(marker)) {
            handle2ArgsCall(Level.DEBUG, marker, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void error(Marker marker, String str, Object obj, Object obj2) {
        if (isErrorEnabled(marker)) {
            handle2ArgsCall(Level.ERROR, marker, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void info(Marker marker, String str, Object obj, Object obj2) {
        if (isInfoEnabled(marker)) {
            handle2ArgsCall(Level.INFO, marker, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void trace(Marker marker, String str, Object obj, Object obj2) {
        if (isTraceEnabled(marker)) {
            handle2ArgsCall(Level.TRACE, marker, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void warn(Marker marker, String str, Object obj, Object obj2) {
        if (isWarnEnabled(marker)) {
            handle2ArgsCall(Level.WARN, marker, str, obj, obj2);
        }
    }

    @Override // hk.d
    public void debug(Marker marker, String str, Object... objArr) {
        if (isDebugEnabled(marker)) {
            handleArgArrayCall(Level.DEBUG, marker, str, objArr);
        }
    }

    @Override // hk.d
    public void error(Marker marker, String str, Object... objArr) {
        if (isErrorEnabled(marker)) {
            handleArgArrayCall(Level.ERROR, marker, str, objArr);
        }
    }

    @Override // hk.d
    public void info(Marker marker, String str, Object... objArr) {
        if (isInfoEnabled(marker)) {
            handleArgArrayCall(Level.INFO, marker, str, objArr);
        }
    }

    @Override // hk.d
    public void trace(Marker marker, String str, Object... objArr) {
        if (isTraceEnabled(marker)) {
            handleArgArrayCall(Level.TRACE, marker, str, objArr);
        }
    }

    @Override // hk.d
    public void warn(Marker marker, String str, Object... objArr) {
        if (isWarnEnabled(marker)) {
            handleArgArrayCall(Level.WARN, marker, str, objArr);
        }
    }

    @Override // hk.d
    public void debug(Marker marker, String str, Throwable th2) {
        if (isDebugEnabled(marker)) {
            handle_0ArgsCall(Level.DEBUG, marker, str, th2);
        }
    }

    @Override // hk.d
    public void error(Marker marker, String str, Throwable th2) {
        if (isErrorEnabled(marker)) {
            handle_0ArgsCall(Level.ERROR, marker, str, th2);
        }
    }

    @Override // hk.d
    public void info(Marker marker, String str, Throwable th2) {
        if (isInfoEnabled(marker)) {
            handle_0ArgsCall(Level.INFO, marker, str, th2);
        }
    }

    @Override // hk.d
    public void trace(Marker marker, String str, Throwable th2) {
        if (isTraceEnabled(marker)) {
            handle_0ArgsCall(Level.TRACE, marker, str, th2);
        }
    }

    @Override // hk.d
    public void warn(Marker marker, String str, Throwable th2) {
        if (isWarnEnabled(marker)) {
            handle_0ArgsCall(Level.WARN, marker, str, th2);
        }
    }
}
