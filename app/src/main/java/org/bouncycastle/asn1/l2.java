package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class l2 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f35033a;

    public l2(f0 f0Var) {
        this.f35033a = f0Var;
    }

    @Override // org.bouncycastle.asn1.c0, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return i2.a(this.f35033a.j());
    }

    @Override // org.bouncycastle.asn1.c0
    public f readObject() throws IOException {
        return this.f35033a.readObject();
    }

    @Override // org.bouncycastle.asn1.c0, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
