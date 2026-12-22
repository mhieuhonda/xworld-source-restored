package lh;

/* JADX INFO: loaded from: classes7.dex */
public class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f32964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f32965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f32966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f32967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f32968g;

    public f(e eVar, byte[] bArr) {
        super(true, eVar);
        b bVarA = eVar.a();
        this.f32964c = org.bouncycastle.util.a.copyOfRange(bArr, 0, bVarA.getKyberIndCpaSecretKeyBytes());
        int kyberIndCpaSecretKeyBytes = bVarA.getKyberIndCpaSecretKeyBytes();
        this.f32967f = org.bouncycastle.util.a.copyOfRange(bArr, kyberIndCpaSecretKeyBytes, (bVarA.getKyberIndCpaPublicKeyBytes() + kyberIndCpaSecretKeyBytes) - 32);
        int kyberIndCpaPublicKeyBytes = kyberIndCpaSecretKeyBytes + (bVarA.getKyberIndCpaPublicKeyBytes() - 32);
        int i10 = kyberIndCpaPublicKeyBytes + 32;
        this.f32968g = org.bouncycastle.util.a.copyOfRange(bArr, kyberIndCpaPublicKeyBytes, i10);
        int i11 = kyberIndCpaPublicKeyBytes + 64;
        this.f32965d = org.bouncycastle.util.a.copyOfRange(bArr, i10, i11);
        this.f32966e = org.bouncycastle.util.a.copyOfRange(bArr, i11, kyberIndCpaPublicKeyBytes + 96);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.concatenate(new byte[][]{this.f32964c, this.f32967f, this.f32968g, this.f32965d, this.f32966e});
    }

    public byte[] getHPK() {
        return org.bouncycastle.util.a.clone(this.f32965d);
    }

    public byte[] getNonce() {
        return org.bouncycastle.util.a.clone(this.f32966e);
    }

    public byte[] getPrivateKey() {
        return getEncoded();
    }

    public byte[] getPublicKey() {
        return g.a(this.f32967f, this.f32968g);
    }

    public g getPublicKeyParameters() {
        return new g(getParameters(), this.f32967f, this.f32968g);
    }

    public byte[] getRho() {
        return org.bouncycastle.util.a.clone(this.f32968g);
    }

    public byte[] getS() {
        return org.bouncycastle.util.a.clone(this.f32964c);
    }

    public byte[] getT() {
        return org.bouncycastle.util.a.clone(this.f32967f);
    }

    public f(e eVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(true, eVar);
        this.f32964c = org.bouncycastle.util.a.clone(bArr);
        this.f32965d = org.bouncycastle.util.a.clone(bArr2);
        this.f32966e = org.bouncycastle.util.a.clone(bArr3);
        this.f32967f = org.bouncycastle.util.a.clone(bArr4);
        this.f32968g = org.bouncycastle.util.a.clone(bArr5);
    }
}
