package mh;

/* JADX INFO: loaded from: classes7.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f33185c;

    public d(b bVar, byte[] bArr) {
        super(false, bVar);
        this.f33185c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getH() {
        return org.bouncycastle.util.a.clone(this.f33185c);
    }
}
