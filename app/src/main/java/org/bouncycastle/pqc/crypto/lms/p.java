package org.bouncycastle.pqc.crypto.lms;

/* JADX INFO: loaded from: classes7.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LMSigParameters f35959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LMOtsParameters f35960b;

    public p(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters) {
        this.f35959a = lMSigParameters;
        this.f35960b = lMOtsParameters;
    }

    public LMOtsParameters getLMOTSParam() {
        return this.f35960b;
    }

    public LMSigParameters getLMSigParam() {
        return this.f35959a;
    }
}
