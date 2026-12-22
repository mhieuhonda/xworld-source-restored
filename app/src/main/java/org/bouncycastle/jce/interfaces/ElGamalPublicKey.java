package org.bouncycastle.jce.interfaces;

import ch.c;
import dh.h;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;

/* JADX INFO: loaded from: classes7.dex */
public interface ElGamalPublicKey extends c, DHPublicKey {
    @Override // ch.c
    /* synthetic */ h getParameters();

    BigInteger getY();
}
