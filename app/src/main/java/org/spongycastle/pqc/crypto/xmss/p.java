package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends il.a implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f37159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f37160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f37161d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f37162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f37163b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f37164c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f37165d = null;

        public b(n nVar) {
            this.f37162a = nVar;
        }

        public p build() {
            return new p(this);
        }

        public b withPublicKey(byte[] bArr) {
            this.f37165d = w.cloneArray(bArr);
            return this;
        }

        public b withPublicSeed(byte[] bArr) {
            this.f37164c = w.cloneArray(bArr);
            return this;
        }

        public b withRoot(byte[] bArr) {
            this.f37163b = w.cloneArray(bArr);
            return this;
        }
    }

    public n getParameters() {
        return this.f37159b;
    }

    public byte[] getPublicSeed() {
        return w.cloneArray(this.f37161d);
    }

    public byte[] getRoot() {
        return w.cloneArray(this.f37160c);
    }

    @Override // org.spongycastle.pqc.crypto.xmss.v
    public byte[] toByteArray() {
        int digestSize = this.f37159b.getDigestSize();
        byte[] bArr = new byte[digestSize + digestSize];
        w.copyBytesAtOffset(bArr, this.f37160c, 0);
        w.copyBytesAtOffset(bArr, this.f37161d, digestSize);
        return bArr;
    }

    public p(b bVar) {
        super(false);
        n nVar = bVar.f37162a;
        this.f37159b = nVar;
        if (nVar == null) {
            throw new NullPointerException("params == null");
        }
        int digestSize = nVar.getDigestSize();
        byte[] bArr = bVar.f37165d;
        if (bArr != null) {
            if (bArr.length != digestSize + digestSize) {
                throw new IllegalArgumentException("public key has wrong size");
            }
            this.f37160c = w.extractBytesAtOffset(bArr, 0, digestSize);
            this.f37161d = w.extractBytesAtOffset(bArr, digestSize, digestSize);
            return;
        }
        byte[] bArr2 = bVar.f37163b;
        if (bArr2 == null) {
            this.f37160c = new byte[digestSize];
        } else {
            if (bArr2.length != digestSize) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f37160c = bArr2;
        }
        byte[] bArr3 = bVar.f37164c;
        if (bArr3 == null) {
            this.f37161d = new byte[digestSize];
        } else {
            if (bArr3.length != digestSize) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f37161d = bArr3;
        }
    }
}
