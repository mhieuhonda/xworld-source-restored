package com.tapjoy.internal;

import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes6.dex */
public class i9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22802b;

    public void a() throws InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.f22801a && this.f22802b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
