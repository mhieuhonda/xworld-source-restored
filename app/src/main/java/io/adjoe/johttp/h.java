package io.adjoe.johttp;

import java.net.SocketTimeoutException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f27193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f27194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f27195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f27196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AtomicBoolean atomicBoolean, AtomicReference atomicReference, s sVar, CountDownLatch countDownLatch) {
        super(0);
        this.f27193a = atomicBoolean;
        this.f27194b = atomicReference;
        this.f27195c = sVar;
        this.f27196d = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (this.f27193a.compareAndSet(false, true)) {
            this.f27194b.set(new SocketTimeoutException("Async response interceptor timed out after " + this.f27195c.f27215a.toMillis() + "ms"));
            this.f27196d.countDown();
        }
        return Unit.INSTANCE;
    }
}
