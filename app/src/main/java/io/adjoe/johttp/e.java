package io.adjoe.johttp;

import java.net.SocketTimeoutException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f27178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f27179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f27180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f27181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AtomicBoolean atomicBoolean, AtomicReference atomicReference, p pVar, CountDownLatch countDownLatch) {
        super(0);
        this.f27178a = atomicBoolean;
        this.f27179b = atomicReference;
        this.f27180c = pVar;
        this.f27181d = countDownLatch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (this.f27178a.compareAndSet(false, true)) {
            this.f27179b.set(new SocketTimeoutException("Async interceptor timed out after " + this.f27180c.f27213a.toMillis() + "ms"));
            this.f27181d.countDown();
        }
        return Unit.INSTANCE;
    }
}
