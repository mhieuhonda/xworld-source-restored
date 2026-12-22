package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends o implements x, org.bouncycastle.util.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f36219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f36220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f36221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f36223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile long f36224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile BDSStateMap f36225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f36226j;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p f36227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f36228b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f36229c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f36230d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f36231e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte[] f36232f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte[] f36233g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public BDSStateMap f36234h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f36235i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public u f36236j = null;

        public b(p pVar) {
            this.f36227a = pVar;
        }

        public q build() {
            return new q(this);
        }

        public b withBDSState(BDSStateMap bDSStateMap) {
            if (bDSStateMap.getMaxIndex() == 0) {
                this.f36234h = new BDSStateMap(bDSStateMap, (1 << this.f36227a.getHeight()) - 1);
                return this;
            }
            this.f36234h = bDSStateMap;
            return this;
        }

        public b withIndex(long j10) {
            this.f36228b = j10;
            return this;
        }

        public b withMaxIndex(long j10) {
            this.f36229c = j10;
            return this;
        }

        public b withPrivateKey(byte[] bArr) {
            this.f36235i = y.cloneArray(bArr);
            this.f36236j = this.f36227a.getXMSSParameters();
            return this;
        }

        public b withPublicSeed(byte[] bArr) {
            this.f36232f = y.cloneArray(bArr);
            return this;
        }

        public b withRoot(byte[] bArr) {
            this.f36233g = y.cloneArray(bArr);
            return this;
        }

        public b withSecretKeyPRF(byte[] bArr) {
            this.f36231e = y.cloneArray(bArr);
            return this;
        }

        public b withSecretKeySeed(byte[] bArr) {
            this.f36230d = y.cloneArray(bArr);
            return this;
        }
    }

    public q(b bVar) {
        super(true, bVar.f36227a.getTreeDigest());
        p pVar = bVar.f36227a;
        this.f36219c = pVar;
        if (pVar == null) {
            throw new NullPointerException("params == null");
        }
        int treeDigestSize = pVar.getTreeDigestSize();
        byte[] bArr = bVar.f36235i;
        if (bArr != null) {
            if (bVar.f36236j == null) {
                throw new NullPointerException("xmss == null");
            }
            int height = pVar.getHeight();
            int i10 = (height + 7) / 8;
            this.f36224h = y.bytesToXBigEndian(bArr, 0, i10);
            if (!y.isIndexValid(height, this.f36224h)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f36220d = y.extractBytesAtOffset(bArr, i10, treeDigestSize);
            int i11 = i10 + treeDigestSize;
            this.f36221e = y.extractBytesAtOffset(bArr, i11, treeDigestSize);
            int i12 = i11 + treeDigestSize;
            this.f36222f = y.extractBytesAtOffset(bArr, i12, treeDigestSize);
            int i13 = i12 + treeDigestSize;
            this.f36223g = y.extractBytesAtOffset(bArr, i13, treeDigestSize);
            int i14 = i13 + treeDigestSize;
            try {
                this.f36225i = ((BDSStateMap) y.deserialize(y.extractBytesAtOffset(bArr, i14, bArr.length - i14), BDSStateMap.class)).withWOTSDigest(bVar.f36236j.getTreeDigestOID());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        this.f36224h = bVar.f36228b;
        byte[] bArr2 = bVar.f36230d;
        if (bArr2 == null) {
            this.f36220d = new byte[treeDigestSize];
        } else {
            if (bArr2.length != treeDigestSize) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f36220d = bArr2;
        }
        byte[] bArr3 = bVar.f36231e;
        if (bArr3 == null) {
            this.f36221e = new byte[treeDigestSize];
        } else {
            if (bArr3.length != treeDigestSize) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f36221e = bArr3;
        }
        byte[] bArr4 = bVar.f36232f;
        if (bArr4 == null) {
            this.f36222f = new byte[treeDigestSize];
        } else {
            if (bArr4.length != treeDigestSize) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f36222f = bArr4;
        }
        byte[] bArr5 = bVar.f36233g;
        if (bArr5 == null) {
            this.f36223g = new byte[treeDigestSize];
        } else {
            if (bArr5.length != treeDigestSize) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f36223g = bArr5;
        }
        BDSStateMap bDSStateMap = bVar.f36234h;
        if (bDSStateMap != null) {
            this.f36225i = bDSStateMap;
        } else {
            if (!y.isIndexValid(pVar.getHeight(), bVar.f36228b) || bArr4 == null || bArr2 == null) {
                bDSStateMap = new BDSStateMap(bVar.f36229c + 1);
                this.f36225i = bDSStateMap;
            } else {
                this.f36225i = new BDSStateMap(pVar, bVar.f36228b, bArr4, bArr2);
            }
        }
        if (bVar.f36229c >= 0 && bVar.f36229c != this.f36225i.getMaxIndex()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public q a() {
        synchronized (this) {
            try {
                if (getIndex() < this.f36225i.getMaxIndex()) {
                    this.f36225i.updateState(this.f36219c, this.f36224h, this.f36222f, this.f36220d);
                    this.f36224h++;
                } else {
                    this.f36224h = this.f36225i.getMaxIndex() + 1;
                    this.f36225i = new BDSStateMap(this.f36225i.getMaxIndex());
                }
                this.f36226j = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public q extractKeyShard(int i10) {
        q qVarBuild;
        if (i10 < 1) {
            throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
        }
        synchronized (this) {
            long j10 = i10;
            try {
                if (j10 > getUsagesRemaining()) {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
                qVarBuild = new b(this.f36219c).withSecretKeySeed(this.f36220d).withSecretKeyPRF(this.f36221e).withPublicSeed(this.f36222f).withRoot(this.f36223g).withIndex(getIndex()).withBDSState(new BDSStateMap(this.f36225i, (getIndex() + j10) - 1)).build();
                for (int i11 = 0; i11 != i10; i11++) {
                    a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return qVarBuild;
    }

    @Override // org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        byte[] byteArray;
        synchronized (this) {
            byteArray = toByteArray();
        }
        return byteArray;
    }

    public long getIndex() {
        return this.f36224h;
    }

    public q getNextKey() {
        q qVarExtractKeyShard;
        synchronized (this) {
            qVarExtractKeyShard = extractKeyShard(1);
        }
        return qVarExtractKeyShard;
    }

    public p getParameters() {
        return this.f36219c;
    }

    public byte[] getPublicSeed() {
        return y.cloneArray(this.f36222f);
    }

    public byte[] getRoot() {
        return y.cloneArray(this.f36223g);
    }

    public byte[] getSecretKeyPRF() {
        return y.cloneArray(this.f36221e);
    }

    public byte[] getSecretKeySeed() {
        return y.cloneArray(this.f36220d);
    }

    public long getUsagesRemaining() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (this.f36225i.getMaxIndex() - getIndex()) + 1;
        }
        return maxIndex;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.x
    public byte[] toByteArray() {
        byte[] bArrConcatenate;
        synchronized (this) {
            try {
                int treeDigestSize = this.f36219c.getTreeDigestSize();
                int height = (this.f36219c.getHeight() + 7) / 8;
                byte[] bArr = new byte[height + treeDigestSize + treeDigestSize + treeDigestSize + treeDigestSize];
                y.copyBytesAtOffset(bArr, y.toBytesBigEndian(this.f36224h, height), 0);
                y.copyBytesAtOffset(bArr, this.f36220d, height);
                int i10 = height + treeDigestSize;
                y.copyBytesAtOffset(bArr, this.f36221e, i10);
                int i11 = i10 + treeDigestSize;
                y.copyBytesAtOffset(bArr, this.f36222f, i11);
                y.copyBytesAtOffset(bArr, this.f36223g, i11 + treeDigestSize);
                try {
                    bArrConcatenate = org.bouncycastle.util.a.concatenate(bArr, y.serialize(this.f36225i));
                } catch (IOException e10) {
                    throw new IllegalStateException("error serializing bds state: " + e10.getMessage(), e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrConcatenate;
    }
}
