package eg;

/* JADX INFO: loaded from: classes7.dex */
public class j0 implements org.bouncycastle.crypto.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f24459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f24461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f24462d;

    public j0(byte[] bArr, boolean z10, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            throw new IllegalArgumentException("IKM (input keying material) should not be null");
        }
        this.f24459a = org.bouncycastle.util.a.clone(bArr);
        this.f24460b = z10;
        if (bArr2 == null || bArr2.length == 0) {
            this.f24461c = null;
        } else {
            this.f24461c = org.bouncycastle.util.a.clone(bArr2);
        }
        if (bArr3 == null) {
            this.f24462d = new byte[0];
        } else {
            this.f24462d = org.bouncycastle.util.a.clone(bArr3);
        }
    }

    public static j0 defaultParameters(byte[] bArr) {
        return new j0(bArr, false, null, null);
    }

    public static j0 skipExtractParameters(byte[] bArr, byte[] bArr2) {
        return new j0(bArr, true, null, bArr2);
    }

    public byte[] getIKM() {
        return org.bouncycastle.util.a.clone(this.f24459a);
    }

    public byte[] getInfo() {
        return org.bouncycastle.util.a.clone(this.f24462d);
    }

    public byte[] getSalt() {
        return org.bouncycastle.util.a.clone(this.f24461c);
    }

    public boolean skipExtract() {
        return this.f24460b;
    }

    public j0(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this(bArr, false, bArr2, bArr3);
    }
}
