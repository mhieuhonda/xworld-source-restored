package eg;

/* JADX INFO: loaded from: classes7.dex */
public class k0 implements org.bouncycastle.crypto.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f24464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f24465b;

    public k0(byte[] bArr, byte[] bArr2) {
        this.f24465b = bArr;
        this.f24464a = bArr2;
    }

    public byte[] getIV() {
        return this.f24464a;
    }

    public byte[] getSharedSecret() {
        return this.f24465b;
    }
}
