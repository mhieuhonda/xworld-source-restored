package il;

/* JADX INFO: loaded from: classes7.dex */
public class c0 implements org.spongycastle.crypto.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25722a;

    public c0(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public byte[] getKey() {
        return this.f25722a;
    }

    public c0(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f25722a = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
