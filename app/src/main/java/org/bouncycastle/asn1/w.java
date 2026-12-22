package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface w extends f, r2 {
    /* synthetic */ y getLoadedObject() throws IOException;

    InputStream getOctetStream();

    @Override // org.bouncycastle.asn1.f
    /* synthetic */ y toASN1Primitive();
}
