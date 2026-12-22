package fg;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.crypto.d f24882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f24883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f24884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f24885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f24886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f24887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f24888g = 1;

    public g(org.bouncycastle.crypto.d dVar, byte[] bArr, c cVar) {
        this.f24882a = dVar;
        this.f24883b = cVar;
        byte[] bArr2 = new byte[dVar.getBlockSize()];
        this.f24884c = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f24885d = new byte[dVar.getBlockSize()];
        this.f24886e = new byte[dVar.getBlockSize()];
    }

    public static boolean d(byte[] bArr, int i10) {
        return bArr != null && bArr.length > i10;
    }

    public int a(byte[] bArr, boolean z10) {
        int length = this.f24886e.length;
        long j10 = this.f24888g;
        if (length == 8) {
            if (j10 > 32768) {
                return -1;
            }
            if (d(bArr, 512)) {
                throw new IllegalArgumentException("Number of bits per request limited to 4096");
            }
        } else {
            if (j10 > 8388608) {
                return -1;
            }
            if (d(bArr, 32768)) {
                throw new IllegalArgumentException("Number of bits per request limited to 262144");
            }
        }
        if (z10 || this.f24887f == null) {
            byte[] entropy = this.f24883b.getEntropy();
            this.f24887f = entropy;
            if (entropy.length != this.f24882a.getBlockSize()) {
                throw new IllegalStateException("Insufficient entropy returned");
            }
        }
        int length2 = bArr.length / this.f24886e.length;
        for (int i10 = 0; i10 < length2; i10++) {
            this.f24882a.processBlock(this.f24884c, 0, this.f24885d, 0);
            e(this.f24886e, this.f24885d, this.f24887f);
            e(this.f24887f, this.f24886e, this.f24885d);
            byte[] bArr2 = this.f24886e;
            System.arraycopy(bArr2, 0, bArr, bArr2.length * i10, bArr2.length);
            c(this.f24884c);
        }
        int length3 = bArr.length - (this.f24886e.length * length2);
        if (length3 > 0) {
            this.f24882a.processBlock(this.f24884c, 0, this.f24885d, 0);
            e(this.f24886e, this.f24885d, this.f24887f);
            e(this.f24887f, this.f24886e, this.f24885d);
            byte[] bArr3 = this.f24886e;
            System.arraycopy(bArr3, 0, bArr, length2 * bArr3.length, length3);
            c(this.f24884c);
        }
        this.f24888g++;
        return bArr.length * 8;
    }

    public c b() {
        return this.f24883b;
    }

    public final void c(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            byte b10 = (byte) (bArr[length] + 1);
            bArr[length] = b10;
            if (b10 != 0) {
                return;
            }
        }
    }

    public final void e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = (byte) (bArr2[i10] ^ bArr3[i10]);
        }
        this.f24882a.processBlock(bArr, 0, bArr, 0);
    }

    public void f() {
        byte[] entropy = this.f24883b.getEntropy();
        this.f24887f = entropy;
        if (entropy.length != this.f24882a.getBlockSize()) {
            throw new IllegalStateException("Insufficient entropy returned");
        }
        this.f24888g = 1L;
    }
}
