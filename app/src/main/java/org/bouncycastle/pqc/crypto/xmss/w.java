package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends n implements x, org.bouncycastle.util.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f36269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f36271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36272f;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u f36273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f36274b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f36275c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f36276d = null;

        public b(u uVar) {
            this.f36273a = uVar;
        }

        public w build() {
            return new w(this);
        }

        public b withPublicKey(byte[] bArr) {
            this.f36276d = y.cloneArray(bArr);
            return this;
        }

        public b withPublicSeed(byte[] bArr) {
            this.f36275c = y.cloneArray(bArr);
            return this;
        }

        public b withRoot(byte[] bArr) {
            this.f36274b = y.cloneArray(bArr);
            return this;
        }
    }

    public w(b bVar) {
        super(false, bVar.f36273a.e());
        u uVar = bVar.f36273a;
        this.f36269c = uVar;
        if (uVar == null) {
            throw new NullPointerException("params == null");
        }
        int treeDigestSize = uVar.getTreeDigestSize();
        byte[] bArr = bVar.f36276d;
        if (bArr != null) {
            if (bArr.length == treeDigestSize + treeDigestSize) {
                this.f36270d = 0;
                this.f36271e = y.extractBytesAtOffset(bArr, 0, treeDigestSize);
                this.f36272f = y.extractBytesAtOffset(bArr, treeDigestSize, treeDigestSize);
                return;
            } else {
                if (bArr.length != treeDigestSize + 4 + treeDigestSize) {
                    throw new IllegalArgumentException("public key has wrong size");
                }
                this.f36270d = org.bouncycastle.util.n.bigEndianToInt(bArr, 0);
                this.f36271e = y.extractBytesAtOffset(bArr, 4, treeDigestSize);
                this.f36272f = y.extractBytesAtOffset(bArr, 4 + treeDigestSize, treeDigestSize);
                return;
            }
        }
        if (uVar.d() != null) {
            this.f36270d = uVar.d().getOid();
        } else {
            this.f36270d = 0;
        }
        byte[] bArr2 = bVar.f36274b;
        if (bArr2 == null) {
            this.f36271e = new byte[treeDigestSize];
        } else {
            if (bArr2.length != treeDigestSize) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f36271e = bArr2;
        }
        byte[] bArr3 = bVar.f36275c;
        if (bArr3 == null) {
            this.f36272f = new byte[treeDigestSize];
        } else {
            if (bArr3.length != treeDigestSize) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f36272f = bArr3;
        }
    }

    @Override // org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        return toByteArray();
    }

    public u getParameters() {
        return this.f36269c;
    }

    public byte[] getPublicSeed() {
        return y.cloneArray(this.f36272f);
    }

    public byte[] getRoot() {
        return y.cloneArray(this.f36271e);
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.x
    public byte[] toByteArray() {
        byte[] bArr;
        int treeDigestSize = this.f36269c.getTreeDigestSize();
        int i10 = this.f36270d;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[treeDigestSize + 4 + treeDigestSize];
            org.bouncycastle.util.n.intToBigEndian(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[treeDigestSize + treeDigestSize];
        }
        y.copyBytesAtOffset(bArr, this.f36271e, i11);
        y.copyBytesAtOffset(bArr, this.f36272f, i11 + treeDigestSize);
        return bArr;
    }
}
