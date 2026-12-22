package io.reactivex.internal.subscribers;

/* JADX INFO: loaded from: classes6.dex */
public final class BlockingLastSubscriber<T> extends BlockingBaseSubscriber<T> {
    @Override // io.reactivex.internal.subscribers.BlockingBaseSubscriber, io.reactivex.FlowableSubscriber, gk.c
    /* JADX INFO: renamed from: onError */
    public void mo4856onError(Throwable th2) {
        this.value = null;
        this.error = th2;
        countDown();
    }

    @Override // io.reactivex.internal.subscribers.BlockingBaseSubscriber, io.reactivex.FlowableSubscriber, gk.c
    public void onNext(T t10) {
        this.value = t10;
    }
}
