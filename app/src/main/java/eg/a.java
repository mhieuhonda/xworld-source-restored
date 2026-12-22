package eg;

/* JADX INFO: loaded from: classes7.dex */
public class a implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f24417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f24418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l0 f24419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24420d;

    public a(l0 l0Var, int i10, byte[] bArr) {
        this(l0Var, i10, bArr, null);
    }

    public byte[] getAssociatedText() {
        return org.bouncycastle.util.a.clone(this.f24417a);
    }

    public l0 getKey() {
        return this.f24419c;
    }

    public int getMacSize() {
        return this.f24420d;
    }

    public byte[] getNonce() {
        return org.bouncycastle.util.a.clone(this.f24418b);
    }

    public a(l0 l0Var, int i10, byte[] bArr, byte[] bArr2) {
        this.f24419c = l0Var;
        this.f24418b = org.bouncycastle.util.a.clone(bArr);
        this.f24420d = i10;
        this.f24417a = org.bouncycastle.util.a.clone(bArr2);
    }
}
