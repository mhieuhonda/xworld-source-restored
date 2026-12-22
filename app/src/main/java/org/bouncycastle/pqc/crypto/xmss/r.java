package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends o implements x, org.bouncycastle.util.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f36237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f36239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36240f;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p f36241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f36242b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f36243c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f36244d = null;

        public b(p pVar) {
            this.f36241a = pVar;
        }

        public r build() {
            return new r(this);
        }

        public b withPublicKey(byte[] bArr) {
            this.f36244d = y.cloneArray(bArr);
            return this;
        }

        public b withPublicSeed(byte[] bArr) {
            this.f36243c = y.cloneArray(bArr);
            return this;
        }

        public b withRoot(byte[] bArr) {
            this.f36242b = y.cloneArray(bArr);
            return this;
        }
    }

    public r(b bVar) {
        super(false, bVar.f36241a.getTreeDigest());
        p pVar = bVar.f36241a;
        this.f36237c = pVar;
        if (pVar == null) {
            throw new NullPointerException("params == null");
        }
        int treeDigestSize = pVar.getTreeDigestSize();
        byte[] bArr = bVar.f36244d;
        if (bArr != null) {
            if (bArr.length == treeDigestSize + treeDigestSize) {
                this.f36238d = 0;
                this.f36239e = y.extractBytesAtOffset(bArr, 0, treeDigestSize);
                this.f36240f = y.extractBytesAtOffset(bArr, treeDigestSize, treeDigestSize);
                return;
            } else {
                if (bArr.length != treeDigestSize + 4 + treeDigestSize) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f36238d = org.bouncycastle.util.n.bigEndianToInt(bArr, 0);
                this.f36239e = y.extractBytesAtOffset(bArr, 4, treeDigestSize);
                this.f36240f = y.extractBytesAtOffset(bArr, 4 + treeDigestSize, treeDigestSize);
                return;
            }
        }
        if (pVar.getOid() != null) {
            this.f36238d = pVar.getOid().getOid();
        } else {
            this.f36238d = 0;
        }
        byte[] bArr2 = bVar.f36242b;
        if (bArr2 == null) {
            this.f36239e = new byte[treeDigestSize];
        } else {
            if (bArr2.length != treeDigestSize) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f36239e = bArr2;
        }
        byte[] bArr3 = bVar.f36243c;
        if (bArr3 == null) {
            this.f36240f = new byte[treeDigestSize];
        } else {
            if (bArr3.length != treeDigestSize) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f36240f = bArr3;
        }
    }

    @Override // org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        return toByteArray();
    }

    public p getParameters() {
        return this.f36237c;
    }

    public byte[] getPublicSeed() {
        return y.cloneArray(this.f36240f);
    }

    public byte[] getRoot() {
        return y.cloneArray(this.f36239e);
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.x
    public byte[] toByteArray() {
        byte[] bArr;
        int treeDigestSize = this.f36237c.getTreeDigestSize();
        int i10 = this.f36238d;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[treeDigestSize + 4 + treeDigestSize];
            org.bouncycastle.util.n.intToBigEndian(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[treeDigestSize + treeDigestSize];
        }
        y.copyBytesAtOffset(bArr, this.f36239e, i11);
        y.copyBytesAtOffset(bArr, this.f36240f, i11 + treeDigestSize);
        return bArr;
    }
}
