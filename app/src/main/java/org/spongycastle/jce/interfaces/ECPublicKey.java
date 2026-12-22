package org.spongycastle.jce.interfaces;

import java.security.PublicKey;
import org.spongycastle.math.ec.g;
import rl.a;
import sl.d;

/* JADX INFO: loaded from: classes7.dex */
public interface ECPublicKey extends a, PublicKey {
    @Override // rl.a
    /* synthetic */ d getParameters();

    g getQ();
}
