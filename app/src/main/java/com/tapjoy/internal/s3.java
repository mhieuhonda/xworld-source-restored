package com.tapjoy.internal;

import com.tapjoy.internal.r3;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class s3 implements r3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlockingQueue<Runnable> f23165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f23166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque<r3> f23167c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r3 f23168d = null;

    public s3() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f23165a = linkedBlockingQueue;
        this.f23166b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    public final void a() {
        r3 r3VarPoll = this.f23167c.poll();
        this.f23168d = r3VarPoll;
        if (r3VarPoll != null) {
            r3VarPoll.executeOnExecutor(this.f23166b, new Object[0]);
        }
    }

    public void a(r3 r3Var) {
        r3Var.f23143a = this;
        this.f23167c.add(r3Var);
        if (this.f23168d == null) {
            a();
        }
    }
}
