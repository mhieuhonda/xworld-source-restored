package io.reactivex.internal.subscribers;

import g3.w;
import gk.d;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
public final class FutureSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T>, Future<T>, d {
    Throwable error;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final AtomicReference<d> f28526s;
    T value;

    public FutureSubscriber() {
        super(1);
        this.f28526s = new AtomicReference<>();
    }

    @Override // gk.d
    public void cancel() {
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th2 = this.error;
        if (th2 == null) {
            return this.value;
        }
        throw new ExecutionException(th2);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return SubscriptionHelper.isCancelled(this.f28526s.get());
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // io.reactivex.FlowableSubscriber, gk.c
    public void onComplete() {
        d dVar;
        if (this.value == null) {
            mo4856onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            dVar = this.f28526s.get();
            if (dVar == this || dVar == SubscriptionHelper.CANCELLED) {
                return;
            }
        } while (!w.a(this.f28526s, dVar, this));
        countDown();
    }

    @Override // io.reactivex.FlowableSubscriber, gk.c
    /* JADX INFO: renamed from: onError */
    public void mo4856onError(Throwable th2) {
        d dVar;
        do {
            dVar = this.f28526s.get();
            if (dVar == this || dVar == SubscriptionHelper.CANCELLED) {
                RxJavaPlugins.onError(th2);
                return;
            }
            this.error = th2;
        } while (!w.a(this.f28526s, dVar, this));
        countDown();
    }

    @Override // io.reactivex.FlowableSubscriber, gk.c
    public void onNext(T t10) {
        if (this.value == null) {
            this.value = t10;
        } else {
            this.f28526s.get().cancel();
            mo4856onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // io.reactivex.FlowableSubscriber, gk.c
    public void onSubscribe(d dVar) {
        SubscriptionHelper.setOnce(this.f28526s, dVar, LongCompanionObject.MAX_VALUE);
    }

    @Override // gk.d
    public void request(long j10) {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        d dVar;
        SubscriptionHelper subscriptionHelper;
        do {
            dVar = this.f28526s.get();
            if (dVar == this || dVar == (subscriptionHelper = SubscriptionHelper.CANCELLED)) {
                return false;
            }
        } while (!w.a(this.f28526s, dVar, subscriptionHelper));
        if (dVar != null) {
            dVar.cancel();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            if (!await(j10, timeUnit)) {
                throw new TimeoutException();
            }
        }
        if (!isCancelled()) {
            Throwable th2 = this.error;
            if (th2 == null) {
                return this.value;
            }
            throw new ExecutionException(th2);
        }
        throw new CancellationException();
    }
}
