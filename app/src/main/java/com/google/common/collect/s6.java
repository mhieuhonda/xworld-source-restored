package com.google.common.collect;

import j$.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Stream f18929a;

    public /* synthetic */ s6(Stream stream) {
        this.f18929a = stream;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18929a.close();
    }
}
