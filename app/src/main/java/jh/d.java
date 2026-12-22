package jh;

/* JADX INFO: loaded from: classes7.dex */
public class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f29724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f29725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f29726e;

    public d(c cVar, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(true, cVar);
        this.f29724c = org.bouncycastle.util.a.clone(bArr);
        this.f29725d = org.bouncycastle.util.a.clone(bArr2);
        this.f29726e = org.bouncycastle.util.a.clone(bArr3);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.concatenate(this.f29724c, this.f29725d, this.f29726e);
    }
}
