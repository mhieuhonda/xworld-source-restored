package com.tapjoy.internal;

import com.tapjoy.internal.s4;

/* JADX INFO: loaded from: classes6.dex */
public class r4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s4.a f23145a;

    public r4(s4.a aVar) {
        this.f23145a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s4.this.f23169a.completeConnectCall();
    }
}
