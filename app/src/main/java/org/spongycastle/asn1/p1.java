package org.spongycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class p1 extends q {
    public p1(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.spongycastle.asn1.q
    public void writeObject(f fVar) throws IOException {
        if (fVar == null) {
            throw new IOException("null object detected");
        }
        fVar.toASN1Primitive().d().encode(this);
    }
}
