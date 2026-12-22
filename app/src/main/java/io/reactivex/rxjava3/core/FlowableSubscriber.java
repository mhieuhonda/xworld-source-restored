package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.annotations.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public interface FlowableSubscriber<T> extends gk.c {
    @Override // gk.c
    /* synthetic */ void onComplete();

    @Override // gk.c
    /* JADX INFO: renamed from: onError */
    /* synthetic */ void mo4856onError(Throwable th2);

    @Override // gk.c
    /* synthetic */ void onNext(Object obj);

    @Override // gk.c
    void onSubscribe(@NonNull gk.d dVar);
}
