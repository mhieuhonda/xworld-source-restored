package mi;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends eg.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f33187c;

    public a(int i10, byte[] bArr) {
        super(true);
        if (bArr.length != c.a(i10)) {
            throw new IllegalArgumentException("invalid key size for security category");
        }
        this.f33186b = i10;
        this.f33187c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getSecret() {
        return org.bouncycastle.util.a.clone(this.f33187c);
    }

    public int getSecurityCategory() {
        return this.f33186b;
    }
}
