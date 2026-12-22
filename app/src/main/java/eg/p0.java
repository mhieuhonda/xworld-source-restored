package eg;

/* JADX INFO: loaded from: classes7.dex */
public class p0 implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f24490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.crypto.f f24491b;

    public p0(org.bouncycastle.crypto.f fVar, byte[] bArr) {
        this(fVar, bArr, 0, bArr.length);
    }

    public byte[] getIV() {
        return this.f24490a;
    }

    public org.bouncycastle.crypto.f getParameters() {
        return this.f24491b;
    }

    public p0(org.bouncycastle.crypto.f fVar, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f24490a = bArr2;
        this.f24491b = fVar;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
