package io.adjoe.core.net;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes6.dex */
public final class tf extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wf f26592a;

    public tf(wf wfVar) {
        this.f26592a = wfVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            mf mfVar = xf.f26735c;
            if (mfVar.getQueue().isEmpty() && mfVar.getActiveCount() <= 0) {
                this.f26592a.b();
                this.f26592a.f26697p.set(null);
                synchronized (this.f26592a.f26689h) {
                    this.f26592a.f26689h.notifyAll();
                }
                return;
            }
            this.f26592a.f26698q.set(null);
            this.f26592a.f26697p.set(null);
            synchronized (this.f26592a.f26689h) {
                this.f26592a.f26689h.notifyAll();
            }
        } catch (Throwable th2) {
            synchronized (this.f26592a.f26689h) {
                this.f26592a.f26689h.notifyAll();
                throw th2;
            }
        }
    }
}
