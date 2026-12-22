package rh;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f45260c;

    public c(b bVar, byte[] bArr) {
        super(true, bVar);
        this.f45260c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f45260c);
    }
}
