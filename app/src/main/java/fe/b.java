package fe;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class b extends d1 {

    @NotNull
    private static final a Companion = new a(null);
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int STATE_CANCELED = 3;
    private static final int STATE_IDLE = 0;
    private static final int STATE_IN_QUEUE = 1;
    private static final int STATE_TIMED_OUT = 2;
    private static final int TIMEOUT_WRITE_SIZE = 65536;

    @NotNull
    private static final Condition condition;
    private static b head;

    @NotNull
    private static final ReentrantLock lock;
    private b next;
    private int state;
    private long timeoutAt;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(b bVar, long j10, boolean z10) {
            if (b.head == null) {
                b.head = new b();
                new C0373b().start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                bVar.timeoutAt = Math.min(j10, bVar.deadlineNanoTime() - jNanoTime) + jNanoTime;
            } else if (j10 != 0) {
                bVar.timeoutAt = j10 + jNanoTime;
            } else {
                if (!z10) {
                    throw new AssertionError();
                }
                bVar.timeoutAt = bVar.deadlineNanoTime();
            }
            long jA = bVar.a(jNanoTime);
            b bVar2 = b.head;
            Intrinsics.checkNotNull(bVar2);
            while (bVar2.next != null) {
                b bVar3 = bVar2.next;
                Intrinsics.checkNotNull(bVar3);
                if (jA < bVar3.a(jNanoTime)) {
                    break;
                }
                bVar2 = bVar2.next;
                Intrinsics.checkNotNull(bVar2);
            }
            bVar.next = bVar2.next;
            bVar2.next = bVar;
            if (bVar2 == b.head) {
                getCondition().signal();
            }
        }

        public final b awaitTimeout() throws InterruptedException {
            b bVar = b.head;
            Intrinsics.checkNotNull(bVar);
            b bVar2 = bVar.next;
            if (bVar2 == null) {
                long jNanoTime = System.nanoTime();
                getCondition().await(b.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
                b bVar3 = b.head;
                Intrinsics.checkNotNull(bVar3);
                if (bVar3.next != null || System.nanoTime() - jNanoTime < b.IDLE_TIMEOUT_NANOS) {
                    return null;
                }
                return b.head;
            }
            long jA = bVar2.a(System.nanoTime());
            if (jA > 0) {
                getCondition().await(jA, TimeUnit.NANOSECONDS);
                return null;
            }
            b bVar4 = b.head;
            Intrinsics.checkNotNull(bVar4);
            bVar4.next = bVar2.next;
            bVar2.next = null;
            bVar2.state = 2;
            return bVar2;
        }

        public final void b(b bVar) {
            for (b bVar2 = b.head; bVar2 != null; bVar2 = bVar2.next) {
                if (bVar2.next == bVar) {
                    bVar2.next = bVar.next;
                    bVar.next = null;
                    return;
                }
            }
            throw new IllegalStateException("node was not found in the queue");
        }

        @NotNull
        public final Condition getCondition() {
            return b.condition;
        }

        @NotNull
        public final ReentrantLock getLock() {
            return b.lock;
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: fe.b$b, reason: collision with other inner class name */
    public static final class C0373b extends Thread {
        public C0373b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock lock;
            b bVarAwaitTimeout;
            while (true) {
                try {
                    lock = b.Companion.getLock();
                    lock.lock();
                    try {
                        bVarAwaitTimeout = b.Companion.awaitTimeout();
                    } finally {
                        lock.unlock();
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
                if (bVarAwaitTimeout == b.head) {
                    a unused2 = b.Companion;
                    b.head = null;
                    return;
                } else {
                    Unit unit = Unit.INSTANCE;
                    lock.unlock();
                    if (bVarAwaitTimeout != null) {
                        bVarAwaitTimeout.timedOut();
                    }
                }
            }
        }
    }

    public static final class c implements b1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b1 f24770b;

        public c(b1 b1Var) {
            this.f24770b = b1Var;
        }

        @Override // fe.b1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            b bVar = b.this;
            b1 b1Var = this.f24770b;
            bVar.enter();
            try {
                b1Var.close();
                Unit unit = Unit.INSTANCE;
                if (bVar.exit()) {
                    throw bVar.access$newTimeoutException(null);
                }
            } catch (IOException e10) {
                if (!bVar.exit()) {
                    throw e10;
                }
                throw bVar.access$newTimeoutException(e10);
            } finally {
                bVar.exit();
            }
        }

        @Override // fe.b1, java.io.Flushable
        public void flush() throws IOException {
            b bVar = b.this;
            b1 b1Var = this.f24770b;
            bVar.enter();
            try {
                b1Var.flush();
                Unit unit = Unit.INSTANCE;
                if (bVar.exit()) {
                    throw bVar.access$newTimeoutException(null);
                }
            } catch (IOException e10) {
                if (!bVar.exit()) {
                    throw e10;
                }
                throw bVar.access$newTimeoutException(e10);
            } finally {
                bVar.exit();
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f24770b + ')';
        }

        @Override // fe.b1
        public void write(fe.d source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            fe.a.checkOffsetAndCount(source.size(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                z0 z0Var = source.head;
                Intrinsics.checkNotNull(z0Var);
                while (true) {
                    if (j11 >= 65536) {
                        break;
                    }
                    j11 += (long) (z0Var.limit - z0Var.pos);
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        z0Var = z0Var.next;
                        Intrinsics.checkNotNull(z0Var);
                    }
                }
                b bVar = b.this;
                b1 b1Var = this.f24770b;
                bVar.enter();
                try {
                    try {
                        b1Var.write(source, j11);
                        Unit unit = Unit.INSTANCE;
                        if (bVar.exit()) {
                            throw bVar.access$newTimeoutException(null);
                        }
                        j10 -= j11;
                    } catch (IOException e10) {
                        if (!bVar.exit()) {
                            throw e10;
                        }
                        throw bVar.access$newTimeoutException(e10);
                    }
                } catch (Throwable th2) {
                    bVar.exit();
                    throw th2;
                }
            }
        }

        @Override // fe.b1
        public b timeout() {
            return b.this;
        }
    }

    public static final class d implements Source {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Source f24772b;

        public d(Source source) {
            this.f24772b = source;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            b bVar = b.this;
            Source source = this.f24772b;
            bVar.enter();
            try {
                source.close();
                Unit unit = Unit.INSTANCE;
                if (bVar.exit()) {
                    throw bVar.access$newTimeoutException(null);
                }
            } catch (IOException e10) {
                if (!bVar.exit()) {
                    throw e10;
                }
                throw bVar.access$newTimeoutException(e10);
            } finally {
                bVar.exit();
            }
        }

        @Override // okio.Source
        public long read(fe.d sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            b bVar = b.this;
            Source source = this.f24772b;
            bVar.enter();
            try {
                long j11 = source.read(sink, j10);
                if (bVar.exit()) {
                    throw bVar.access$newTimeoutException(null);
                }
                return j11;
            } catch (IOException e10) {
                if (bVar.exit()) {
                    throw bVar.access$newTimeoutException(e10);
                }
                throw e10;
            } finally {
                bVar.exit();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f24772b + ')';
        }

        @Override // okio.Source
        public b timeout() {
            return b.this;
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        condition = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final long a(long j10) {
        return this.timeoutAt - j10;
    }

    @NotNull
    public final IOException access$newTimeoutException(IOException iOException) {
        return newTimeoutException(iOException);
    }

    @Override // fe.d1
    public void cancel() {
        super.cancel();
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            if (this.state == 1) {
                Companion.b(this);
                this.state = 3;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void enter() {
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            ReentrantLock reentrantLock = lock;
            reentrantLock.lock();
            try {
                if (this.state != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.state = 1;
                Companion.a(this, jTimeoutNanos, zHasDeadline);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final boolean exit() {
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            int i10 = this.state;
            this.state = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            Companion.b(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public IOException newTimeoutException(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @NotNull
    public final b1 sink(@NotNull b1 sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new c(sink);
    }

    @NotNull
    public final Source source(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new d(source);
    }

    public final <T> T withTimeout(@NotNull Function0<? extends T> block) throws IOException {
        Intrinsics.checkNotNullParameter(block, "block");
        enter();
        try {
            try {
                T tInvoke = block.invoke();
                InlineMarker.finallyStart(1);
                if (exit()) {
                    throw access$newTimeoutException(null);
                }
                InlineMarker.finallyEnd(1);
                return tInvoke;
            } catch (IOException e10) {
                if (exit()) {
                    throw access$newTimeoutException(e10);
                }
                throw e10;
            }
        } catch (Throwable th2) {
            InlineMarker.finallyStart(1);
            exit();
            InlineMarker.finallyEnd(1);
            throw th2;
        }
    }

    public void timedOut() {
    }
}
