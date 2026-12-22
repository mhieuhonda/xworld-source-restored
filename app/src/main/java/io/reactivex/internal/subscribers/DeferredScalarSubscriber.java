package io.reactivex.internal.subscribers;

import gk.c;
import gk.d;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DeferredScalarSubscriber<T, R> extends DeferredScalarSubscription<R> implements FlowableSubscriber<T> {
    private static final long serialVersionUID = 2984505488220891551L;
    protected boolean hasValue;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected d f28525s;

    public DeferredScalarSubscriber(c cVar) {
        super(cVar);
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.internal.fuseable.QueueSubscription, gk.d
    public void cancel() {
        super.cancel();
        this.f28525s.cancel();
    }

    public void onComplete() {
        if (this.hasValue) {
            complete(this.value);
        } else {
            this.actual.onComplete();
        }
    }

    /* JADX INFO: renamed from: onError */
    public void mo4856onError(Throwable th2) {
        this.value = null;
        this.actual.mo4856onError(th2);
    }

    public abstract /* synthetic */ void onNext(Object obj);

    public void onSubscribe(d dVar) {
        if (SubscriptionHelper.validate(this.f28525s, dVar)) {
            this.f28525s = dVar;
            this.actual.onSubscribe(this);
            dVar.request(LongCompanionObject.MAX_VALUE);
        }
    }
}
