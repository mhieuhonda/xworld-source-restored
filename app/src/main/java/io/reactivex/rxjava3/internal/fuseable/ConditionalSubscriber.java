package io.reactivex.rxjava3.internal.fuseable;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.FlowableSubscriber;

/* JADX INFO: loaded from: classes6.dex */
public interface ConditionalSubscriber<T> extends FlowableSubscriber<T> {
    @Override // io.reactivex.rxjava3.core.FlowableSubscriber, gk.c
    /* synthetic */ void onComplete();

    @Override // io.reactivex.rxjava3.core.FlowableSubscriber, gk.c
    /* JADX INFO: renamed from: onError */
    /* synthetic */ void mo4856onError(Throwable th2);

    @Override // io.reactivex.rxjava3.core.FlowableSubscriber, gk.c
    /* synthetic */ void onNext(Object obj);

    boolean tryOnNext(@NonNull T t10);
}
