package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.annotations.NonNull;

/* JADX INFO: loaded from: classes6.dex */
@FunctionalInterface
public interface CompletableSource {
    void subscribe(@NonNull CompletableObserver completableObserver);
}
