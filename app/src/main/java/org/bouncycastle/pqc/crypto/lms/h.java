package org.bouncycastle.pqc.crypto.lms;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LMOtsParameters f35940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f35941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f35943d;

    public h(LMOtsParameters lMOtsParameters, byte[] bArr, int i10, byte[] bArr2) {
        this.f35940a = lMOtsParameters;
        this.f35941b = bArr;
        this.f35942c = i10;
        this.f35943d = bArr2;
    }

    public w a() {
        w wVar = new w(this.f35941b, this.f35943d, b.c(this.f35940a));
        wVar.setQ(this.f35942c);
        return wVar;
    }

    public l b(LMSigParameters lMSigParameters, byte[][] bArr) {
        byte[] bArr2 = new byte[this.f35940a.getN()];
        w wVarA = a();
        wVarA.setJ(-3);
        wVarA.deriveSeed(bArr2, false);
        org.bouncycastle.crypto.o oVarC = b.c(this.f35940a);
        v.b(getI(), oVarC);
        v.e(getQ(), oVarC);
        v.d((short) -32383, oVarC);
        v.b(bArr2, oVarC);
        return new l(this, lMSigParameters, oVarC, bArr2, bArr);
    }

    public byte[] getI() {
        return this.f35941b;
    }

    public byte[] getMasterSecret() {
        return this.f35943d;
    }

    public LMOtsParameters getParameter() {
        return this.f35940a;
    }

    public int getQ() {
        return this.f35942c;
    }
}
