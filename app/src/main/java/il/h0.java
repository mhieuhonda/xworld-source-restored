package il;

/* JADX INFO: loaded from: classes7.dex */
public class h0 implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.crypto.h f25747b;

    public h0(org.spongycastle.crypto.h hVar, byte[] bArr) {
        this(hVar, bArr, 0, bArr.length);
    }

    public org.spongycastle.crypto.h getParameters() {
        return this.f25747b;
    }

    public byte[] getUKM() {
        return this.f25746a;
    }

    public h0(org.spongycastle.crypto.h hVar, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f25746a = bArr2;
        this.f25747b = hVar;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
