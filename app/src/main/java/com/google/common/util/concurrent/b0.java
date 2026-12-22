package com.google.common.util.concurrent;

import j$.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b0 {
    public static void a(Service service, Duration duration) throws TimeoutException {
        service.awaitRunning(Internal.toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }

    public static void b(Service service, Duration duration) throws TimeoutException {
        service.awaitTerminated(Internal.toNanosSaturated(duration), TimeUnit.NANOSECONDS);
    }
}
