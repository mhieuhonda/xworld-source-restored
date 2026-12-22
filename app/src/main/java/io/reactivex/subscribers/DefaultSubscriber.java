package io.reactivex.subscribers;

import gk.d;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DefaultSubscriber<T> implements FlowableSubscriber<T> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f28650s;

    public final void cancel() {
        d dVar = this.f28650s;
        this.f28650s = SubscriptionHelper.CANCELLED;
        dVar.cancel();
    }

    @Override // io.reactivex.FlowableSubscriber, gk.c
    public abstract /* synthetic */ void onComplete();

    @Override // io.reactivex.FlowableSubscriber, gk.c
    /* JADX INFO: renamed from: onError */
    public abstract /* synthetic */ void mo4856onError(Throwable th2);

    @Override // io.reactivex.FlowableSubscriber, gk.c
    public abstract /* synthetic */ void onNext(Object obj);

    public void onStart() {
        request(LongCompanionObject.MAX_VALUE);
    }

    @Override // io.reactivex.FlowableSubscriber, gk.c
    public final void onSubscribe(d dVar) {
        if (EndConsumerHelper.validate(this.f28650s, dVar, getClass())) {
            this.f28650s = dVar;
            onStart();
        }
    }

    public final void request(long j10) {
        d dVar = this.f28650s;
        if (dVar != null) {
            dVar.request(j10);
        }
    }
}
