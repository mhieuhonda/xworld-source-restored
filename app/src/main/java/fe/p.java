package fe;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class p extends d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d1 f24811a;

    public p(@NotNull d1 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f24811a = delegate;
    }

    @Override // fe.d1
    public void awaitSignal(@NotNull Condition condition) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.f24811a.awaitSignal(condition);
    }

    @Override // fe.d1
    public void cancel() {
        this.f24811a.cancel();
    }

    @Override // fe.d1
    @NotNull
    public d1 clearDeadline() {
        return this.f24811a.clearDeadline();
    }

    @Override // fe.d1
    @NotNull
    public d1 clearTimeout() {
        return this.f24811a.clearTimeout();
    }

    @Override // fe.d1
    public long deadlineNanoTime() {
        return this.f24811a.deadlineNanoTime();
    }

    @NotNull
    public final d1 delegate() {
        return this.f24811a;
    }

    @Override // fe.d1
    public boolean hasDeadline() {
        return this.f24811a.hasDeadline();
    }

    /* JADX INFO: renamed from: setDelegate, reason: collision with other method in class */
    public final /* synthetic */ void m4846setDelegate(d1 d1Var) {
        Intrinsics.checkNotNullParameter(d1Var, "<set-?>");
        this.f24811a = d1Var;
    }

    @Override // fe.d1
    public void throwIfReached() throws IOException {
        this.f24811a.throwIfReached();
    }

    @Override // fe.d1
    @NotNull
    public d1 timeout(long j10, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return this.f24811a.timeout(j10, unit);
    }

    @Override // fe.d1
    public long timeoutNanos() {
        return this.f24811a.timeoutNanos();
    }

    @Override // fe.d1
    public void waitUntilNotified(@NotNull Object monitor) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.f24811a.waitUntilNotified(monitor);
    }

    @Override // fe.d1
    @NotNull
    public d1 deadlineNanoTime(long j10) {
        return this.f24811a.deadlineNanoTime(j10);
    }

    @NotNull
    public final p setDelegate(@NotNull d1 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f24811a = delegate;
        return this;
    }
}
