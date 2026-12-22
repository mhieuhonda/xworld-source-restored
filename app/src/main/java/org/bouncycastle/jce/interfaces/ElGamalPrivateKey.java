package org.bouncycastle.jce.interfaces;

import ch.c;
import dh.h;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPrivateKey;

/* JADX INFO: loaded from: classes7.dex */
public interface ElGamalPrivateKey extends c, DHPrivateKey {
    @Override // ch.c
    /* synthetic */ h getParameters();

    BigInteger getX();
}
