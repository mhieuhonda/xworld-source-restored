package org.slf4j.spi;

import java.util.function.Supplier;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes7.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f36580a = new e();

    public static c singleton() {
        return f36580a;
    }

    @Override // org.slf4j.spi.c
    public c addArgument(Object obj) {
        return singleton();
    }

    @Override // org.slf4j.spi.c
    public c addKeyValue(String str, Object obj) {
        return singleton();
    }

    @Override // org.slf4j.spi.c
    public c addMarker(Marker marker) {
        return singleton();
    }

    @Override // org.slf4j.spi.c
    public void log(String str) {
    }

    @Override // org.slf4j.spi.c
    public c setCause(Throwable th2) {
        return singleton();
    }

    @Override // org.slf4j.spi.c
    public c addArgument(Supplier<?> supplier) {
        return singleton();
    }

    @Override // org.slf4j.spi.c
    public c addKeyValue(String str, Supplier<Object> supplier) {
        return singleton();
    }

    @Override // org.slf4j.spi.c
    public void log(String str, Object obj) {
    }

    @Override // org.slf4j.spi.c
    public void log(String str, Object obj, Object obj2) {
    }

    @Override // org.slf4j.spi.c
    public void log(String str, Object... objArr) {
    }

    @Override // org.slf4j.spi.c
    public void log(Supplier<String> supplier) {
    }
}
