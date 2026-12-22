package org.spongycastle.pqc.crypto.xmss;

import org.spongycastle.pqc.crypto.xmss.c;
import org.spongycastle.pqc.crypto.xmss.e;

/* JADX INFO: loaded from: classes7.dex */
public abstract class q {
    public static XMSSNode a(g gVar, k kVar, e eVar) {
        double d10;
        if (kVar == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (eVar == null) {
            throw new NullPointerException("address == null");
        }
        int len = gVar.getParams().getLen();
        byte[][] byteArray = kVar.toByteArray();
        XMSSNode[] xMSSNodeArr = new XMSSNode[byteArray.length];
        for (int i10 = 0; i10 < byteArray.length; i10++) {
            xMSSNodeArr[i10] = new XMSSNode(0, byteArray[i10]);
        }
        m mVarBuild = ((e.b) ((e.b) ((e.b) new e.b().withLayerAddress(eVar.getLayerAddress())).withTreeAddress(eVar.getTreeAddress())).withLTreeAddress(eVar.getLTreeAddress()).withTreeHeight(0).withTreeIndex(eVar.getTreeIndex()).withKeyAndMask(eVar.getKeyAndMask())).build();
        while (true) {
            e eVar2 = (e) mVarBuild;
            if (len <= 1) {
                return xMSSNodeArr[0];
            }
            int i11 = 0;
            while (true) {
                d10 = len / 2;
                if (i11 >= ((int) Math.floor(d10))) {
                    break;
                }
                eVar2 = (e) ((e.b) ((e.b) ((e.b) new e.b().withLayerAddress(eVar2.getLayerAddress())).withTreeAddress(eVar2.getTreeAddress())).withLTreeAddress(eVar2.getLTreeAddress()).withTreeHeight(eVar2.getTreeHeight()).withTreeIndex(i11).withKeyAndMask(eVar2.getKeyAndMask())).build();
                int i12 = i11 * 2;
                xMSSNodeArr[i11] = b(gVar, xMSSNodeArr[i12], xMSSNodeArr[i12 + 1], eVar2);
                i11++;
            }
            if (len % 2 == 1) {
                xMSSNodeArr[(int) Math.floor(d10)] = xMSSNodeArr[len - 1];
            }
            len = (int) Math.ceil(((double) len) / 2.0d);
            mVarBuild = ((e.b) ((e.b) ((e.b) new e.b().withLayerAddress(eVar2.getLayerAddress())).withTreeAddress(eVar2.getTreeAddress())).withLTreeAddress(eVar2.getLTreeAddress()).withTreeHeight(eVar2.getTreeHeight() + 1).withTreeIndex(eVar2.getTreeIndex()).withKeyAndMask(eVar2.getKeyAndMask())).build();
        }
    }

    public static XMSSNode b(g gVar, XMSSNode xMSSNode, XMSSNode xMSSNode2, m mVar) {
        if (xMSSNode == null) {
            throw new NullPointerException("left == null");
        }
        if (xMSSNode2 == null) {
            throw new NullPointerException("right == null");
        }
        if (xMSSNode.getHeight() != xMSSNode2.getHeight()) {
            throw new IllegalStateException("height of both nodes must be equal");
        }
        if (mVar == null) {
            throw new NullPointerException("address == null");
        }
        byte[] publicSeed = gVar.getPublicSeed();
        if (mVar instanceof e) {
            e eVar = (e) mVar;
            mVar = (e) ((e.b) ((e.b) ((e.b) new e.b().withLayerAddress(eVar.getLayerAddress())).withTreeAddress(eVar.getTreeAddress())).withLTreeAddress(eVar.getLTreeAddress()).withTreeHeight(eVar.getTreeHeight()).withTreeIndex(eVar.getTreeIndex()).withKeyAndMask(0)).build();
        } else if (mVar instanceof c) {
            c cVar = (c) mVar;
            mVar = (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar.getLayerAddress())).withTreeAddress(cVar.getTreeAddress())).withTreeHeight(cVar.getTreeHeight()).withTreeIndex(cVar.getTreeIndex()).withKeyAndMask(0)).build();
        }
        byte[] bArrPRF = gVar.getKhf().PRF(publicSeed, mVar.toByteArray());
        if (mVar instanceof e) {
            e eVar2 = (e) mVar;
            mVar = (e) ((e.b) ((e.b) ((e.b) new e.b().withLayerAddress(eVar2.getLayerAddress())).withTreeAddress(eVar2.getTreeAddress())).withLTreeAddress(eVar2.getLTreeAddress()).withTreeHeight(eVar2.getTreeHeight()).withTreeIndex(eVar2.getTreeIndex()).withKeyAndMask(1)).build();
        } else if (mVar instanceof c) {
            c cVar2 = (c) mVar;
            mVar = (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar2.getLayerAddress())).withTreeAddress(cVar2.getTreeAddress())).withTreeHeight(cVar2.getTreeHeight()).withTreeIndex(cVar2.getTreeIndex()).withKeyAndMask(1)).build();
        }
        byte[] bArrPRF2 = gVar.getKhf().PRF(publicSeed, mVar.toByteArray());
        if (mVar instanceof e) {
            e eVar3 = (e) mVar;
            mVar = (e) ((e.b) ((e.b) ((e.b) new e.b().withLayerAddress(eVar3.getLayerAddress())).withTreeAddress(eVar3.getTreeAddress())).withLTreeAddress(eVar3.getLTreeAddress()).withTreeHeight(eVar3.getTreeHeight()).withTreeIndex(eVar3.getTreeIndex()).withKeyAndMask(2)).build();
        } else if (mVar instanceof c) {
            c cVar3 = (c) mVar;
            mVar = (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar3.getLayerAddress())).withTreeAddress(cVar3.getTreeAddress())).withTreeHeight(cVar3.getTreeHeight()).withTreeIndex(cVar3.getTreeIndex()).withKeyAndMask(2)).build();
        }
        byte[] bArrPRF3 = gVar.getKhf().PRF(publicSeed, mVar.toByteArray());
        int digestSize = gVar.getParams().getDigestSize();
        byte[] bArr = new byte[digestSize * 2];
        for (int i10 = 0; i10 < digestSize; i10++) {
            bArr[i10] = (byte) (xMSSNode.getValue()[i10] ^ bArrPRF2[i10]);
        }
        for (int i11 = 0; i11 < digestSize; i11++) {
            bArr[i11 + digestSize] = (byte) (xMSSNode2.getValue()[i11] ^ bArrPRF3[i11]);
        }
        return new XMSSNode(xMSSNode.getHeight(), gVar.getKhf().H(bArrPRF, bArr));
    }
}
