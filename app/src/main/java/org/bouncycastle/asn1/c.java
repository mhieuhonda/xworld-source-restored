package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends f, r2 {
    InputStream getBitStream() throws IOException;

    @Override // org.bouncycastle.asn1.r2
    /* synthetic */ y getLoadedObject() throws IOException;

    InputStream getOctetStream() throws IOException;

    int getPadBits();

    @Override // org.bouncycastle.asn1.f
    /* synthetic */ y toASN1Primitive();
}
