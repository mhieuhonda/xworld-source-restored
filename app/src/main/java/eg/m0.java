package eg;

/* JADX INFO: loaded from: classes7.dex */
public class m0 implements org.bouncycastle.crypto.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f24473a;

    public m0(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public byte[] getSeed() {
        return this.f24473a;
    }

    public m0(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f24473a = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
