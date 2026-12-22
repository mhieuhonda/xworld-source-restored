package io.adjoe.core.net;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes6.dex */
public final class vf extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wf f26654a;

    public vf(wf wfVar) {
        this.f26654a = wfVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        xf.f26734b.post(new uf(this));
    }
}
