package io.reactivex.internal.operators.maybe;

import gk.b;
import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes6.dex */
public enum MaybeToPublisher implements Function<MaybeSource<Object>, b> {
    INSTANCE;

    public static <T> Function<MaybeSource<T>, b> instance() {
        return INSTANCE;
    }

    @Override // io.reactivex.functions.Function
    public b apply(MaybeSource<Object> maybeSource) throws Exception {
        return new MaybeToFlowable(maybeSource);
    }
}
