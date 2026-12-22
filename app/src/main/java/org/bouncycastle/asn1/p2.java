package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class p2 extends e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35054d;

    public p2(int i10, int i11, boolean z10, f0 f0Var) {
        super(i10, i11, f0Var);
        this.f35054d = z10;
    }

    public final f0 a() throws IOException {
        if (this.f35054d) {
            return this.f34985c;
        }
        throw new IOException("Explicit tags must be constructed (see X.690 8.14.2)");
    }

    @Override // org.bouncycastle.asn1.e1, org.bouncycastle.asn1.k0, org.bouncycastle.asn1.r2
    public y getLoadedObject() throws IOException {
        return this.f34985c.b(this.f34983a, this.f34984b, this.f35054d);
    }

    @Override // org.bouncycastle.asn1.e1, org.bouncycastle.asn1.k0
    public f parseBaseUniversal(boolean z10, int i10) throws IOException {
        return z10 ? a().h(i10) : this.f35054d ? this.f34985c.d(i10) : this.f34985c.f(i10);
    }

    @Override // org.bouncycastle.asn1.e1, org.bouncycastle.asn1.k0
    public f parseExplicitBaseObject() throws IOException {
        return a().readObject();
    }

    @Override // org.bouncycastle.asn1.e1, org.bouncycastle.asn1.k0
    public k0 parseExplicitBaseTagged() throws IOException {
        return a().i();
    }

    @Override // org.bouncycastle.asn1.e1, org.bouncycastle.asn1.k0
    public k0 parseImplicitBaseTagged(int i10, int i11) throws IOException {
        return new p2(i10, i11, this.f35054d, this.f34985c);
    }
}
