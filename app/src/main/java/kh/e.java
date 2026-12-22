package kh;

/* JADX INFO: loaded from: classes7.dex */
public class e extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f30149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f30150d;

    public e(c cVar, byte[] bArr) {
        super(false, cVar);
        this.f30149c = org.bouncycastle.util.a.copyOfRange(bArr, 0, 32);
        this.f30150d = org.bouncycastle.util.a.copyOfRange(bArr, 32, bArr.length);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        return org.bouncycastle.util.a.concatenate(bArr, bArr2);
    }

    public byte[] getEncoded() {
        return a(this.f30149c, this.f30150d);
    }

    public byte[] getRho() {
        return org.bouncycastle.util.a.clone(this.f30149c);
    }

    public byte[] getT1() {
        return org.bouncycastle.util.a.clone(this.f30150d);
    }

    public e(c cVar, byte[] bArr, byte[] bArr2) {
        super(false, cVar);
        this.f30149c = org.bouncycastle.util.a.clone(bArr);
        this.f30150d = org.bouncycastle.util.a.clone(bArr2);
    }
}
