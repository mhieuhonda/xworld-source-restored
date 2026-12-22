package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListenableFuture f10891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CancellableContinuation f10892b;

    public c(@NotNull ListenableFuture<Object> futureToObserve, @NotNull CancellableContinuation<Object> continuation) {
        Intrinsics.checkParameterIsNotNull(futureToObserve, "futureToObserve");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        this.f10891a = futureToObserve;
        this.f10892b = continuation;
    }

    @NotNull
    public final CancellableContinuation<Object> getContinuation() {
        return this.f10892b;
    }

    @NotNull
    public final ListenableFuture<Object> getFutureToObserve() {
        return this.f10891a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f10891a.isCancelled()) {
            CancellableContinuation.DefaultImpls.cancel$default(this.f10892b, null, 1, null);
            return;
        }
        try {
            CancellableContinuation cancellableContinuation = this.f10892b;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4919constructorimpl(AbstractResolvableFuture.getUninterruptibly(this.f10891a)));
        } catch (ExecutionException e10) {
            CancellableContinuation cancellableContinuation2 = this.f10892b;
            Throwable thA = ListenableFutureKt.a(e10);
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuation2.resumeWith(Result.m4919constructorimpl(l.createFailure(thA)));
        }
    }
}
