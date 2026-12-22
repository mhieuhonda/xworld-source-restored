package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface k0 extends f, r2 {
    /* synthetic */ y getLoadedObject() throws IOException;

    int getTagClass();

    int getTagNo();

    boolean hasContextTag();

    boolean hasContextTag(int i10);

    boolean hasTag(int i10, int i11);

    boolean hasTagClass(int i10);

    f parseBaseUniversal(boolean z10, int i10) throws IOException;

    f parseExplicitBaseObject() throws IOException;

    k0 parseExplicitBaseTagged() throws IOException;

    k0 parseImplicitBaseTagged(int i10, int i11) throws IOException;

    @Override // org.bouncycastle.asn1.f
    /* synthetic */ y toASN1Primitive();
}
