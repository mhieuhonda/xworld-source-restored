package org.spongycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface p extends f, u1 {
    /* synthetic */ r getLoadedObject() throws IOException;

    InputStream getOctetStream();

    @Override // org.spongycastle.asn1.f
    /* synthetic */ r toASN1Primitive();
}
