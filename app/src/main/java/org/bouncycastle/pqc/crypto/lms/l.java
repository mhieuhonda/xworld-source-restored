package org.bouncycastle.pqc.crypto.lms;

/* JADX INFO: loaded from: classes7.dex */
public class l implements org.bouncycastle.crypto.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f35952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LMSigParameters f35953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[][] f35954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f35955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f35956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t[] f35957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile org.bouncycastle.crypto.o f35958h;

    public l(h hVar, LMSigParameters lMSigParameters, org.bouncycastle.crypto.o oVar, byte[] bArr, byte[][] bArr2) {
        this.f35952b = hVar;
        this.f35953c = lMSigParameters;
        this.f35958h = oVar;
        this.f35951a = bArr;
        this.f35954d = bArr2;
        this.f35955e = null;
        this.f35956f = null;
    }

    public byte[] a() {
        return this.f35951a;
    }

    public byte[][] b() {
        return this.f35954d;
    }

    public h c() {
        return this.f35952b;
    }

    public i d() {
        return this.f35955e;
    }

    @Override // org.bouncycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        return this.f35958h.doFinal(bArr, i10);
    }

    public byte[] e() {
        byte[] bArr = new byte[34];
        this.f35958h.doFinal(bArr, 0);
        this.f35958h = null;
        return bArr;
    }

    public LMSigParameters f() {
        return this.f35953c;
    }

    public t[] g() {
        return this.f35957g;
    }

    @Override // org.bouncycastle.crypto.o
    public String getAlgorithmName() {
        return this.f35958h.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.o
    public int getDigestSize() {
        return this.f35958h.getDigestSize();
    }

    public Object getSignature() {
        return this.f35956f;
    }

    public l h(t[] tVarArr) {
        this.f35957g = tVarArr;
        return this;
    }

    @Override // org.bouncycastle.crypto.o
    public void reset() {
        this.f35958h.reset();
    }

    @Override // org.bouncycastle.crypto.o
    public void update(byte b10) {
        this.f35958h.update(b10);
    }

    public l(i iVar, Object obj, org.bouncycastle.crypto.o oVar) {
        this.f35955e = iVar;
        this.f35956f = obj;
        this.f35958h = oVar;
        this.f35951a = null;
        this.f35952b = null;
        this.f35953c = null;
        this.f35954d = null;
    }

    @Override // org.bouncycastle.crypto.o
    public void update(byte[] bArr, int i10, int i11) {
        this.f35958h.update(bArr, i10, i11);
    }
}
