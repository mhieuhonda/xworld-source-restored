package org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface z extends f, u1 {
    /* synthetic */ r getLoadedObject() throws IOException;

    f getObjectParser(int i10, boolean z10) throws IOException;

    int getTagNo();

    @Override // org.spongycastle.asn1.f
    /* synthetic */ r toASN1Primitive();
}
