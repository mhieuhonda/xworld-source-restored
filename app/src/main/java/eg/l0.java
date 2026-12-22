package eg;

/* JADX INFO: loaded from: classes7.dex */
public class l0 implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f24469a;

    public l0(int i10) {
        this.f24469a = new byte[i10];
    }

    public void copyTo(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.f24469a;
        if (bArr2.length != i11) {
            throw new IllegalArgumentException("len");
        }
        System.arraycopy(bArr2, 0, bArr, i10, i11);
    }

    public byte[] getKey() {
        return this.f24469a;
    }

    public int getKeyLength() {
        return this.f24469a.length;
    }

    public l0 reverse() {
        l0 l0Var = new l0(this.f24469a.length);
        org.bouncycastle.util.a.reverse(this.f24469a, l0Var.f24469a);
        return l0Var;
    }

    public l0(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public l0(byte[] bArr, int i10, int i11) {
        this(i11);
        System.arraycopy(bArr, i10, this.f24469a, 0, i11);
    }
}
