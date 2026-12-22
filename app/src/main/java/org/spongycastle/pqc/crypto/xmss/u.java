package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends il.a implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f37185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f37186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f37187d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f37188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f37189b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f37190c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f37191d = null;

        public b(s sVar) {
            this.f37188a = sVar;
        }

        public u build() {
            return new u(this);
        }

        public b withPublicKey(byte[] bArr) {
            this.f37191d = w.cloneArray(bArr);
            return this;
        }

        public b withPublicSeed(byte[] bArr) {
            this.f37190c = w.cloneArray(bArr);
            return this;
        }

        public b withRoot(byte[] bArr) {
            this.f37189b = w.cloneArray(bArr);
            return this;
        }
    }

    public s getParameters() {
        return this.f37185b;
    }

    public byte[] getPublicSeed() {
        return w.cloneArray(this.f37187d);
    }

    public byte[] getRoot() {
        return w.cloneArray(this.f37186c);
    }

    @Override // org.spongycastle.pqc.crypto.xmss.v
    public byte[] toByteArray() {
        int digestSize = this.f37185b.getDigestSize();
        byte[] bArr = new byte[digestSize + digestSize];
        w.copyBytesAtOffset(bArr, this.f37186c, 0);
        w.copyBytesAtOffset(bArr, this.f37187d, digestSize);
        return bArr;
    }

    public u(b bVar) {
        super(false);
        s sVar = bVar.f37188a;
        this.f37185b = sVar;
        if (sVar == null) {
            throw new NullPointerException("params == null");
        }
        int digestSize = sVar.getDigestSize();
        byte[] bArr = bVar.f37191d;
        if (bArr != null) {
            if (bArr.length != digestSize + digestSize) {
                throw new IllegalArgumentException("public key has wrong size");
            }
            this.f37186c = w.extractBytesAtOffset(bArr, 0, digestSize);
            this.f37187d = w.extractBytesAtOffset(bArr, digestSize, digestSize);
            return;
        }
        byte[] bArr2 = bVar.f37189b;
        if (bArr2 == null) {
            this.f37186c = new byte[digestSize];
        } else {
            if (bArr2.length != digestSize) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f37186c = bArr2;
        }
        byte[] bArr3 = bVar.f37190c;
        if (bArr3 == null) {
            this.f37187d = new byte[digestSize];
        } else {
            if (bArr3.length != digestSize) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f37187d = bArr3;
        }
    }
}
