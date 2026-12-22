package io.adjoe.core.net;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes6.dex */
public final class of extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wf f26393a;

    public of(wf wfVar) {
        super(wfVar, null);
        this.f26393a = wfVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        of ofVar = (of) obj;
        if (ofVar == null) {
            return -1;
        }
        wf wfVar = this.f26393a;
        wf wfVar2 = ofVar.f26393a;
        wfVar.getClass();
        if (wfVar2 == null) {
            return -1;
        }
        if (wfVar2.f26695n.f26472b > wfVar.f26695n.f26472b) {
            return 1;
        }
        return Long.valueOf(wfVar.f26687f).compareTo(Long.valueOf(wfVar2.f26687f));
    }

    @Override // java.util.concurrent.FutureTask
    public final String toString() {
        return "FutureLoaderTask{loaderTask=" + this.f26393a + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
