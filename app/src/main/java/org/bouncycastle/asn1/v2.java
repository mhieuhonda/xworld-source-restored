package org.bouncycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class v2 extends InputStream {
    protected final InputStream _in;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35089a;

    public v2(InputStream inputStream, int i10) {
        this._in = inputStream;
        this.f35089a = i10;
    }

    public int d() {
        return this.f35089a;
    }

    public void setParentEofDetect(boolean z10) {
        InputStream inputStream = this._in;
        if (inputStream instanceof s2) {
            ((s2) inputStream).f(z10);
        }
    }
}
