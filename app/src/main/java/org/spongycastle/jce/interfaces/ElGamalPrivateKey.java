package org.spongycastle.jce.interfaces;

import java.math.BigInteger;
import javax.crypto.interfaces.DHPrivateKey;
import rl.c;
import sl.h;

/* JADX INFO: loaded from: classes7.dex */
public interface ElGamalPrivateKey extends c, DHPrivateKey {
    @Override // rl.c
    /* synthetic */ h getParameters();

    BigInteger getX();
}
