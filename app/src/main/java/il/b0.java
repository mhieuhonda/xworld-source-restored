package il;

/* JADX INFO: loaded from: classes7.dex */
public class b0 implements org.spongycastle.crypto.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25720b;

    public b0(byte[] bArr, byte[] bArr2) {
        this.f25720b = bArr;
        this.f25719a = bArr2;
    }

    public byte[] getIV() {
        return this.f25719a;
    }

    public byte[] getSharedSecret() {
        return this.f25720b;
    }
}
