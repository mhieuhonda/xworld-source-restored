package lh;

/* JADX INFO: loaded from: classes7.dex */
public class g extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f32969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f32970d;

    public g(e eVar, byte[] bArr) {
        super(false, eVar);
        this.f32969c = org.bouncycastle.util.a.copyOfRange(bArr, 0, bArr.length - 32);
        this.f32970d = org.bouncycastle.util.a.copyOfRange(bArr, bArr.length - 32, bArr.length);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        return org.bouncycastle.util.a.concatenate(bArr, bArr2);
    }

    public byte[] getEncoded() {
        return a(this.f32969c, this.f32970d);
    }

    public byte[] getPublicKey() {
        return getEncoded();
    }

    public byte[] getRho() {
        return org.bouncycastle.util.a.clone(this.f32970d);
    }

    public byte[] getT() {
        return org.bouncycastle.util.a.clone(this.f32969c);
    }

    public g(e eVar, byte[] bArr, byte[] bArr2) {
        super(false, eVar);
        this.f32969c = org.bouncycastle.util.a.clone(bArr);
        this.f32970d = org.bouncycastle.util.a.clone(bArr2);
    }
}
