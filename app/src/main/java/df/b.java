package df;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.conn.k;

/* JADX INFO: loaded from: classes7.dex */
public class b implements org.apache.http.conn.f, ue.a, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f24168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f24169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.apache.http.h f24170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f24171d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f24172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f24173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f24174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile TimeUnit f24175h;

    public b(org.apache.commons.logging.a aVar, k kVar, org.apache.http.h hVar) {
        this.f24168a = aVar;
        this.f24169b = kVar;
        this.f24170c = hVar;
    }

    public final void a(boolean z10) {
        k kVar;
        org.apache.http.h hVar;
        TimeUnit timeUnit;
        if (this.f24171d.compareAndSet(false, true)) {
            synchronized (this.f24170c) {
                try {
                    if (z10) {
                        this.f24169b.releaseConnection(this.f24170c, this.f24173f, this.f24174g, this.f24175h);
                    } else {
                        try {
                            this.f24170c.close();
                            this.f24168a.debug("Connection discarded");
                            kVar = this.f24169b;
                            hVar = this.f24170c;
                            timeUnit = TimeUnit.MILLISECONDS;
                        } catch (IOException e10) {
                            if (this.f24168a.isDebugEnabled()) {
                                this.f24168a.debug(e10.getMessage(), e10);
                            }
                            kVar = this.f24169b;
                            hVar = this.f24170c;
                            timeUnit = TimeUnit.MILLISECONDS;
                        }
                        kVar.releaseConnection(hVar, null, 0L, timeUnit);
                    }
                } catch (Throwable th2) {
                    this.f24169b.releaseConnection(this.f24170c, null, 0L, TimeUnit.MILLISECONDS);
                    throw th2;
                }
            }
        }
    }

    @Override // org.apache.http.conn.f
    public void abortConnection() {
        if (this.f24171d.compareAndSet(false, true)) {
            synchronized (this.f24170c) {
                try {
                    try {
                        this.f24170c.shutdown();
                        this.f24168a.debug("Connection discarded");
                        this.f24169b.releaseConnection(this.f24170c, null, 0L, TimeUnit.MILLISECONDS);
                    } catch (IOException e10) {
                        if (this.f24168a.isDebugEnabled()) {
                            this.f24168a.debug(e10.getMessage(), e10);
                        }
                    }
                } finally {
                    this.f24169b.releaseConnection(this.f24170c, null, 0L, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    @Override // ue.a
    public boolean cancel() {
        boolean z10 = this.f24171d.get();
        this.f24168a.debug("Cancelling request execution");
        abortConnection();
        return !z10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(false);
    }

    public boolean isReleased() {
        return this.f24171d.get();
    }

    public boolean isReusable() {
        return this.f24172e;
    }

    public void markNonReusable() {
        this.f24172e = false;
    }

    public void markReusable() {
        this.f24172e = true;
    }

    @Override // org.apache.http.conn.f
    public void releaseConnection() {
        a(this.f24172e);
    }

    public void setState(Object obj) {
        this.f24173f = obj;
    }

    public void setValidFor(long j10, TimeUnit timeUnit) {
        synchronized (this.f24170c) {
            this.f24174g = j10;
            this.f24175h = timeUnit;
        }
    }
}
