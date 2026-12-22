package org.bouncycastle.pqc.jcajce.interfaces;

import java.security.PrivateKey;
import uh.c;

/* JADX INFO: loaded from: classes7.dex */
public interface XMSSPrivateKey extends c, PrivateKey {
    XMSSPrivateKey extractKeyShard(int i10);

    @Override // uh.c
    /* synthetic */ int getHeight();

    long getIndex();

    @Override // uh.c
    /* synthetic */ String getTreeDigest();

    long getUsagesRemaining();
}
