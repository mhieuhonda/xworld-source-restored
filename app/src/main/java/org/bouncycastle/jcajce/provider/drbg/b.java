package org.bouncycastle.jcajce.provider.drbg;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bouncycastle.util.o;

/* JADX INFO: loaded from: classes7.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f35450e = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35451a = a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f35452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f35453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f35454d;

    public b(c cVar, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.f35454d = cVar;
        this.f35452b = atomicBoolean;
        this.f35453c = atomicReference;
    }

    public static long a() {
        String propertyValue = o.getPropertyValue("org.bouncycastle.drbg.gather_pause_secs");
        if (propertyValue != null) {
            try {
                return Long.parseLong(propertyValue) * 1000;
            } catch (Exception unused) {
            }
        }
        return 5000L;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f35453c.set(this.f35454d.getEntropy(this.f35451a));
            this.f35452b.set(true);
        } catch (InterruptedException unused) {
            Logger logger = f35450e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine("entropy request interrupted - exiting");
            }
            Thread.currentThread().interrupt();
        }
    }
}
