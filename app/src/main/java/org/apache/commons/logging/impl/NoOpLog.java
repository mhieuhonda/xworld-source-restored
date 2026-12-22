package org.apache.commons.logging.impl;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class NoOpLog implements org.apache.commons.logging.a, Serializable {
    private static final long serialVersionUID = 561423906191706148L;

    public NoOpLog() {
    }

    @Override // org.apache.commons.logging.a
    public void debug(Object obj) {
    }

    @Override // org.apache.commons.logging.a
    public void error(Object obj) {
    }

    @Override // org.apache.commons.logging.a
    public void fatal(Object obj) {
    }

    @Override // org.apache.commons.logging.a
    public void info(Object obj) {
    }

    @Override // org.apache.commons.logging.a
    public final boolean isDebugEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.a
    public final boolean isErrorEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.a
    public final boolean isFatalEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.a
    public final boolean isInfoEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.a
    public final boolean isTraceEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.a
    public final boolean isWarnEnabled() {
        return false;
    }

    @Override // org.apache.commons.logging.a
    public void trace(Object obj) {
    }

    @Override // org.apache.commons.logging.a
    public void warn(Object obj) {
    }

    public NoOpLog(String str) {
    }

    @Override // org.apache.commons.logging.a
    public void debug(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.a
    public void error(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.a
    public void fatal(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.a
    public void info(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.a
    public void trace(Object obj, Throwable th2) {
    }

    @Override // org.apache.commons.logging.a
    public void warn(Object obj, Throwable th2) {
    }
}
