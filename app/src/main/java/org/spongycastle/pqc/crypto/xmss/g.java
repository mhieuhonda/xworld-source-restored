package org.spongycastle.pqc.crypto.xmss;

import java.util.ArrayList;
import java.util.List;
import org.spongycastle.pqc.crypto.xmss.f;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f37114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f37115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f37116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f37117d;

    public g(i iVar) {
        if (iVar == null) {
            throw new NullPointerException("params == null");
        }
        this.f37114a = iVar;
        int digestSize = iVar.getDigestSize();
        this.f37115b = new d(iVar.getDigest(), digestSize);
        this.f37116c = new byte[digestSize];
        this.f37117d = new byte[digestSize];
    }

    public final byte[] a(byte[] bArr, int i10, int i11, f fVar) {
        int digestSize = this.f37114a.getDigestSize();
        if (bArr == null) {
            throw new NullPointerException("startHash == null");
        }
        if (bArr.length != digestSize) {
            throw new IllegalArgumentException("startHash needs to be " + digestSize + "bytes");
        }
        if (fVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (fVar.toByteArray() == null) {
            throw new NullPointerException("otsHashAddress byte array == null");
        }
        int i12 = i10 + i11;
        if (i12 > this.f37114a.getWinternitzParameter() - 1) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i11 == 0) {
            return bArr;
        }
        byte[] bArrA = a(bArr, i10, i11 - 1, fVar);
        f fVar2 = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withOTSAddress(fVar.getOTSAddress()).withChainAddress(fVar.getChainAddress()).withHashAddress(i12 - 1).withKeyAndMask(0)).build();
        byte[] bArrPRF = this.f37115b.PRF(this.f37117d, fVar2.toByteArray());
        byte[] bArrPRF2 = this.f37115b.PRF(this.f37117d, ((f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar2.getLayerAddress())).withTreeAddress(fVar2.getTreeAddress())).withOTSAddress(fVar2.getOTSAddress()).withChainAddress(fVar2.getChainAddress()).withHashAddress(fVar2.getHashAddress()).withKeyAndMask(1)).build()).toByteArray());
        byte[] bArr2 = new byte[digestSize];
        for (int i13 = 0; i13 < digestSize; i13++) {
            bArr2[i13] = (byte) (bArrA[i13] ^ bArrPRF2[i13]);
        }
        return this.f37115b.F(bArrPRF, bArr2);
    }

    public final List b(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            throw new NullPointerException("msg == null");
        }
        if (i10 != 4 && i10 != 16) {
            throw new IllegalArgumentException("w needs to be 4 or 16");
        }
        int iLog2 = w.log2(i10);
        if (i11 > (bArr.length * 8) / iLog2) {
            throw new IllegalArgumentException("outLength too big");
        }
        ArrayList arrayList = new ArrayList();
        loop0: for (int i12 : bArr) {
            for (int i13 = 8 - iLog2; i13 >= 0; i13 -= iLog2) {
                arrayList.add(Integer.valueOf((i12 >> i13) & (i10 - 1)));
                if (arrayList.size() == i11) {
                    break loop0;
                }
            }
        }
        return arrayList;
    }

    public final byte[] c(int i10) {
        if (i10 < 0 || i10 >= this.f37114a.getLen()) {
            throw new IllegalArgumentException("index out of bounds");
        }
        return this.f37115b.PRF(this.f37116c, w.toBytesBigEndian(i10, 32));
    }

    public void d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("secretKeySeed == null");
        }
        if (bArr.length != this.f37114a.getDigestSize()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != this.f37114a.getDigestSize()) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.f37116c = bArr;
        this.f37117d = bArr2;
    }

    public d getKhf() {
        return this.f37115b;
    }

    public i getParams() {
        return this.f37114a;
    }

    public j getPrivateKey() {
        int len = this.f37114a.getLen();
        byte[][] bArr = new byte[len][];
        for (int i10 = 0; i10 < len; i10++) {
            bArr[i10] = c(i10);
        }
        return new j(this.f37114a, bArr);
    }

    public k getPublicKey(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        byte[][] bArr = new byte[this.f37114a.getLen()][];
        for (int i10 = 0; i10 < this.f37114a.getLen(); i10++) {
            fVar = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withOTSAddress(fVar.getOTSAddress()).withChainAddress(i10).withHashAddress(fVar.getHashAddress()).withKeyAndMask(fVar.getKeyAndMask())).build();
            bArr[i10] = a(c(i10), 0, this.f37114a.getWinternitzParameter() - 1, fVar);
        }
        return new k(this.f37114a, bArr);
    }

    public k getPublicKeyFromSignature(byte[] bArr, l lVar, f fVar) {
        if (bArr == null) {
            throw new NullPointerException("messageDigest == null");
        }
        if (bArr.length != this.f37114a.getDigestSize()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        }
        if (lVar == null) {
            throw new NullPointerException("signature == null");
        }
        if (fVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        List listB = b(bArr, this.f37114a.getWinternitzParameter(), this.f37114a.getLen1());
        int winternitzParameter = 0;
        for (int i10 = 0; i10 < this.f37114a.getLen1(); i10++) {
            winternitzParameter += (this.f37114a.getWinternitzParameter() - 1) - ((Integer) listB.get(i10)).intValue();
        }
        listB.addAll(b(w.toBytesBigEndian(winternitzParameter << (8 - ((this.f37114a.getLen2() * w.log2(this.f37114a.getWinternitzParameter())) % 8)), (int) Math.ceil(((double) (this.f37114a.getLen2() * w.log2(this.f37114a.getWinternitzParameter()))) / 8.0d)), this.f37114a.getWinternitzParameter(), this.f37114a.getLen2()));
        byte[][] bArr2 = new byte[this.f37114a.getLen()][];
        for (int i11 = 0; i11 < this.f37114a.getLen(); i11++) {
            fVar = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withOTSAddress(fVar.getOTSAddress()).withChainAddress(i11).withHashAddress(fVar.getHashAddress()).withKeyAndMask(fVar.getKeyAndMask())).build();
            bArr2[i11] = a(lVar.toByteArray()[i11], ((Integer) listB.get(i11)).intValue(), (this.f37114a.getWinternitzParameter() - 1) - ((Integer) listB.get(i11)).intValue(), fVar);
        }
        return new k(this.f37114a, bArr2);
    }

    public byte[] getPublicSeed() {
        return w.cloneArray(this.f37117d);
    }

    public byte[] getSecretKeySeed() {
        return w.cloneArray(getSecretKeySeed());
    }

    public byte[] getWOTSPlusSecretKey(byte[] bArr, f fVar) {
        return this.f37115b.PRF(bArr, ((f) ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withOTSAddress(fVar.getOTSAddress()).build()).toByteArray());
    }

    public l sign(byte[] bArr, f fVar) {
        if (bArr == null) {
            throw new NullPointerException("messageDigest == null");
        }
        if (bArr.length != this.f37114a.getDigestSize()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        }
        if (fVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        List listB = b(bArr, this.f37114a.getWinternitzParameter(), this.f37114a.getLen1());
        int winternitzParameter = 0;
        for (int i10 = 0; i10 < this.f37114a.getLen1(); i10++) {
            winternitzParameter += (this.f37114a.getWinternitzParameter() - 1) - ((Integer) listB.get(i10)).intValue();
        }
        listB.addAll(b(w.toBytesBigEndian(winternitzParameter << (8 - ((this.f37114a.getLen2() * w.log2(this.f37114a.getWinternitzParameter())) % 8)), (int) Math.ceil(((double) (this.f37114a.getLen2() * w.log2(this.f37114a.getWinternitzParameter()))) / 8.0d)), this.f37114a.getWinternitzParameter(), this.f37114a.getLen2()));
        byte[][] bArr2 = new byte[this.f37114a.getLen()][];
        for (int i11 = 0; i11 < this.f37114a.getLen(); i11++) {
            fVar = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withOTSAddress(fVar.getOTSAddress()).withChainAddress(i11).withHashAddress(fVar.getHashAddress()).withKeyAndMask(fVar.getKeyAndMask())).build();
            bArr2[i11] = a(c(i11), 0, ((Integer) listB.get(i11)).intValue(), fVar);
        }
        return new l(this.f37114a, bArr2);
    }

    public boolean verifySignature(byte[] bArr, l lVar, f fVar) {
        if (bArr == null) {
            throw new NullPointerException("messageDigest == null");
        }
        if (bArr.length != this.f37114a.getDigestSize()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        }
        if (lVar == null) {
            throw new NullPointerException("signature == null");
        }
        if (fVar != null) {
            return w.areEqual(getPublicKeyFromSignature(bArr, lVar, fVar).toByteArray(), getPublicKey(fVar).toByteArray());
        }
        throw new NullPointerException("otsHashAddress == null");
    }
}
