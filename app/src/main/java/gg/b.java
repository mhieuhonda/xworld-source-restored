package gg;

import eg.l0;
import org.bouncycastle.crypto.r;

/* JADX INFO: loaded from: classes7.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public fg.c f25266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f25267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25268f;

    public b(r rVar, int i10, fg.c cVar, byte[] bArr, byte[] bArr2) {
        if (i10 > e.b(rVar)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (cVar.entropySize() < i10) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        this.f25268f = i10;
        this.f25266d = cVar;
        this.f25267e = rVar;
        byte[] bArrConcatenate = org.bouncycastle.util.a.concatenate(a(), bArr2, bArr);
        byte[] bArr3 = new byte[rVar.getMacSize()];
        this.f25263a = bArr3;
        byte[] bArr4 = new byte[bArr3.length];
        this.f25264b = bArr4;
        org.bouncycastle.util.a.fill(bArr4, (byte) 1);
        b(bArrConcatenate);
        this.f25265c = 1L;
    }

    private byte[] a() {
        byte[] entropy = this.f25266d.getEntropy();
        if (entropy.length >= (this.f25268f + 7) / 8) {
            return entropy;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    public final void b(byte[] bArr) {
        c(bArr, (byte) 0);
        if (bArr != null) {
            c(bArr, (byte) 1);
        }
    }

    public final void c(byte[] bArr, byte b10) {
        this.f25267e.init(new l0(this.f25263a));
        r rVar = this.f25267e;
        byte[] bArr2 = this.f25264b;
        rVar.update(bArr2, 0, bArr2.length);
        this.f25267e.update(b10);
        if (bArr != null) {
            this.f25267e.update(bArr, 0, bArr.length);
        }
        this.f25267e.doFinal(this.f25263a, 0);
        this.f25267e.init(new l0(this.f25263a));
        r rVar2 = this.f25267e;
        byte[] bArr3 = this.f25264b;
        rVar2.update(bArr3, 0, bArr3.length);
        this.f25267e.doFinal(this.f25264b, 0);
    }

    @Override // gg.d
    public int generate(byte[] bArr, byte[] bArr2, boolean z10) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.f25265c > 140737488355328L) {
            return -1;
        }
        if (z10) {
            reseed(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            b(bArr2);
        }
        int length2 = bArr.length;
        byte[] bArr3 = new byte[length2];
        int length3 = bArr.length / this.f25264b.length;
        this.f25267e.init(new l0(this.f25263a));
        for (int i10 = 0; i10 < length3; i10++) {
            r rVar = this.f25267e;
            byte[] bArr4 = this.f25264b;
            rVar.update(bArr4, 0, bArr4.length);
            this.f25267e.doFinal(this.f25264b, 0);
            byte[] bArr5 = this.f25264b;
            System.arraycopy(bArr5, 0, bArr3, bArr5.length * i10, bArr5.length);
        }
        byte[] bArr6 = this.f25264b;
        if (bArr6.length * length3 < length2) {
            this.f25267e.update(bArr6, 0, bArr6.length);
            this.f25267e.doFinal(this.f25264b, 0);
            byte[] bArr7 = this.f25264b;
            System.arraycopy(bArr7, 0, bArr3, bArr7.length * length3, length2 - (length3 * bArr7.length));
        }
        b(bArr2);
        this.f25265c++;
        System.arraycopy(bArr3, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // gg.d
    public int getBlockSize() {
        return this.f25264b.length * 8;
    }

    @Override // gg.d
    public void reseed(byte[] bArr) {
        b(org.bouncycastle.util.a.concatenate(a(), bArr));
        this.f25265c = 1L;
    }
}
