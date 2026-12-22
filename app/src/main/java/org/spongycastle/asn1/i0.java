package org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class i0 extends u {
    public i0() {
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        Enumeration objects = getObjects();
        int iB = 0;
        while (objects.hasMoreElements()) {
            iB += ((f) objects.nextElement()).toASN1Primitive().b();
        }
        return iB + 4;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) throws IOException {
        qVar.write(49);
        qVar.write(128);
        Enumeration objects = getObjects();
        while (objects.hasMoreElements()) {
            qVar.writeObject((f) objects.nextElement());
        }
        qVar.write(0);
        qVar.write(0);
    }

    public i0(f fVar) {
        super(fVar);
    }

    public i0(g gVar) {
        super(gVar, false);
    }

    public i0(f[] fVarArr) {
        super(fVarArr, false);
    }
}
