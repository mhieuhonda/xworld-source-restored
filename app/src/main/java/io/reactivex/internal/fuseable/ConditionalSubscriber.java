package io.reactivex.internal.fuseable;

import io.reactivex.FlowableSubscriber;

/* JADX INFO: loaded from: classes6.dex */
public interface ConditionalSubscriber<T> extends FlowableSubscriber<T> {
    @Override // io.reactivex.FlowableSubscriber, gk.c
    /* synthetic */ void onComplete();

    @Override // io.reactivex.FlowableSubscriber, gk.c
    /* JADX INFO: renamed from: onError */
    /* synthetic */ void mo4856onError(Throwable th2);

    @Override // io.reactivex.FlowableSubscriber, gk.c
    /* synthetic */ void onNext(Object obj);

    boolean tryOnNext(T t10);
}
