package rh;

/* JADX INFO: loaded from: classes7.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f45261c;

    public d(b bVar, byte[] bArr) {
        super(false, bVar);
        this.f45261c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f45261c);
    }
}
