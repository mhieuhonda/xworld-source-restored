package kl;

import java.util.Hashtable;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.spongycastle.crypto.l;
import org.spongycastle.util.f;

/* JADX INFO: loaded from: classes7.dex */
public class c implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f30212h = {1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Hashtable f30213i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f30214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f30215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f30216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f30217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public jl.c f30218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30220g;

    static {
        Hashtable hashtable = new Hashtable();
        f30213i = hashtable;
        hashtable.put("SHA-1", f.valueOf(440));
        hashtable.put("SHA-224", f.valueOf(440));
        hashtable.put(n.SHA_256, f.valueOf(440));
        hashtable.put(sh.a.SHA512_256, f.valueOf(440));
        hashtable.put("SHA-512/224", f.valueOf(440));
        hashtable.put("SHA-384", f.valueOf(888));
        hashtable.put(n.SHA_512, f.valueOf(888));
    }

    public c(l lVar, int i10, jl.c cVar, byte[] bArr, byte[] bArr2) {
        if (i10 > e.a(lVar)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (cVar.entropySize() < i10) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        this.f30214a = lVar;
        this.f30218e = cVar;
        this.f30219f = i10;
        this.f30220g = ((Integer) f30213i.get(lVar.getAlgorithmName())).intValue();
        byte[] bArrC = e.c(this.f30214a, org.spongycastle.util.a.concatenate(c(), bArr2, bArr), this.f30220g);
        this.f30215b = bArrC;
        byte[] bArr3 = new byte[bArrC.length + 1];
        System.arraycopy(bArrC, 0, bArr3, 1, bArrC.length);
        this.f30216c = e.c(this.f30214a, bArr3, this.f30220g);
        this.f30217d = 1L;
    }

    private byte[] c() {
        byte[] entropy = this.f30218e.getEntropy();
        if (entropy.length >= (this.f30219f + 7) / 8) {
            return entropy;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    public final void a(byte[] bArr, byte[] bArr2) {
        int i10 = 0;
        for (int i11 = 1; i11 <= bArr2.length; i11++) {
            int i12 = (bArr[bArr.length - i11] & 255) + (bArr2[bArr2.length - i11] & 255) + i10;
            i10 = i12 > 255 ? 1 : 0;
            bArr[bArr.length - i11] = (byte) i12;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i13 = (bArr[bArr.length - length] & 255) + i10;
            i10 = i13 > 255 ? 1 : 0;
            bArr[bArr.length - length] = (byte) i13;
        }
    }

    public final void b(byte[] bArr, byte[] bArr2) {
        this.f30214a.update(bArr, 0, bArr.length);
        this.f30214a.doFinal(bArr2, 0);
    }

    public final byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[this.f30214a.getDigestSize()];
        b(bArr, bArr2);
        return bArr2;
    }

    public final byte[] e(byte[] bArr, int i10) {
        int i11 = i10 / 8;
        int digestSize = i11 / this.f30214a.getDigestSize();
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        byte[] bArr3 = new byte[i11];
        int digestSize2 = this.f30214a.getDigestSize();
        byte[] bArr4 = new byte[digestSize2];
        for (int i12 = 0; i12 <= digestSize; i12++) {
            b(bArr2, bArr4);
            int i13 = i12 * digestSize2;
            int i14 = i11 - i13;
            if (i14 > digestSize2) {
                i14 = digestSize2;
            }
            System.arraycopy(bArr4, 0, bArr3, i13, i14);
            a(bArr2, f30212h);
        }
        return bArr3;
    }

    @Override // kl.d
    public int generate(byte[] bArr, byte[] bArr2, boolean z10) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.f30217d > 140737488355328L) {
            return -1;
        }
        if (z10) {
            reseed(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            byte[] bArr3 = this.f30215b;
            byte[] bArr4 = new byte[bArr3.length + 1 + bArr2.length];
            bArr4[0] = 2;
            System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
            System.arraycopy(bArr2, 0, bArr4, this.f30215b.length + 1, bArr2.length);
            a(this.f30215b, d(bArr4));
        }
        byte[] bArrE = e(this.f30215b, length);
        byte[] bArr5 = this.f30215b;
        byte[] bArr6 = new byte[bArr5.length + 1];
        System.arraycopy(bArr5, 0, bArr6, 1, bArr5.length);
        bArr6[0] = 3;
        a(this.f30215b, d(bArr6));
        a(this.f30215b, this.f30216c);
        a(this.f30215b, new byte[]{(byte) (r5 >> 24), (byte) (r5 >> 16), (byte) (r5 >> 8), (byte) this.f30217d});
        this.f30217d++;
        System.arraycopy(bArrE, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // kl.d
    public int getBlockSize() {
        return this.f30214a.getDigestSize() * 8;
    }

    @Override // kl.d
    public void reseed(byte[] bArr) {
        byte[] bArrC = e.c(this.f30214a, org.spongycastle.util.a.concatenate(f30212h, this.f30215b, c(), bArr), this.f30220g);
        this.f30215b = bArrC;
        byte[] bArr2 = new byte[bArrC.length + 1];
        bArr2[0] = 0;
        System.arraycopy(bArrC, 0, bArr2, 1, bArrC.length);
        this.f30216c = e.c(this.f30214a, bArr2, this.f30220g);
        this.f30217d = 1L;
    }
}
