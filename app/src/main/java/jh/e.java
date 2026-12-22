package jh;

/* JADX INFO: loaded from: classes7.dex */
public class e extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f29727c;

    public e(c cVar, byte[] bArr) {
        super(false, cVar);
        this.f29727c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f29727c);
    }
}
