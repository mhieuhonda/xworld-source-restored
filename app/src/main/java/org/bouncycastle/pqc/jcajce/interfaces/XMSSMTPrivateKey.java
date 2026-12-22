package org.bouncycastle.pqc.jcajce.interfaces;

import java.security.PrivateKey;
import uh.d;

/* JADX INFO: loaded from: classes7.dex */
public interface XMSSMTPrivateKey extends d, PrivateKey {
    XMSSMTPrivateKey extractKeyShard(int i10);

    @Override // uh.d
    /* synthetic */ int getHeight();

    long getIndex();

    @Override // uh.d
    /* synthetic */ int getLayers();

    @Override // uh.d
    /* synthetic */ String getTreeDigest();

    long getUsagesRemaining();
}
