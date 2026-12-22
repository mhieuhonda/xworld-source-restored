package org.slf4j.event;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Marker;
import org.slf4j.helpers.i;

/* JADX INFO: loaded from: classes7.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Level f36540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f36541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f36542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f36543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f36544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f36545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f36546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f36547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f36548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Throwable f36549j;

    public void addMarker(Marker marker) {
        if (marker == null) {
            return;
        }
        if (this.f36541b == null) {
            this.f36541b = new ArrayList(2);
        }
        this.f36541b.add(marker);
    }

    @Override // org.slf4j.event.d
    public Object[] getArgumentArray() {
        return this.f36546g;
    }

    @Override // org.slf4j.event.d
    public List<Object> getArguments() {
        Object[] objArr = this.f36546g;
        if (objArr == null) {
            return null;
        }
        return Arrays.asList(objArr);
    }

    @Override // org.slf4j.event.d
    public /* bridge */ /* synthetic */ String getCallerBoundary() {
        return c.a(this);
    }

    @Override // org.slf4j.event.d
    public List<b> getKeyValuePairs() {
        return this.f36547h;
    }

    @Override // org.slf4j.event.d
    public Level getLevel() {
        return this.f36540a;
    }

    public i getLogger() {
        return this.f36543d;
    }

    @Override // org.slf4j.event.d
    public String getLoggerName() {
        return this.f36542c;
    }

    @Override // org.slf4j.event.d
    public List<Marker> getMarkers() {
        return this.f36541b;
    }

    @Override // org.slf4j.event.d
    public String getMessage() {
        return this.f36545f;
    }

    @Override // org.slf4j.event.d
    public String getThreadName() {
        return this.f36544e;
    }

    @Override // org.slf4j.event.d
    public Throwable getThrowable() {
        return this.f36549j;
    }

    @Override // org.slf4j.event.d
    public long getTimeStamp() {
        return this.f36548i;
    }

    public void setArgumentArray(Object[] objArr) {
        this.f36546g = objArr;
    }

    public void setLevel(Level level) {
        this.f36540a = level;
    }

    public void setLogger(i iVar) {
        this.f36543d = iVar;
    }

    public void setLoggerName(String str) {
        this.f36542c = str;
    }

    public void setMessage(String str) {
        this.f36545f = str;
    }

    public void setThreadName(String str) {
        this.f36544e = str;
    }

    public void setThrowable(Throwable th2) {
        this.f36549j = th2;
    }

    public void setTimeStamp(long j10) {
        this.f36548i = j10;
    }
}
