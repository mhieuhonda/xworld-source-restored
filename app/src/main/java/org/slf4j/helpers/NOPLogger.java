package org.slf4j.helpers;

import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes7.dex */
public class NOPLogger extends NamedLoggerBase implements hk.d {
    public static final NOPLogger NOP_LOGGER = new NOPLogger();
    private static final long serialVersionUID = -517220405410904473L;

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
    public final void debug(String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public String getName() {
        return "NOP";
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final boolean isDebugEnabled() {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ boolean isEnabledForLevel(Level level) {
        return hk.c.g(this, level);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final boolean isErrorEnabled() {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final boolean isInfoEnabled() {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final boolean isTraceEnabled() {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final boolean isWarnEnabled() {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c makeLoggingEventBuilder(Level level) {
        return hk.c.h(this, level);
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void debug(String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final boolean isDebugEnabled(Marker marker) {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final boolean isErrorEnabled(Marker marker) {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public boolean isInfoEnabled(Marker marker) {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final boolean isTraceEnabled(Marker marker) {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final boolean isWarnEnabled(Marker marker) {
        return false;
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void debug(String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void debug(String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void debug(String str, Object... objArr) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(String str, Object... objArr) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(String str, Object... objArr) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(String str, Object... objArr) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(String str, Object... objArr) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void debug(Marker marker, String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(Marker marker, String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(Marker marker, String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(Marker marker, String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(Marker marker, String str) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void debug(Marker marker, String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(Marker marker, String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(Marker marker, String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(Marker marker, String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(Marker marker, String str, Object obj) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void debug(Marker marker, String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(Marker marker, String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(Marker marker, String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(Marker marker, String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(Marker marker, String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void debug(Marker marker, String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(Marker marker, String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(Marker marker, String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(Marker marker, String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(Marker marker, String str, Throwable th2) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void debug(Marker marker, String str, Object... objArr) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void error(Marker marker, String str, Object... objArr) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void info(Marker marker, String str, Object... objArr) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void trace(Marker marker, String str, Object... objArr) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase, hk.d
    public final void warn(Marker marker, String str, Object... objArr) {
    }
}
