package org.slf4j.helpers;

import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes7.dex */
public abstract class LegacyAbstractLogger extends AbstractLogger {
    private static final long serialVersionUID = -7041884104854048950L;

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atDebug() {
        return hk.c.a(this);
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atError() {
        return hk.c.b(this);
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atInfo() {
        return hk.c.c(this);
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atLevel(Level level) {
        return hk.c.d(this, level);
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atTrace() {
        return hk.c.e(this);
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c atWarn() {
        return hk.c.f(this);
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public abstract /* synthetic */ boolean isDebugEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public boolean isDebugEnabled(Marker marker) {
        return isDebugEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public /* bridge */ /* synthetic */ boolean isEnabledForLevel(Level level) {
        return hk.c.g(this, level);
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public abstract /* synthetic */ boolean isErrorEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public boolean isErrorEnabled(Marker marker) {
        return isErrorEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public abstract /* synthetic */ boolean isInfoEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public boolean isInfoEnabled(Marker marker) {
        return isInfoEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public abstract /* synthetic */ boolean isTraceEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public boolean isTraceEnabled(Marker marker) {
        return isTraceEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public abstract /* synthetic */ boolean isWarnEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public boolean isWarnEnabled(Marker marker) {
        return isWarnEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, hk.d
    public /* bridge */ /* synthetic */ org.slf4j.spi.c makeLoggingEventBuilder(Level level) {
        return hk.c.h(this, level);
    }
}
