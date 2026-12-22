package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.pqc.crypto.xmss.d;
import org.bouncycastle.pqc.crypto.xmss.f;
import org.bouncycastle.pqc.crypto.xmss.m;

/* JADX INFO: loaded from: classes7.dex */
public abstract class s {
    public static XMSSNode a(h hVar, l lVar, f fVar) {
        double d10;
        if (lVar == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (fVar == null) {
            throw new NullPointerException("address == null");
        }
        int len = hVar.getParams().getLen();
        byte[][] byteArray = lVar.toByteArray();
        XMSSNode[] xMSSNodeArr = new XMSSNode[byteArray.length];
        for (int i10 = 0; i10 < byteArray.length; i10++) {
            xMSSNodeArr[i10] = new XMSSNode(0, byteArray[i10]);
        }
        m.a aVarWithKeyAndMask = ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withLTreeAddress(fVar.getLTreeAddress()).withTreeHeight(0).withTreeIndex(fVar.getTreeIndex()).withKeyAndMask(fVar.getKeyAndMask());
        while (true) {
            f fVar2 = (f) ((f.b) aVarWithKeyAndMask).build();
            if (len <= 1) {
                return xMSSNodeArr[0];
            }
            int i11 = 0;
            while (true) {
                d10 = len / 2;
                if (i11 >= ((int) Math.floor(d10))) {
                    break;
                }
                fVar2 = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar2.getLayerAddress())).withTreeAddress(fVar2.getTreeAddress())).withLTreeAddress(fVar2.getLTreeAddress()).withTreeHeight(fVar2.getTreeHeight()).withTreeIndex(i11).withKeyAndMask(fVar2.getKeyAndMask())).build();
                int i12 = i11 * 2;
                xMSSNodeArr[i11] = b(hVar, xMSSNodeArr[i12], xMSSNodeArr[i12 + 1], fVar2);
                i11++;
            }
            if (len % 2 == 1) {
                xMSSNodeArr[(int) Math.floor(d10)] = xMSSNodeArr[len - 1];
            }
            len = (int) Math.ceil(((double) len) / 2.0d);
            aVarWithKeyAndMask = ((f.b) ((f.b) new f.b().withLayerAddress(fVar2.getLayerAddress())).withTreeAddress(fVar2.getTreeAddress())).withLTreeAddress(fVar2.getLTreeAddress()).withTreeHeight(fVar2.getTreeHeight() + 1).withTreeIndex(fVar2.getTreeIndex()).withKeyAndMask(fVar2.getKeyAndMask());
        }
    }

    public static XMSSNode b(h hVar, XMSSNode xMSSNode, XMSSNode xMSSNode2, m mVar) {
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
        byte[] publicSeed = hVar.getPublicSeed();
        if (mVar instanceof f) {
            f fVar = (f) mVar;
            mVar = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withLTreeAddress(fVar.getLTreeAddress()).withTreeHeight(fVar.getTreeHeight()).withTreeIndex(fVar.getTreeIndex()).withKeyAndMask(0)).build();
        } else if (mVar instanceof d) {
            d dVar = (d) mVar;
            mVar = (d) ((d.b) ((d.b) ((d.b) new d.b().withLayerAddress(dVar.getLayerAddress())).withTreeAddress(dVar.getTreeAddress())).withTreeHeight(dVar.getTreeHeight()).withTreeIndex(dVar.getTreeIndex()).withKeyAndMask(0)).build();
        }
        byte[] bArrPRF = hVar.getKhf().PRF(publicSeed, mVar.toByteArray());
        if (mVar instanceof f) {
            f fVar2 = (f) mVar;
            mVar = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar2.getLayerAddress())).withTreeAddress(fVar2.getTreeAddress())).withLTreeAddress(fVar2.getLTreeAddress()).withTreeHeight(fVar2.getTreeHeight()).withTreeIndex(fVar2.getTreeIndex()).withKeyAndMask(1)).build();
        } else if (mVar instanceof d) {
            d dVar2 = (d) mVar;
            mVar = (d) ((d.b) ((d.b) ((d.b) new d.b().withLayerAddress(dVar2.getLayerAddress())).withTreeAddress(dVar2.getTreeAddress())).withTreeHeight(dVar2.getTreeHeight()).withTreeIndex(dVar2.getTreeIndex()).withKeyAndMask(1)).build();
        }
        byte[] bArrPRF2 = hVar.getKhf().PRF(publicSeed, mVar.toByteArray());
        if (mVar instanceof f) {
            f fVar3 = (f) mVar;
            mVar = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar3.getLayerAddress())).withTreeAddress(fVar3.getTreeAddress())).withLTreeAddress(fVar3.getLTreeAddress()).withTreeHeight(fVar3.getTreeHeight()).withTreeIndex(fVar3.getTreeIndex()).withKeyAndMask(2)).build();
        } else if (mVar instanceof d) {
            d dVar3 = (d) mVar;
            mVar = (d) ((d.b) ((d.b) ((d.b) new d.b().withLayerAddress(dVar3.getLayerAddress())).withTreeAddress(dVar3.getTreeAddress())).withTreeHeight(dVar3.getTreeHeight()).withTreeIndex(dVar3.getTreeIndex()).withKeyAndMask(2)).build();
        }
        byte[] bArrPRF3 = hVar.getKhf().PRF(publicSeed, mVar.toByteArray());
        int treeDigestSize = hVar.getParams().getTreeDigestSize();
        byte[] bArr = new byte[treeDigestSize * 2];
        for (int i10 = 0; i10 < treeDigestSize; i10++) {
            bArr[i10] = (byte) (xMSSNode.getValue()[i10] ^ bArrPRF2[i10]);
        }
        for (int i11 = 0; i11 < treeDigestSize; i11++) {
            bArr[i11 + treeDigestSize] = (byte) (xMSSNode2.getValue()[i11] ^ bArrPRF3[i11]);
        }
        return new XMSSNode(xMSSNode.getHeight(), hVar.getKhf().H(bArrPRF, bArr));
    }
}
