package mh;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f33181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f33182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f33183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f33184f;

    public c(b bVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(true, bVar);
        this.f33182d = org.bouncycastle.util.a.clone(bArr);
        this.f33183e = org.bouncycastle.util.a.clone(bArr2);
        this.f33184f = org.bouncycastle.util.a.clone(bArr3);
        this.f33181c = org.bouncycastle.util.a.clone(bArr4);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.concatenate(this.f33182d, this.f33183e, this.f33184f);
    }

    public byte[] getG() {
        return org.bouncycastle.util.a.clone(this.f33183e);
    }

    public byte[] getPublicKey() {
        return org.bouncycastle.util.a.clone(this.f33181c);
    }

    public byte[] getSpolyF() {
        return org.bouncycastle.util.a.clone(this.f33184f);
    }

    public byte[] getSpolyf() {
        return org.bouncycastle.util.a.clone(this.f33182d);
    }
}
