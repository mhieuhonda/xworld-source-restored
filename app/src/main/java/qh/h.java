package qh;

/* JADX INFO: loaded from: classes7.dex */
public class h extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f43555c;

    public h(f fVar, byte[] bArr) {
        super(false, fVar);
        this.f43555c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f43555c);
    }
}
