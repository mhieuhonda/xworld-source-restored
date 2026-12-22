package rxhttp.wrapper.utils;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f45374a = System.nanoTime();

    public long tookMs() {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.f45374a);
    }
}
