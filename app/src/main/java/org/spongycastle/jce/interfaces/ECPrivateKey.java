package org.spongycastle.jce.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;
import rl.a;
import sl.d;

/* JADX INFO: loaded from: classes7.dex */
public interface ECPrivateKey extends a, PrivateKey {
    BigInteger getD();

    @Override // rl.a
    /* synthetic */ d getParameters();
}
