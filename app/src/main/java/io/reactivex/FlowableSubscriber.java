package io.reactivex;

import gk.c;
import gk.d;
import io.reactivex.annotations.Beta;
import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes6.dex */
@Beta
public interface FlowableSubscriber<T> extends c {
    @Override // gk.c
    /* synthetic */ void onComplete();

    @Override // gk.c
    /* JADX INFO: renamed from: onError */
    /* synthetic */ void mo4856onError(Throwable th2);

    @Override // gk.c
    /* synthetic */ void onNext(Object obj);

    @Override // gk.c
    void onSubscribe(@NonNull d dVar);
}
