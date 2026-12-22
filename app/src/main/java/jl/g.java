package jl;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f29785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f29786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f29787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f29788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f29789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f29790f = 1;

    public g(org.spongycastle.crypto.e eVar, byte[] bArr, c cVar) {
        this.f29785a = cVar;
        byte[] bArr2 = new byte[eVar.getBlockSize()];
        this.f29786b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f29787c = new byte[eVar.getBlockSize()];
        this.f29788d = new byte[eVar.getBlockSize()];
    }

    public static boolean c(byte[] bArr, int i10) {
        return bArr != null && bArr.length > i10;
    }

    public int a(byte[] bArr, boolean z10) {
        if (this.f29788d.length == 8) {
            if (this.f29790f > 32768) {
                return -1;
            }
            if (c(bArr, 512)) {
                throw new IllegalArgumentException("Number of bits per request limited to 4096");
            }
        } else {
            if (this.f29790f > 8388608) {
                return -1;
            }
            if (c(bArr, 32768)) {
                throw new IllegalArgumentException("Number of bits per request limited to 262144");
            }
        }
        if (z10 || this.f29789e == null) {
            byte[] entropy = this.f29785a.getEntropy();
            this.f29789e = entropy;
            int length = entropy.length;
            throw null;
        }
        int length2 = bArr.length;
        byte[] bArr2 = this.f29788d;
        int length3 = length2 / bArr2.length;
        if (length3 > 0 || bArr.length - (length3 * bArr2.length) > 0) {
            throw null;
        }
        this.f29790f++;
        return bArr.length;
    }

    public c b() {
        return this.f29785a;
    }

    public void d() {
        byte[] entropy = this.f29785a.getEntropy();
        this.f29789e = entropy;
        int length = entropy.length;
        throw null;
    }
}
