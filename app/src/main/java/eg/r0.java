package eg;

/* JADX INFO: loaded from: classes7.dex */
public class r0 implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f24498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.bouncycastle.crypto.f f24499b;

    public r0(org.bouncycastle.crypto.f fVar, byte[] bArr) {
        this(fVar, bArr, 0, bArr.length);
    }

    public org.bouncycastle.crypto.f getParameters() {
        return this.f24499b;
    }

    public byte[] getUKM() {
        return this.f24498a;
    }

    public r0(org.bouncycastle.crypto.f fVar, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f24498a = bArr2;
        this.f24499b = fVar;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
