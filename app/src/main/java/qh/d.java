package qh;

/* JADX INFO: loaded from: classes7.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f43538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f43539d;

    public d(b bVar, byte[] bArr) {
        super(false, bVar);
        byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr, 0, 32);
        this.f43538c = bArrCopyOfRange;
        this.f43539d = org.bouncycastle.util.a.copyOfRange(bArr, bArrCopyOfRange.length, bArr.length);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[getParameters().getPublicKeyBytes()];
        byte[] bArr2 = this.f43538c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = this.f43539d;
        System.arraycopy(bArr3, 0, bArr, this.f43538c.length, bArr3.length);
        return bArr;
    }
}
