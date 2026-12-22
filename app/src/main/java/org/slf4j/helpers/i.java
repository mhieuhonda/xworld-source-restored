package org.slf4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import org.slf4j.Marker;
import org.slf4j.event.EventRecodingLogger;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes7.dex */
public class i implements hk.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile hk.d f36564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f36565c;
    public final boolean createdPostInitialization;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Method f36566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EventRecodingLogger f36567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Queue f36568f;

    public i(String str, Queue<org.slf4j.event.e> queue, boolean z10) {
        this.f36563a = str;
        this.f36568f = queue;
        this.createdPostInitialization = z10;
    }

    public final hk.d a() {
        if (this.f36567e == null) {
            this.f36567e = new EventRecodingLogger(this, this.f36568f);
        }
        return this.f36567e;
    }

    @Override // hk.d
    public org.slf4j.spi.c atDebug() {
        return delegate().atDebug();
    }

    @Override // hk.d
    public org.slf4j.spi.c atError() {
        return delegate().atError();
    }

    @Override // hk.d
    public org.slf4j.spi.c atInfo() {
        return delegate().atInfo();
    }

    @Override // hk.d
    public org.slf4j.spi.c atLevel(Level level) {
        return delegate().atLevel(level);
    }

    @Override // hk.d
    public org.slf4j.spi.c atTrace() {
        return delegate().atTrace();
    }

    @Override // hk.d
    public org.slf4j.spi.c atWarn() {
        return delegate().atWarn();
    }

    @Override // hk.d
    public void debug(String str) {
        delegate().debug(str);
    }

    public hk.d delegate() {
        return this.f36564b != null ? this.f36564b : this.createdPostInitialization ? NOPLogger.NOP_LOGGER : a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f36563a.equals(((i) obj).f36563a);
    }

    @Override // hk.d
    public void error(String str) {
        delegate().error(str);
    }

    @Override // hk.d
    public String getName() {
        return this.f36563a;
    }

    public int hashCode() {
        return this.f36563a.hashCode();
    }

    @Override // hk.d
    public void info(String str) {
        delegate().info(str);
    }

    @Override // hk.d
    public boolean isDebugEnabled() {
        return delegate().isDebugEnabled();
    }

    public boolean isDelegateEventAware() {
        Boolean bool = this.f36565c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f36566d = this.f36564b.getClass().getMethod("log", org.slf4j.event.d.class);
            this.f36565c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f36565c = Boolean.FALSE;
        }
        return this.f36565c.booleanValue();
    }

    public boolean isDelegateNOP() {
        return this.f36564b instanceof NOPLogger;
    }

    public boolean isDelegateNull() {
        return this.f36564b == null;
    }

    @Override // hk.d
    public boolean isEnabledForLevel(Level level) {
        return delegate().isEnabledForLevel(level);
    }

    @Override // hk.d
    public boolean isErrorEnabled() {
        return delegate().isErrorEnabled();
    }

    @Override // hk.d
    public boolean isInfoEnabled() {
        return delegate().isInfoEnabled();
    }

    @Override // hk.d
    public boolean isTraceEnabled() {
        return delegate().isTraceEnabled();
    }

    @Override // hk.d
    public boolean isWarnEnabled() {
        return delegate().isWarnEnabled();
    }

    public void log(org.slf4j.event.d dVar) {
        if (isDelegateEventAware()) {
            try {
                this.f36566d.invoke(this.f36564b, dVar);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    @Override // hk.d
    public org.slf4j.spi.c makeLoggingEventBuilder(Level level) {
        return delegate().makeLoggingEventBuilder(level);
    }

    public void setDelegate(hk.d dVar) {
        this.f36564b = dVar;
    }

    @Override // hk.d
    public void trace(String str) {
        delegate().trace(str);
    }

    @Override // hk.d
    public void warn(String str) {
        delegate().warn(str);
    }

    @Override // hk.d
    public void debug(String str, Object obj) {
        delegate().debug(str, obj);
    }

    @Override // hk.d
    public void error(String str, Object obj) {
        delegate().error(str, obj);
    }

    @Override // hk.d
    public void info(String str, Object obj) {
        delegate().info(str, obj);
    }

    @Override // hk.d
    public boolean isDebugEnabled(Marker marker) {
        return delegate().isDebugEnabled(marker);
    }

    @Override // hk.d
    public boolean isErrorEnabled(Marker marker) {
        return delegate().isErrorEnabled(marker);
    }

    @Override // hk.d
    public boolean isInfoEnabled(Marker marker) {
        return delegate().isInfoEnabled(marker);
    }

    @Override // hk.d
    public boolean isTraceEnabled(Marker marker) {
        return delegate().isTraceEnabled(marker);
    }

    @Override // hk.d
    public boolean isWarnEnabled(Marker marker) {
        return delegate().isWarnEnabled(marker);
    }

    @Override // hk.d
    public void trace(String str, Object obj) {
        delegate().trace(str, obj);
    }

    @Override // hk.d
    public void warn(String str, Object obj) {
        delegate().warn(str, obj);
    }

    @Override // hk.d
    public void debug(String str, Object obj, Object obj2) {
        delegate().debug(str, obj, obj2);
    }

    @Override // hk.d
    public void error(String str, Object obj, Object obj2) {
        delegate().error(str, obj, obj2);
    }

    @Override // hk.d
    public void info(String str, Object obj, Object obj2) {
        delegate().info(str, obj, obj2);
    }

    @Override // hk.d
    public void trace(String str, Object obj, Object obj2) {
        delegate().trace(str, obj, obj2);
    }

    @Override // hk.d
    public void warn(String str, Object obj, Object obj2) {
        delegate().warn(str, obj, obj2);
    }

    @Override // hk.d
    public void debug(String str, Object... objArr) {
        delegate().debug(str, objArr);
    }

    @Override // hk.d
    public void error(String str, Object... objArr) {
        delegate().error(str, objArr);
    }

    @Override // hk.d
    public void info(String str, Object... objArr) {
        delegate().info(str, objArr);
    }

    @Override // hk.d
    public void trace(String str, Object... objArr) {
        delegate().trace(str, objArr);
    }

    @Override // hk.d
    public void warn(String str, Object... objArr) {
        delegate().warn(str, objArr);
    }

    @Override // hk.d
    public void debug(String str, Throwable th2) {
        delegate().debug(str, th2);
    }

    @Override // hk.d
    public void error(String str, Throwable th2) {
        delegate().error(str, th2);
    }

    @Override // hk.d
    public void info(String str, Throwable th2) {
        delegate().info(str, th2);
    }

    @Override // hk.d
    public void trace(String str, Throwable th2) {
        delegate().trace(str, th2);
    }

    @Override // hk.d
    public void warn(String str, Throwable th2) {
        delegate().warn(str, th2);
    }

    @Override // hk.d
    public void debug(Marker marker, String str) {
        delegate().debug(marker, str);
    }

    @Override // hk.d
    public void error(Marker marker, String str) {
        delegate().error(marker, str);
    }

    @Override // hk.d
    public void info(Marker marker, String str) {
        delegate().info(marker, str);
    }

    @Override // hk.d
    public void trace(Marker marker, String str) {
        delegate().trace(marker, str);
    }

    @Override // hk.d
    public void warn(Marker marker, String str) {
        delegate().warn(marker, str);
    }

    @Override // hk.d
    public void debug(Marker marker, String str, Object obj) {
        delegate().debug(marker, str, obj);
    }

    @Override // hk.d
    public void error(Marker marker, String str, Object obj) {
        delegate().error(marker, str, obj);
    }

    @Override // hk.d
    public void info(Marker marker, String str, Object obj) {
        delegate().info(marker, str, obj);
    }

    @Override // hk.d
    public void trace(Marker marker, String str, Object obj) {
        delegate().trace(marker, str, obj);
    }

    @Override // hk.d
    public void warn(Marker marker, String str, Object obj) {
        delegate().warn(marker, str, obj);
    }

    @Override // hk.d
    public void debug(Marker marker, String str, Object obj, Object obj2) {
        delegate().debug(marker, str, obj, obj2);
    }

    @Override // hk.d
    public void error(Marker marker, String str, Object obj, Object obj2) {
        delegate().error(marker, str, obj, obj2);
    }

    @Override // hk.d
    public void info(Marker marker, String str, Object obj, Object obj2) {
        delegate().info(marker, str, obj, obj2);
    }

    @Override // hk.d
    public void trace(Marker marker, String str, Object obj, Object obj2) {
        delegate().trace(marker, str, obj, obj2);
    }

    @Override // hk.d
    public void warn(Marker marker, String str, Object obj, Object obj2) {
        delegate().warn(marker, str, obj, obj2);
    }

    @Override // hk.d
    public void debug(Marker marker, String str, Object... objArr) {
        delegate().debug(marker, str, objArr);
    }

    @Override // hk.d
    public void error(Marker marker, String str, Object... objArr) {
        delegate().error(marker, str, objArr);
    }

    @Override // hk.d
    public void info(Marker marker, String str, Object... objArr) {
        delegate().info(marker, str, objArr);
    }

    @Override // hk.d
    public void trace(Marker marker, String str, Object... objArr) {
        delegate().trace(marker, str, objArr);
    }

    @Override // hk.d
    public void warn(Marker marker, String str, Object... objArr) {
        delegate().warn(marker, str, objArr);
    }

    @Override // hk.d
    public void debug(Marker marker, String str, Throwable th2) {
        delegate().debug(marker, str, th2);
    }

    @Override // hk.d
    public void error(Marker marker, String str, Throwable th2) {
        delegate().error(marker, str, th2);
    }

    @Override // hk.d
    public void info(Marker marker, String str, Throwable th2) {
        delegate().info(marker, str, th2);
    }

    @Override // hk.d
    public void trace(Marker marker, String str, Throwable th2) {
        delegate().trace(marker, str, th2);
    }

    @Override // hk.d
    public void warn(Marker marker, String str, Throwable th2) {
        delegate().warn(marker, str, th2);
    }
}
