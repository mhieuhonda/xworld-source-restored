package io.reactivex.rxjava3.disposables;

import gk.d;
import io.reactivex.rxjava3.annotations.NonNull;

/* JADX INFO: loaded from: classes6.dex */
final class SubscriptionDisposable extends ReferenceDisposable<d> {
    private static final long serialVersionUID = -707001650852963139L;

    public SubscriptionDisposable(d dVar) {
        super(dVar);
    }

    @Override // io.reactivex.rxjava3.disposables.ReferenceDisposable
    public void onDisposed(@NonNull d dVar) {
        dVar.cancel();
    }
}
