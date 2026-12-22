package org.spongycastle.jce.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;
import rl.d;
import rl.e;

/* JADX INFO: loaded from: classes7.dex */
public interface GOST3410PrivateKey extends d, PrivateKey {
    @Override // rl.d
    /* synthetic */ e getParameters();

    BigInteger getX();
}
