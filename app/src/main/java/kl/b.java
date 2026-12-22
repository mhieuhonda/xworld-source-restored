package kl;

import il.c0;
import org.spongycastle.crypto.o;

/* JADX INFO: loaded from: classes7.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f30206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f30207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f30208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jl.c f30209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f30210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30211f;

    public b(o oVar, int i10, jl.c cVar, byte[] bArr, byte[] bArr2) {
        if (i10 > e.b(oVar)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (cVar.entropySize() < i10) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        this.f30211f = i10;
        this.f30209d = cVar;
        this.f30210e = oVar;
        byte[] bArrConcatenate = org.spongycastle.util.a.concatenate(a(), bArr2, bArr);
        byte[] bArr3 = new byte[oVar.getMacSize()];
        this.f30206a = bArr3;
        byte[] bArr4 = new byte[bArr3.length];
        this.f30207b = bArr4;
        org.spongycastle.util.a.fill(bArr4, (byte) 1);
        b(bArrConcatenate);
        this.f30208c = 1L;
    }

    private byte[] a() {
        byte[] entropy = this.f30209d.getEntropy();
        if (entropy.length >= (this.f30211f + 7) / 8) {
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
        this.f30210e.init(new c0(this.f30206a));
        o oVar = this.f30210e;
        byte[] bArr2 = this.f30207b;
        oVar.update(bArr2, 0, bArr2.length);
        this.f30210e.update(b10);
        if (bArr != null) {
            this.f30210e.update(bArr, 0, bArr.length);
        }
        this.f30210e.doFinal(this.f30206a, 0);
        this.f30210e.init(new c0(this.f30206a));
        o oVar2 = this.f30210e;
        byte[] bArr3 = this.f30207b;
        oVar2.update(bArr3, 0, bArr3.length);
        this.f30210e.doFinal(this.f30207b, 0);
    }

    @Override // kl.d
    public int generate(byte[] bArr, byte[] bArr2, boolean z10) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.f30208c > 140737488355328L) {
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
        int length3 = bArr.length / this.f30207b.length;
        this.f30210e.init(new c0(this.f30206a));
        for (int i10 = 0; i10 < length3; i10++) {
            o oVar = this.f30210e;
            byte[] bArr4 = this.f30207b;
            oVar.update(bArr4, 0, bArr4.length);
            this.f30210e.doFinal(this.f30207b, 0);
            byte[] bArr5 = this.f30207b;
            System.arraycopy(bArr5, 0, bArr3, bArr5.length * i10, bArr5.length);
        }
        byte[] bArr6 = this.f30207b;
        if (bArr6.length * length3 < length2) {
            this.f30210e.update(bArr6, 0, bArr6.length);
            this.f30210e.doFinal(this.f30207b, 0);
            byte[] bArr7 = this.f30207b;
            System.arraycopy(bArr7, 0, bArr3, bArr7.length * length3, length2 - (length3 * bArr7.length));
        }
        b(bArr2);
        this.f30208c++;
        System.arraycopy(bArr3, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // kl.d
    public int getBlockSize() {
        return this.f30207b.length * 8;
    }

    @Override // kl.d
    public void reseed(byte[] bArr) {
        b(org.spongycastle.util.a.concatenate(a(), bArr));
        this.f30208c = 1L;
    }
}
