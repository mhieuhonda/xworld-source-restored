package ph;

/* JADX INFO: loaded from: classes7.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f37580c;

    public d(b bVar, byte[] bArr) {
        super(false, bVar);
        this.f37580c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return getPublicKey();
    }

    public byte[] getPublicKey() {
        return org.bouncycastle.util.a.clone(this.f37580c);
    }
}
