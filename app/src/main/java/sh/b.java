package sh;

/* JADX INFO: loaded from: classes7.dex */
public class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f45648c;

    public b(byte[] bArr) {
        super(true, null);
        this.f45648c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getKeyData() {
        return org.bouncycastle.util.a.clone(this.f45648c);
    }

    public b(byte[] bArr, String str) {
        super(true, str);
        this.f45648c = org.bouncycastle.util.a.clone(bArr);
    }
}
