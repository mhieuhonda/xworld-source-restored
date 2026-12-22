package org.bouncycastle.jcajce.provider.drbg;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends fg.c {
    @Override // fg.c
    /* synthetic */ int entropySize();

    @Override // fg.c
    /* synthetic */ byte[] getEntropy();

    byte[] getEntropy(long j10) throws InterruptedException;

    @Override // fg.c
    /* synthetic */ boolean isPredictionResistant();
}
