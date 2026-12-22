package sm;

import io.reactivex.FlowableEmitter;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f implements org.web3j.protocol.core.filters.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowableEmitter f45690a;

    @Override // org.web3j.protocol.core.filters.b
    public final void onEvent(Object obj) {
        this.f45690a.onNext((String) obj);
    }
}
