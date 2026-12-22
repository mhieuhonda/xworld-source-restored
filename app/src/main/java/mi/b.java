package mi;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends eg.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f33189c;

    public b(int i10, byte[] bArr) {
        super(false);
        if (bArr.length != c.b(i10)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f33188b = i10;
        this.f33189c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getPublicData() {
        return org.bouncycastle.util.a.clone(this.f33189c);
    }

    public int getSecurityCategory() {
        return this.f33188b;
    }
}
