package pl.droidsonroids.gif;

import b0.q;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ScheduledThreadPoolExecutor implements AutoCloseable {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f37650a = new d();
    }

    public static d d() {
        return b.f37650a;
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        q.a(this);
    }

    public d() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }
}
