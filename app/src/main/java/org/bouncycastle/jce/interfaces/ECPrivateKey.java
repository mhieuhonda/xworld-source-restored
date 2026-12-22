package org.bouncycastle.jce.interfaces;

import ch.a;
import dh.d;
import java.math.BigInteger;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes7.dex */
public interface ECPrivateKey extends a, PrivateKey {
    BigInteger getD();

    @Override // ch.a
    /* synthetic */ d getParameters();
}
