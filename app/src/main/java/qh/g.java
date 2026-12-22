package qh;

/* JADX INFO: loaded from: classes7.dex */
public class g extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f43550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f43551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f43552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f43553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f43554g;

    public g(f fVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(true, fVar);
        this.f43550c = org.bouncycastle.util.a.clone(bArr);
        this.f43551d = org.bouncycastle.util.a.clone(bArr2);
        this.f43552e = org.bouncycastle.util.a.clone(bArr3);
        this.f43553f = org.bouncycastle.util.a.clone(bArr4);
        this.f43554g = org.bouncycastle.util.a.clone(bArr5);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[getParameters().getPrivateKeyBytes()];
        byte[] bArr2 = this.f43550c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = this.f43551d;
        System.arraycopy(bArr3, 0, bArr, this.f43550c.length, bArr3.length);
        byte[] bArr4 = this.f43552e;
        System.arraycopy(bArr4, 0, bArr, this.f43550c.length + this.f43551d.length, bArr4.length);
        byte[] bArr5 = this.f43553f;
        System.arraycopy(bArr5, 0, bArr, this.f43550c.length + this.f43551d.length + this.f43552e.length, bArr5.length);
        byte[] bArr6 = this.f43554g;
        System.arraycopy(bArr6, 0, bArr, this.f43550c.length + this.f43551d.length + this.f43552e.length + this.f43553f.length, bArr6.length);
        return bArr;
    }

    public byte[] getF() {
        return org.bouncycastle.util.a.clone(this.f43550c);
    }

    public byte[] getGinv() {
        return org.bouncycastle.util.a.clone(this.f43551d);
    }

    public byte[] getHash() {
        return org.bouncycastle.util.a.clone(this.f43554g);
    }

    public byte[] getPk() {
        return org.bouncycastle.util.a.clone(this.f43552e);
    }

    public byte[] getRho() {
        return org.bouncycastle.util.a.clone(this.f43553f);
    }
}
