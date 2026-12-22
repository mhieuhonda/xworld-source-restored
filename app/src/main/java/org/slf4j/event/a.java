package org.slf4j.event;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes7.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hk.d f36530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Level f36531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f36532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f36533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f36534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f36535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f36536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f36537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f36538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f36539j;

    public a(Level level, hk.d dVar) {
        this.f36530a = dVar;
        this.f36531b = level;
    }

    public final List a() {
        if (this.f36534e == null) {
            this.f36534e = new ArrayList(3);
        }
        return this.f36534e;
    }

    public void addArgument(Object obj) {
        a().add(obj);
    }

    public void addArguments(Object... objArr) {
        a().addAll(Arrays.asList(objArr));
    }

    public void addKeyValue(String str, Object obj) {
        b().add(new b(str, obj));
    }

    public void addMarker(Marker marker) {
        if (this.f36533d == null) {
            this.f36533d = new ArrayList(2);
        }
        this.f36533d.add(marker);
    }

    public final List b() {
        if (this.f36535f == null) {
            this.f36535f = new ArrayList(4);
        }
        return this.f36535f;
    }

    @Override // org.slf4j.event.d
    public Object[] getArgumentArray() {
        List list = this.f36534e;
        if (list == null) {
            return null;
        }
        return list.toArray();
    }

    @Override // org.slf4j.event.d
    public List<Object> getArguments() {
        return this.f36534e;
    }

    @Override // org.slf4j.event.d
    public String getCallerBoundary() {
        return this.f36539j;
    }

    @Override // org.slf4j.event.d
    public List<b> getKeyValuePairs() {
        return this.f36535f;
    }

    @Override // org.slf4j.event.d
    public Level getLevel() {
        return this.f36531b;
    }

    @Override // org.slf4j.event.d
    public String getLoggerName() {
        return this.f36530a.getName();
    }

    @Override // org.slf4j.event.d
    public List<Marker> getMarkers() {
        return this.f36533d;
    }

    @Override // org.slf4j.event.d
    public String getMessage() {
        return this.f36532c;
    }

    @Override // org.slf4j.event.d
    public String getThreadName() {
        return this.f36537h;
    }

    @Override // org.slf4j.event.d
    public Throwable getThrowable() {
        return this.f36536g;
    }

    @Override // org.slf4j.event.d
    public long getTimeStamp() {
        return this.f36538i;
    }

    public void setCallerBoundary(String str) {
        this.f36539j = str;
    }

    public void setMessage(String str) {
        this.f36532c = str;
    }

    public void setThrowable(Throwable th2) {
        this.f36536g = th2;
    }
}
