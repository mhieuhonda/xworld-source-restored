package il;

/* JADX INFO: loaded from: classes7.dex */
public class f0 implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.crypto.h f25740b;

    public f0(org.spongycastle.crypto.h hVar, byte[] bArr) {
        this(hVar, bArr, 0, bArr.length);
    }

    public byte[] getIV() {
        return this.f25739a;
    }

    public org.spongycastle.crypto.h getParameters() {
        return this.f25740b;
    }

    public f0(org.spongycastle.crypto.h hVar, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f25739a = bArr2;
        this.f25740b = hVar;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
