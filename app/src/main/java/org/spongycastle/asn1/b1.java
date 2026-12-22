package org.spongycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class b1 extends q {
    public b1(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.spongycastle.asn1.q
    public q a() {
        return this;
    }

    @Override // org.spongycastle.asn1.q
    public q b() {
        return this;
    }

    @Override // org.spongycastle.asn1.q
    public void writeObject(f fVar) throws IOException {
        if (fVar == null) {
            throw new IOException("null object detected");
        }
        fVar.toASN1Primitive().c().encode(this);
    }
}
