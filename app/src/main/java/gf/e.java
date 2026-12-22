package gf;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f25242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f25243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f25244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f25245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f25246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f25247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Object f25248h;

    public e(String str, Object obj, Object obj2, long j10, TimeUnit timeUnit) {
        jf.a.notNull(obj, "Route");
        jf.a.notNull(obj2, "Connection");
        jf.a.notNull(timeUnit, "Time unit");
        this.f25241a = str;
        this.f25242b = obj;
        this.f25243c = obj2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f25244d = jCurrentTimeMillis;
        this.f25246f = jCurrentTimeMillis;
        long j11 = LongCompanionObject.MAX_VALUE;
        if (j10 > 0) {
            long millis = jCurrentTimeMillis + timeUnit.toMillis(j10);
            this.f25245e = millis > 0 ? millis : j11;
        } else {
            this.f25245e = LongCompanionObject.MAX_VALUE;
        }
        this.f25247g = this.f25245e;
    }

    public abstract void close();

    public Object getConnection() {
        return this.f25243c;
    }

    public long getCreated() {
        return this.f25244d;
    }

    public synchronized long getExpiry() {
        return this.f25247g;
    }

    public String getId() {
        return this.f25241a;
    }

    public Object getRoute() {
        return this.f25242b;
    }

    public Object getState() {
        return this.f25248h;
    }

    public synchronized long getUpdated() {
        return this.f25246f;
    }

    @Deprecated
    public long getValidUnit() {
        return this.f25245e;
    }

    public long getValidityDeadline() {
        return this.f25245e;
    }

    public abstract boolean isClosed();

    public synchronized boolean isExpired(long j10) {
        return j10 >= this.f25247g;
    }

    public void setState(Object obj) {
        this.f25248h = obj;
    }

    public String toString() {
        return "[id:" + this.f25241a + "][route:" + this.f25242b + "][state:" + this.f25248h + "]";
    }

    public synchronized void updateExpiry(long j10, TimeUnit timeUnit) {
        try {
            jf.a.notNull(timeUnit, "Time unit");
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f25246f = jCurrentTimeMillis;
            this.f25247g = Math.min(j10 > 0 ? jCurrentTimeMillis + timeUnit.toMillis(j10) : LongCompanionObject.MAX_VALUE, this.f25245e);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public e(String str, Object obj, Object obj2) {
        this(str, obj, obj2, 0L, TimeUnit.MILLISECONDS);
    }
}
