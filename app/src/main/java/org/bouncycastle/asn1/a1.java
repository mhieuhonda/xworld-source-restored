package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class a1 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f34963a;

    public a1(f0 f0Var) {
        this.f34963a = f0Var;
    }

    public static z0 a(f0 f0Var) {
        return new z0(f0Var.j());
    }

    @Override // org.bouncycastle.asn1.c0, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return a(this.f34963a);
    }

    @Override // org.bouncycastle.asn1.c0
    public f readObject() throws IOException {
        return this.f34963a.readObject();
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
