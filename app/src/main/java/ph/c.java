package ph;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f37579c;

    public c(b bVar, byte[] bArr) {
        super(true, bVar);
        this.f37579c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return getPrivateKey();
    }

    public byte[] getPrivateKey() {
        return org.bouncycastle.util.a.clone(this.f37579c);
    }
}
