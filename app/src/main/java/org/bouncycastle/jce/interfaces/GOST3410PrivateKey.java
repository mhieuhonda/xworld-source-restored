package org.bouncycastle.jce.interfaces;

import ch.d;
import ch.e;
import java.math.BigInteger;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes7.dex */
public interface GOST3410PrivateKey extends d, PrivateKey {
    @Override // ch.d
    /* synthetic */ e getParameters();

    BigInteger getX();
}
