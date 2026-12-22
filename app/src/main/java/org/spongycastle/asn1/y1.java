package org.spongycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class y1 extends InputStream {
    protected final InputStream _in;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36751a;

    public y1(InputStream inputStream, int i10) {
        this._in = inputStream;
        this.f36751a = i10;
    }

    public int d() {
        return this.f36751a;
    }

    public void setParentEofDetect(boolean z10) {
        InputStream inputStream = this._in;
        if (inputStream instanceof v1) {
            ((v1) inputStream).f(z10);
        }
    }
}
