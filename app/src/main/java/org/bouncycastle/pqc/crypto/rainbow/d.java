package org.bouncycastle.pqc.crypto.rainbow;

/* JADX INFO: loaded from: classes7.dex */
public class d extends eg.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f36021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36022c;

    public d(boolean z10, e eVar) {
        super(z10);
        this.f36021b = eVar;
        this.f36022c = eVar.d();
    }

    public int getDocLength() {
        return this.f36022c;
    }

    public e getParameters() {
        return this.f36021b;
    }
}
