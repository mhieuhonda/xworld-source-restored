package org.bouncycastle.pqc.crypto.lms;

/* JADX INFO: loaded from: classes7.dex */
public interface m {
    l generateLMSContext();

    byte[] generateSignature(l lVar);

    long getUsagesRemaining();
}
