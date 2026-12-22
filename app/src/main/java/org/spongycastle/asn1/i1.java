package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class i1 extends y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f36607e = new byte[0];

    public i1(boolean z10, int i10, f fVar) {
        super(z10, i10, fVar);
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        int iB;
        if (this.f36747b) {
            return a2.b(this.f36746a) + 1;
        }
        int iB2 = this.f36749d.toASN1Primitive().c().b();
        if (this.f36748c) {
            iB = a2.b(this.f36746a) + a2.a(iB2);
        } else {
            iB2--;
            iB = a2.b(this.f36746a);
        }
        return iB + iB2;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) throws IOException {
        if (this.f36747b) {
            qVar.e(160, this.f36746a, f36607e);
            return;
        }
        r rVarC = this.f36749d.toASN1Primitive().c();
        if (!this.f36748c) {
            qVar.i(rVarC.isConstructed() ? 160 : 128, this.f36746a);
            qVar.g(rVarC);
        } else {
            qVar.i(160, this.f36746a);
            qVar.h(rVarC.b());
            qVar.writeObject(rVarC);
        }
    }

    @Override // org.spongycastle.asn1.r
    public boolean isConstructed() {
        if (this.f36747b || this.f36748c) {
            return true;
        }
        return this.f36749d.toASN1Primitive().c().isConstructed();
    }

    public i1(int i10, f fVar) {
        super(true, i10, fVar);
    }
}
