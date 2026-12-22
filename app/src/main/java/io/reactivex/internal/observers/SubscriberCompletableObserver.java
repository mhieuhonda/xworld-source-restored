package io.reactivex.internal.observers;

import gk.c;
import gk.d;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes6.dex */
public final class SubscriberCompletableObserver<T> implements CompletableObserver, d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Disposable f28203d;
    final c subscriber;

    public SubscriberCompletableObserver(c cVar) {
        this.subscriber = cVar;
    }

    @Override // gk.d
    public void cancel() {
        this.f28203d.dispose();
    }

    @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
    public void onComplete() {
        this.subscriber.onComplete();
    }

    @Override // io.reactivex.CompletableObserver
    public void onError(Throwable th2) {
        this.subscriber.mo4856onError(th2);
    }

    @Override // io.reactivex.CompletableObserver
    public void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.f28203d, disposable)) {
            this.f28203d = disposable;
            this.subscriber.onSubscribe(this);
        }
    }

    @Override // gk.d
    public void request(long j10) {
    }
}
