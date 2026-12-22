package org.spongycastle.asn1.x9;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f36738a;

    public abstract i createParameters();

    public synchronized i getParameters() {
        try {
            if (this.f36738a == null) {
                this.f36738a = createParameters();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f36738a;
    }
}
