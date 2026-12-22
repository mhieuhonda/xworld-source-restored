package fe;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f24844b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b1 f24848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReentrantLock f24849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Condition f24850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b1 f24851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Source f24852j;

    public static final class a implements b1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d1 f24853a = new d1();

        public a() {
        }

        @Override // fe.b1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ReentrantLock lock = w0.this.getLock();
            w0 w0Var = w0.this;
            lock.lock();
            try {
                if (w0Var.getSinkClosed$okio()) {
                    lock.unlock();
                    return;
                }
                b1 foldedSink$okio = w0Var.getFoldedSink$okio();
                if (foldedSink$okio == null) {
                    if (w0Var.getSourceClosed$okio() && w0Var.getBuffer$okio().size() > 0) {
                        throw new IOException("source is closed");
                    }
                    w0Var.setSinkClosed$okio(true);
                    w0Var.getCondition().signalAll();
                    foldedSink$okio = null;
                }
                Unit unit = Unit.INSTANCE;
                lock.unlock();
                if (foldedSink$okio != null) {
                    w0 w0Var2 = w0.this;
                    d1 d1VarTimeout = foldedSink$okio.timeout();
                    d1 d1VarTimeout2 = w0Var2.sink().timeout();
                    long jTimeoutNanos = d1VarTimeout.timeoutNanos();
                    long jMinTimeout = d1.Companion.minTimeout(d1VarTimeout2.timeoutNanos(), d1VarTimeout.timeoutNanos());
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    d1VarTimeout.timeout(jMinTimeout, timeUnit);
                    if (!d1VarTimeout.hasDeadline()) {
                        if (d1VarTimeout2.hasDeadline()) {
                            d1VarTimeout.deadlineNanoTime(d1VarTimeout2.deadlineNanoTime());
                        }
                        try {
                            foldedSink$okio.close();
                            d1VarTimeout.timeout(jTimeoutNanos, timeUnit);
                            if (d1VarTimeout2.hasDeadline()) {
                                d1VarTimeout.clearDeadline();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            d1VarTimeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                            if (d1VarTimeout2.hasDeadline()) {
                                d1VarTimeout.clearDeadline();
                            }
                            throw th2;
                        }
                    }
                    long jDeadlineNanoTime = d1VarTimeout.deadlineNanoTime();
                    if (d1VarTimeout2.hasDeadline()) {
                        d1VarTimeout.deadlineNanoTime(Math.min(d1VarTimeout.deadlineNanoTime(), d1VarTimeout2.deadlineNanoTime()));
                    }
                    try {
                        foldedSink$okio.close();
                        d1VarTimeout.timeout(jTimeoutNanos, timeUnit);
                        if (d1VarTimeout2.hasDeadline()) {
                            d1VarTimeout.deadlineNanoTime(jDeadlineNanoTime);
                        }
                    } catch (Throwable th3) {
                        d1VarTimeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                        if (d1VarTimeout2.hasDeadline()) {
                            d1VarTimeout.deadlineNanoTime(jDeadlineNanoTime);
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                lock.unlock();
                throw th4;
            }
        }

        @Override // fe.b1, java.io.Flushable
        public void flush() {
            ReentrantLock lock = w0.this.getLock();
            w0 w0Var = w0.this;
            lock.lock();
            try {
                if (w0Var.getSinkClosed$okio()) {
                    throw new IllegalStateException("closed");
                }
                if (w0Var.getCanceled$okio()) {
                    throw new IOException("canceled");
                }
                b1 foldedSink$okio = w0Var.getFoldedSink$okio();
                if (foldedSink$okio == null) {
                    if (w0Var.getSourceClosed$okio() && w0Var.getBuffer$okio().size() > 0) {
                        throw new IOException("source is closed");
                    }
                    foldedSink$okio = null;
                }
                Unit unit = Unit.INSTANCE;
                lock.unlock();
                if (foldedSink$okio != null) {
                    w0 w0Var2 = w0.this;
                    d1 d1VarTimeout = foldedSink$okio.timeout();
                    d1 d1VarTimeout2 = w0Var2.sink().timeout();
                    long jTimeoutNanos = d1VarTimeout.timeoutNanos();
                    long jMinTimeout = d1.Companion.minTimeout(d1VarTimeout2.timeoutNanos(), d1VarTimeout.timeoutNanos());
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    d1VarTimeout.timeout(jMinTimeout, timeUnit);
                    if (!d1VarTimeout.hasDeadline()) {
                        if (d1VarTimeout2.hasDeadline()) {
                            d1VarTimeout.deadlineNanoTime(d1VarTimeout2.deadlineNanoTime());
                        }
                        try {
                            foldedSink$okio.flush();
                            d1VarTimeout.timeout(jTimeoutNanos, timeUnit);
                            if (d1VarTimeout2.hasDeadline()) {
                                d1VarTimeout.clearDeadline();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            d1VarTimeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                            if (d1VarTimeout2.hasDeadline()) {
                                d1VarTimeout.clearDeadline();
                            }
                            throw th2;
                        }
                    }
                    long jDeadlineNanoTime = d1VarTimeout.deadlineNanoTime();
                    if (d1VarTimeout2.hasDeadline()) {
                        d1VarTimeout.deadlineNanoTime(Math.min(d1VarTimeout.deadlineNanoTime(), d1VarTimeout2.deadlineNanoTime()));
                    }
                    try {
                        foldedSink$okio.flush();
                        d1VarTimeout.timeout(jTimeoutNanos, timeUnit);
                        if (d1VarTimeout2.hasDeadline()) {
                            d1VarTimeout.deadlineNanoTime(jDeadlineNanoTime);
                        }
                    } catch (Throwable th3) {
                        d1VarTimeout.timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                        if (d1VarTimeout2.hasDeadline()) {
                            d1VarTimeout.deadlineNanoTime(jDeadlineNanoTime);
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                lock.unlock();
                throw th4;
            }
        }

        @Override // fe.b1
        public d1 timeout() {
            return this.f24853a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
        
            r1 = kotlin.Unit.INSTANCE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
        
            r0.unlock();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
        
            if (r2 == null) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
        
            r0 = r12.f24854b;
            r1 = r2.timeout();
            r0 = r0.sink().timeout();
            r3 = r1.timeoutNanos();
            r5 = fe.d1.Companion.minTimeout(r0.timeoutNanos(), r1.timeoutNanos());
            r7 = java.util.concurrent.TimeUnit.NANOSECONDS;
            r1.timeout(r5, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
        
            if (r1.hasDeadline() == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
        
            r5 = r1.deadlineNanoTime();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
        
            if (r0.hasDeadline() == false) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
        
            r1.deadlineNanoTime(java.lang.Math.min(r1.deadlineNanoTime(), r0.deadlineNanoTime()));
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c3, code lost:
        
            r2.write(r13, r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
        
            r1.timeout(r3, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00cd, code lost:
        
            if (r0.hasDeadline() == false) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00cf, code lost:
        
            r1.deadlineNanoTime(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00d2, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d3, code lost:
        
            r13 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
        
            r1.timeout(r3, java.util.concurrent.TimeUnit.NANOSECONDS);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
        
            if (r0.hasDeadline() != false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00df, code lost:
        
            r1.deadlineNanoTime(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00e2, code lost:
        
            throw r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00e7, code lost:
        
            if (r0.hasDeadline() == false) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
        
            r1.deadlineNanoTime(r0.deadlineNanoTime());
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00f0, code lost:
        
            r2.write(r13, r14);
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00f3, code lost:
        
            r1.timeout(r3, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00fa, code lost:
        
            if (r0.hasDeadline() == false) goto L81;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00fc, code lost:
        
            r1.clearDeadline();
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00ff, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0100, code lost:
        
            r13 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0101, code lost:
        
            r1.timeout(r3, java.util.concurrent.TimeUnit.NANOSECONDS);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010a, code lost:
        
            if (r0.hasDeadline() != false) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x010c, code lost:
        
            r1.clearDeadline();
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x010f, code lost:
        
            throw r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0110, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
        
            return;
         */
        @Override // fe.b1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void write(fe.d r13, long r14) {
            /*
                Method dump skipped, instruction units count: 291
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: fe.w0.a.write(fe.d, long):void");
        }
    }

    public static final class b implements Source {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d1 f24855a = new d1();

        public b() {
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ReentrantLock lock = w0.this.getLock();
            w0 w0Var = w0.this;
            lock.lock();
            try {
                w0Var.setSourceClosed$okio(true);
                w0Var.getCondition().signalAll();
                Unit unit = Unit.INSTANCE;
            } finally {
                lock.unlock();
            }
        }

        @Override // okio.Source
        public long read(d sink, long j10) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            ReentrantLock lock = w0.this.getLock();
            w0 w0Var = w0.this;
            lock.lock();
            try {
                if (w0Var.getSourceClosed$okio()) {
                    throw new IllegalStateException("closed");
                }
                if (w0Var.getCanceled$okio()) {
                    throw new IOException("canceled");
                }
                while (w0Var.getBuffer$okio().size() == 0) {
                    if (w0Var.getSinkClosed$okio()) {
                        lock.unlock();
                        return -1L;
                    }
                    this.f24855a.awaitSignal(w0Var.getCondition());
                    if (w0Var.getCanceled$okio()) {
                        throw new IOException("canceled");
                    }
                }
                long j11 = w0Var.getBuffer$okio().read(sink, j10);
                w0Var.getCondition().signalAll();
                lock.unlock();
                return j11;
            } catch (Throwable th2) {
                lock.unlock();
                throw th2;
            }
        }

        @Override // okio.Source
        public d1 timeout() {
            return this.f24855a;
        }
    }

    public w0(long j10) {
        this.f24843a = j10;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f24849g = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        this.f24850h = conditionNewCondition;
        if (j10 >= 1) {
            this.f24851i = new a();
            this.f24852j = new b();
        } else {
            throw new IllegalArgumentException(("maxBufferSize < 1: " + j10).toString());
        }
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_sink, reason: not valid java name */
    public final b1 m4850deprecated_sink() {
        return this.f24851i;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_source, reason: not valid java name */
    public final Source m4851deprecated_source() {
        return this.f24852j;
    }

    public final void cancel() {
        ReentrantLock reentrantLock = this.f24849g;
        reentrantLock.lock();
        try {
            this.f24845c = true;
            this.f24844b.clear();
            this.f24850h.signalAll();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void fold(@NotNull b1 sink) throws IOException {
        d dVar;
        boolean z10;
        Intrinsics.checkNotNullParameter(sink, "sink");
        while (true) {
            this.f24849g.lock();
            try {
                if (this.f24848f != null) {
                    throw new IllegalStateException("sink already folded");
                }
                if (this.f24845c) {
                    this.f24848f = sink;
                    throw new IOException("canceled");
                }
                boolean z11 = this.f24846d;
                d dVar2 = null;
                if (this.f24844b.exhausted()) {
                    this.f24847e = true;
                    this.f24848f = sink;
                    dVar = null;
                    z10 = true;
                } else {
                    dVar = new d();
                    d dVar3 = this.f24844b;
                    dVar.write(dVar3, dVar3.size());
                    this.f24850h.signalAll();
                    z10 = false;
                }
                Unit unit = Unit.INSTANCE;
                if (z10) {
                    if (z11) {
                        sink.close();
                        return;
                    }
                    return;
                }
                if (dVar == null) {
                    try {
                        Intrinsics.throwUninitializedPropertyAccessException("sinkBuffer");
                    } catch (Throwable th2) {
                        ReentrantLock reentrantLock = this.f24849g;
                        reentrantLock.lock();
                        try {
                            this.f24847e = true;
                            this.f24850h.signalAll();
                            Unit unit2 = Unit.INSTANCE;
                            throw th2;
                        } finally {
                            reentrantLock.unlock();
                        }
                    }
                } else {
                    dVar2 = dVar;
                }
                sink.write(dVar2, dVar.size());
                sink.flush();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @NotNull
    public final d getBuffer$okio() {
        return this.f24844b;
    }

    public final boolean getCanceled$okio() {
        return this.f24845c;
    }

    @NotNull
    public final Condition getCondition() {
        return this.f24850h;
    }

    public final b1 getFoldedSink$okio() {
        return this.f24848f;
    }

    @NotNull
    public final ReentrantLock getLock() {
        return this.f24849g;
    }

    public final long getMaxBufferSize$okio() {
        return this.f24843a;
    }

    public final boolean getSinkClosed$okio() {
        return this.f24846d;
    }

    public final boolean getSourceClosed$okio() {
        return this.f24847e;
    }

    public final void setCanceled$okio(boolean z10) {
        this.f24845c = z10;
    }

    public final void setFoldedSink$okio(b1 b1Var) {
        this.f24848f = b1Var;
    }

    public final void setSinkClosed$okio(boolean z10) {
        this.f24846d = z10;
    }

    public final void setSourceClosed$okio(boolean z10) {
        this.f24847e = z10;
    }

    @NotNull
    public final b1 sink() {
        return this.f24851i;
    }

    @NotNull
    public final Source source() {
        return this.f24852j;
    }
}
