package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.g;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f36188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f36189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f36190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f36191d;

    public h(j jVar) {
        if (jVar == null) {
            throw new NullPointerException("params == null");
        }
        this.f36188a = jVar;
        int treeDigestSize = jVar.getTreeDigestSize();
        this.f36189b = new e(jVar.getTreeDigest(), treeDigestSize);
        this.f36190c = new byte[treeDigestSize];
        this.f36191d = new byte[treeDigestSize];
    }

    public final byte[] a(byte[] bArr, int i10, int i11, g gVar) {
        int treeDigestSize = this.f36188a.getTreeDigestSize();
        if (bArr == null) {
            throw new NullPointerException("startHash == null");
        }
        if (bArr.length != treeDigestSize) {
            throw new IllegalArgumentException("startHash needs to be " + treeDigestSize + "bytes");
        }
        if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (gVar.toByteArray() == null) {
            throw new NullPointerException("otsHashAddress byte array == null");
        }
        int i12 = i10 + i11;
        if (i12 > this.f36188a.getWinternitzParameter() - 1) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i11 == 0) {
            return bArr;
        }
        byte[] bArrA = a(bArr, i10, i11 - 1, gVar);
        g gVar2 = (g) ((g.b) ((g.b) ((g.b) new g.b().withLayerAddress(gVar.getLayerAddress())).withTreeAddress(gVar.getTreeAddress())).withOTSAddress(gVar.getOTSAddress()).withChainAddress(gVar.getChainAddress()).withHashAddress(i12 - 1).withKeyAndMask(0)).build();
        byte[] bArrPRF = this.f36189b.PRF(this.f36191d, gVar2.toByteArray());
        byte[] bArrPRF2 = this.f36189b.PRF(this.f36191d, ((g) ((g.b) ((g.b) ((g.b) new g.b().withLayerAddress(gVar2.getLayerAddress())).withTreeAddress(gVar2.getTreeAddress())).withOTSAddress(gVar2.getOTSAddress()).withChainAddress(gVar2.getChainAddress()).withHashAddress(gVar2.getHashAddress()).withKeyAndMask(1)).build()).toByteArray());
        byte[] bArr2 = new byte[treeDigestSize];
        for (int i13 = 0; i13 < treeDigestSize; i13++) {
            bArr2[i13] = (byte) (bArrA[i13] ^ bArrPRF2[i13]);
        }
        return this.f36189b.F(bArrPRF, bArr2);
    }

    public final byte[] b(int i10) {
        if (i10 < 0 || i10 >= this.f36188a.getLen()) {
            throw new IllegalArgumentException("index out of bounds");
        }
        return this.f36189b.PRF(this.f36190c, y.toBytesBigEndian(i10, 32));
    }

    public l c(g gVar) {
        if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        byte[][] bArr = new byte[this.f36188a.getLen()][];
        for (int i10 = 0; i10 < this.f36188a.getLen(); i10++) {
            gVar = (g) ((g.b) ((g.b) ((g.b) new g.b().withLayerAddress(gVar.getLayerAddress())).withTreeAddress(gVar.getTreeAddress())).withOTSAddress(gVar.getOTSAddress()).withChainAddress(i10).withHashAddress(gVar.getHashAddress()).withKeyAndMask(gVar.getKeyAndMask())).build();
            bArr[i10] = a(b(i10), 0, this.f36188a.getWinternitzParameter() - 1, gVar);
        }
        return new l(this.f36188a, bArr);
    }

    public void d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("secretKeySeed == null");
        }
        if (bArr.length != this.f36188a.getTreeDigestSize()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != this.f36188a.getTreeDigestSize()) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.f36190c = bArr;
        this.f36191d = bArr2;
    }

    public e getKhf() {
        return this.f36189b;
    }

    public j getParams() {
        return this.f36188a;
    }

    public k getPrivateKey() {
        int len = this.f36188a.getLen();
        byte[][] bArr = new byte[len][];
        for (int i10 = 0; i10 < len; i10++) {
            bArr[i10] = b(i10);
        }
        return new k(this.f36188a, bArr);
    }

    public byte[] getPublicSeed() {
        return org.bouncycastle.util.a.clone(this.f36191d);
    }

    public byte[] getSecretKeySeed() {
        return org.bouncycastle.util.a.clone(this.f36190c);
    }

    public byte[] getWOTSPlusSecretKey(byte[] bArr, g gVar) {
        return this.f36189b.PRF(bArr, ((g) ((g.b) ((g.b) new g.b().withLayerAddress(gVar.getLayerAddress())).withTreeAddress(gVar.getTreeAddress())).withOTSAddress(gVar.getOTSAddress()).build()).toByteArray());
    }
}
