package oh;

/* JADX INFO: loaded from: classes7.dex */
public class b extends eg.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f34206b;

    public b(byte[] bArr) {
        super(false);
        this.f34206b = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getPubData() {
        return org.bouncycastle.util.a.clone(this.f34206b);
    }
}
