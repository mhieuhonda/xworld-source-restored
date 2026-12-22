package kh;

/* JADX INFO: loaded from: classes7.dex */
public class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f30142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f30143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f30144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f30145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f30146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f30147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f30148i;

    public d(c cVar, byte[] bArr, e eVar) {
        super(true, cVar);
        a aVarA = cVar.a(null);
        this.f30142c = org.bouncycastle.util.a.copyOfRange(bArr, 0, 32);
        this.f30143d = org.bouncycastle.util.a.copyOfRange(bArr, 32, 64);
        this.f30144e = org.bouncycastle.util.a.copyOfRange(bArr, 64, 128);
        int i10 = (aVarA.i() * aVarA.l()) + 128;
        this.f30145f = org.bouncycastle.util.a.copyOfRange(bArr, 128, i10);
        int iH = (aVarA.h() * aVarA.l()) + i10;
        this.f30146g = org.bouncycastle.util.a.copyOfRange(bArr, i10, iH);
        this.f30147h = org.bouncycastle.util.a.copyOfRange(bArr, iH, (aVarA.h() * 416) + iH);
        if (eVar != null) {
            this.f30148i = eVar.getT1();
        } else {
            this.f30148i = null;
        }
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.concatenate(new byte[][]{this.f30142c, this.f30143d, this.f30144e, this.f30145f, this.f30146g, this.f30147h});
    }

    public byte[] getK() {
        return org.bouncycastle.util.a.clone(this.f30143d);
    }

    public byte[] getPrivateKey() {
        return getEncoded();
    }

    public byte[] getPublicKey() {
        return e.a(this.f30142c, this.f30148i);
    }

    public e getPublicKeyParameters() {
        return new e(getParameters(), this.f30142c, this.f30148i);
    }

    public byte[] getRho() {
        return org.bouncycastle.util.a.clone(this.f30142c);
    }

    public byte[] getS1() {
        return org.bouncycastle.util.a.clone(this.f30145f);
    }

    public byte[] getS2() {
        return org.bouncycastle.util.a.clone(this.f30146g);
    }

    public byte[] getT0() {
        return org.bouncycastle.util.a.clone(this.f30147h);
    }

    public byte[] getT1() {
        return org.bouncycastle.util.a.clone(this.f30148i);
    }

    public byte[] getTr() {
        return org.bouncycastle.util.a.clone(this.f30144e);
    }

    public d(c cVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        super(true, cVar);
        this.f30142c = org.bouncycastle.util.a.clone(bArr);
        this.f30143d = org.bouncycastle.util.a.clone(bArr2);
        this.f30144e = org.bouncycastle.util.a.clone(bArr3);
        this.f30145f = org.bouncycastle.util.a.clone(bArr4);
        this.f30146g = org.bouncycastle.util.a.clone(bArr5);
        this.f30147h = org.bouncycastle.util.a.clone(bArr6);
        this.f30148i = org.bouncycastle.util.a.clone(bArr7);
    }
}
