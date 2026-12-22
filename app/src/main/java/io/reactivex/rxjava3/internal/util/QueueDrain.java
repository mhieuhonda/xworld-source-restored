package io.reactivex.rxjava3.internal.util;

import gk.c;

/* JADX INFO: loaded from: classes6.dex */
public interface QueueDrain<T, U> {
    boolean accept(c cVar, T t10);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int i10);

    long produced(long j10);

    long requested();
}
