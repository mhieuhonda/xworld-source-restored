package org.spongycastle.jce.interfaces;

import java.math.BigInteger;
import java.security.PublicKey;
import rl.d;
import rl.e;

/* JADX INFO: loaded from: classes7.dex */
public interface GOST3410PublicKey extends d, PublicKey {
    @Override // rl.d
    /* synthetic */ e getParameters();

    BigInteger getY();
}
