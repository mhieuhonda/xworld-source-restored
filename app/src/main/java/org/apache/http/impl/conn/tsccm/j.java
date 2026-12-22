package org.apache.http.impl.conn.tsccm;

/* JADX INFO: loaded from: classes7.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f34753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34754b;

    public void abort() {
        this.f34754b = true;
        i iVar = this.f34753a;
        if (iVar != null) {
            iVar.interrupt();
        }
    }

    public void setWaitingThread(i iVar) {
        this.f34753a = iVar;
        if (this.f34754b) {
            iVar.interrupt();
        }
    }
}
