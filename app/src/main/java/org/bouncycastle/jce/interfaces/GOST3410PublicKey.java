package org.bouncycastle.jce.interfaces;

import ch.d;
import ch.e;
import java.math.BigInteger;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes7.dex */
public interface GOST3410PublicKey extends d, PublicKey {
    @Override // ch.d
    /* synthetic */ e getParameters();

    BigInteger getY();
}
