package org.spongycastle.jce.interfaces;

import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import rl.c;
import sl.h;

/* JADX INFO: loaded from: classes7.dex */
public interface ElGamalPublicKey extends c, DHPublicKey {
    @Override // rl.c
    /* synthetic */ h getParameters();

    BigInteger getY();
}
