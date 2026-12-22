package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.pqc.crypto.xmss.g;

/* JADX INFO: loaded from: classes7.dex */
public final class v extends n implements x, org.bouncycastle.util.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f36254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f36255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f36256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f36257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f36258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile BDS f36259h;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u f36260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36261b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36262c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f36263d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f36264e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte[] f36265f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte[] f36266g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public BDS f36267h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f36268i = null;

        public b(u uVar) {
            this.f36260a = uVar;
        }

        public v build() {
            return new v(this);
        }

        public b withBDSState(BDS bds) {
            this.f36267h = bds;
            return this;
        }

        public b withIndex(int i10) {
            this.f36261b = i10;
            return this;
        }

        public b withMaxIndex(int i10) {
            this.f36262c = i10;
            return this;
        }

        public b withPrivateKey(byte[] bArr) {
            this.f36268i = y.cloneArray(bArr);
            return this;
        }

        public b withPublicSeed(byte[] bArr) {
            this.f36265f = y.cloneArray(bArr);
            return this;
        }

        public b withRoot(byte[] bArr) {
            this.f36266g = y.cloneArray(bArr);
            return this;
        }

        public b withSecretKeyPRF(byte[] bArr) {
            this.f36264e = y.cloneArray(bArr);
            return this;
        }

        public b withSecretKeySeed(byte[] bArr) {
            this.f36263d = y.cloneArray(bArr);
            return this;
        }
    }

    public v(b bVar) {
        super(true, bVar.f36260a.e());
        u uVar = bVar.f36260a;
        this.f36254c = uVar;
        if (uVar == null) {
            throw new NullPointerException("params == null");
        }
        int treeDigestSize = uVar.getTreeDigestSize();
        byte[] bArr = bVar.f36268i;
        if (bArr != null) {
            int height = uVar.getHeight();
            int iBigEndianToInt = org.bouncycastle.util.n.bigEndianToInt(bArr, 0);
            if (!y.isIndexValid(height, iBigEndianToInt)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f36255d = y.extractBytesAtOffset(bArr, 4, treeDigestSize);
            int i10 = 4 + treeDigestSize;
            this.f36256e = y.extractBytesAtOffset(bArr, i10, treeDigestSize);
            int i11 = i10 + treeDigestSize;
            this.f36257f = y.extractBytesAtOffset(bArr, i11, treeDigestSize);
            int i12 = i11 + treeDigestSize;
            this.f36258g = y.extractBytesAtOffset(bArr, i12, treeDigestSize);
            int i13 = i12 + treeDigestSize;
            try {
                BDS bds = (BDS) y.deserialize(y.extractBytesAtOffset(bArr, i13, bArr.length - i13), BDS.class);
                if (bds.getIndex() != iBigEndianToInt) {
                    throw new IllegalStateException("serialized BDS has wrong index");
                }
                this.f36259h = bds.withWOTSDigest(bVar.f36260a.getTreeDigestOID());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        byte[] bArr2 = bVar.f36263d;
        if (bArr2 == null) {
            this.f36255d = new byte[treeDigestSize];
        } else {
            if (bArr2.length != treeDigestSize) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f36255d = bArr2;
        }
        byte[] bArr3 = bVar.f36264e;
        if (bArr3 == null) {
            this.f36256e = new byte[treeDigestSize];
        } else {
            if (bArr3.length != treeDigestSize) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f36256e = bArr3;
        }
        byte[] bArr4 = bVar.f36265f;
        if (bArr4 == null) {
            this.f36257f = new byte[treeDigestSize];
        } else {
            if (bArr4.length != treeDigestSize) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f36257f = bArr4;
        }
        byte[] bArr5 = bVar.f36266g;
        if (bArr5 == null) {
            this.f36258g = new byte[treeDigestSize];
        } else {
            if (bArr5.length != treeDigestSize) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f36258g = bArr5;
        }
        BDS bds2 = bVar.f36267h;
        if (bds2 != null) {
            this.f36259h = bds2;
        } else if (bVar.f36261b >= (1 << uVar.getHeight()) - 2 || bArr4 == null || bArr2 == null) {
            bds2 = new BDS(uVar, (1 << uVar.getHeight()) - 1, bVar.f36261b);
            this.f36259h = bds2;
        } else {
            this.f36259h = new BDS(uVar, bArr4, bArr2, (g) new g.b().build(), bVar.f36261b);
        }
        if (bVar.f36262c >= 0 && bVar.f36262c != this.f36259h.getMaxIndex()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public v extractKeyShard(int i10) {
        v vVarBuild;
        if (i10 < 1) {
            throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
        }
        synchronized (this) {
            long j10 = i10;
            try {
                if (j10 > getUsagesRemaining()) {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
                vVarBuild = new b(this.f36254c).withSecretKeySeed(this.f36255d).withSecretKeyPRF(this.f36256e).withPublicSeed(this.f36257f).withRoot(this.f36258g).withIndex(getIndex()).withBDSState(this.f36259h.withMaxIndex((this.f36259h.getIndex() + i10) - 1, this.f36254c.getTreeDigestOID())).build();
                if (j10 == getUsagesRemaining()) {
                    this.f36259h = new BDS(this.f36254c, this.f36259h.getMaxIndex(), getIndex() + i10);
                } else {
                    g gVar = (g) new g.b().build();
                    for (int i11 = 0; i11 != i10; i11++) {
                        this.f36259h = this.f36259h.getNextState(this.f36257f, this.f36255d, gVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vVarBuild;
    }

    @Override // org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        byte[] byteArray;
        synchronized (this) {
            byteArray = toByteArray();
        }
        return byteArray;
    }

    public int getIndex() {
        return this.f36259h.getIndex();
    }

    public v getNextKey() {
        v vVarExtractKeyShard;
        synchronized (this) {
            vVarExtractKeyShard = extractKeyShard(1);
        }
        return vVarExtractKeyShard;
    }

    public u getParameters() {
        return this.f36254c;
    }

    public byte[] getPublicSeed() {
        return y.cloneArray(this.f36257f);
    }

    public byte[] getRoot() {
        return y.cloneArray(this.f36258g);
    }

    public byte[] getSecretKeyPRF() {
        return y.cloneArray(this.f36256e);
    }

    public byte[] getSecretKeySeed() {
        return y.cloneArray(this.f36255d);
    }

    public long getUsagesRemaining() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (this.f36259h.getMaxIndex() - getIndex()) + 1;
        }
        return maxIndex;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.x
    public byte[] toByteArray() {
        byte[] bArrConcatenate;
        synchronized (this) {
            try {
                int treeDigestSize = this.f36254c.getTreeDigestSize();
                byte[] bArr = new byte[treeDigestSize + 4 + treeDigestSize + treeDigestSize + treeDigestSize];
                org.bouncycastle.util.n.intToBigEndian(this.f36259h.getIndex(), bArr, 0);
                y.copyBytesAtOffset(bArr, this.f36255d, 4);
                int i10 = 4 + treeDigestSize;
                y.copyBytesAtOffset(bArr, this.f36256e, i10);
                int i11 = i10 + treeDigestSize;
                y.copyBytesAtOffset(bArr, this.f36257f, i11);
                y.copyBytesAtOffset(bArr, this.f36258g, i11 + treeDigestSize);
                try {
                    bArrConcatenate = org.bouncycastle.util.a.concatenate(bArr, y.serialize(this.f36259h));
                } catch (IOException e10) {
                    throw new RuntimeException("error serializing bds state: " + e10.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrConcatenate;
    }
}
