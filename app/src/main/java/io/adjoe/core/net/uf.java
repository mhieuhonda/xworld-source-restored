package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: loaded from: classes6.dex */
public final class uf implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vf f26630a;

    public uf(vf vfVar) {
        this.f26630a = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        vf vfVar = this.f26630a;
        try {
            if (vfVar.f26654a.f26702u.getAndSet(true)) {
                ((JoeLogger) e7.f26033a.getValue()).warn("Task was already finished.").withTag(xf.f26733a).log();
                return;
            }
            kotlin.i iVar = e7.f26033a;
            JoeLogger.Log logDebug = ((JoeLogger) iVar.getValue()).debug("Wait time over");
            LogTag logTag = xf.f26733a;
            logDebug.withTag(logTag).log();
            wf wfVar = vfVar.f26654a;
            if (wfVar.f26695n == pf.CLICK && !wfVar.f26706y) {
                ((JoeLogger) iVar.getValue()).debug("Starting default Play Store link").withTag(logTag).log();
                vfVar.f26654a.b("timeout");
            }
            wf wfVar2 = vfVar.f26654a;
            if (wfVar2.f26706y) {
                str = wfVar2.f26690i;
            } else {
                str = "market://details?id=" + wfVar2.f26691j;
            }
            wfVar2.a(str, "timeout");
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Unexpected error"), new LogTag[]{xf.f26733a}, e10);
        }
    }
}
