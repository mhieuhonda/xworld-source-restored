package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.Stack;
import org.bouncycastle.pqc.crypto.xmss.d;
import org.bouncycastle.pqc.crypto.xmss.f;
import org.bouncycastle.pqc.crypto.xmss.g;

/* JADX INFO: loaded from: classes7.dex */
class BDSTreeHash implements Serializable, Cloneable {
    private static final long serialVersionUID = 1;
    private int height;
    private final int initialHeight;
    private int nextIndex;
    private XMSSNode tailNode;
    private boolean initialized = false;
    private boolean finished = false;

    public BDSTreeHash(int i10) {
        this.initialHeight = i10;
    }

    public int getHeight() {
        if (!this.initialized || this.finished) {
            return Integer.MAX_VALUE;
        }
        return this.height;
    }

    public int getIndexLeaf() {
        return this.nextIndex;
    }

    public XMSSNode getTailNode() {
        return this.tailNode;
    }

    public void initialize(int i10) {
        this.tailNode = null;
        this.height = this.initialHeight;
        this.nextIndex = i10;
        this.initialized = true;
        this.finished = false;
    }

    public boolean isFinished() {
        return this.finished;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public void setNode(XMSSNode xMSSNode) {
        this.tailNode = xMSSNode;
        int height = xMSSNode.getHeight();
        this.height = height;
        if (height == this.initialHeight) {
            this.finished = true;
        }
    }

    public void update(Stack<XMSSNode> stack, h hVar, byte[] bArr, byte[] bArr2, g gVar) {
        if (gVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.finished || !this.initialized) {
            throw new IllegalStateException("finished or not initialized");
        }
        g gVar2 = (g) ((g.b) ((g.b) ((g.b) new g.b().withLayerAddress(gVar.getLayerAddress())).withTreeAddress(gVar.getTreeAddress())).withOTSAddress(this.nextIndex).withChainAddress(gVar.getChainAddress()).withHashAddress(gVar.getHashAddress()).withKeyAndMask(gVar.getKeyAndMask())).build();
        f fVar = (f) ((f.b) ((f.b) new f.b().withLayerAddress(gVar2.getLayerAddress())).withTreeAddress(gVar2.getTreeAddress())).withLTreeAddress(this.nextIndex).build();
        d dVar = (d) ((d.b) ((d.b) new d.b().withLayerAddress(gVar2.getLayerAddress())).withTreeAddress(gVar2.getTreeAddress())).withTreeIndex(this.nextIndex).build();
        hVar.d(hVar.getWOTSPlusSecretKey(bArr2, gVar2), bArr);
        XMSSNode xMSSNodeA = s.a(hVar, hVar.c(gVar2), fVar);
        while (!stack.isEmpty() && stack.peek().getHeight() == xMSSNodeA.getHeight() && stack.peek().getHeight() != this.initialHeight) {
            d dVar2 = (d) ((d.b) ((d.b) ((d.b) new d.b().withLayerAddress(dVar.getLayerAddress())).withTreeAddress(dVar.getTreeAddress())).withTreeHeight(dVar.getTreeHeight()).withTreeIndex((dVar.getTreeIndex() - 1) / 2).withKeyAndMask(dVar.getKeyAndMask())).build();
            XMSSNode xMSSNodeB = s.b(hVar, stack.pop(), xMSSNodeA, dVar2);
            XMSSNode xMSSNode = new XMSSNode(xMSSNodeB.getHeight() + 1, xMSSNodeB.getValue());
            dVar = (d) ((d.b) ((d.b) ((d.b) new d.b().withLayerAddress(dVar2.getLayerAddress())).withTreeAddress(dVar2.getTreeAddress())).withTreeHeight(dVar2.getTreeHeight() + 1).withTreeIndex(dVar2.getTreeIndex()).withKeyAndMask(dVar2.getKeyAndMask())).build();
            xMSSNodeA = xMSSNode;
        }
        XMSSNode xMSSNode2 = this.tailNode;
        if (xMSSNode2 == null) {
            this.tailNode = xMSSNodeA;
        } else if (xMSSNode2.getHeight() == xMSSNodeA.getHeight()) {
            d dVar3 = (d) ((d.b) ((d.b) ((d.b) new d.b().withLayerAddress(dVar.getLayerAddress())).withTreeAddress(dVar.getTreeAddress())).withTreeHeight(dVar.getTreeHeight()).withTreeIndex((dVar.getTreeIndex() - 1) / 2).withKeyAndMask(dVar.getKeyAndMask())).build();
            xMSSNodeA = new XMSSNode(this.tailNode.getHeight() + 1, s.b(hVar, this.tailNode, xMSSNodeA, dVar3).getValue());
            this.tailNode = xMSSNodeA;
        } else {
            stack.push(xMSSNodeA);
        }
        if (this.tailNode.getHeight() == this.initialHeight) {
            this.finished = true;
        } else {
            this.height = xMSSNodeA.getHeight();
            this.nextIndex++;
        }
    }

    public BDSTreeHash clone() {
        BDSTreeHash bDSTreeHash = new BDSTreeHash(this.initialHeight);
        bDSTreeHash.tailNode = this.tailNode;
        bDSTreeHash.height = this.height;
        bDSTreeHash.nextIndex = this.nextIndex;
        bDSTreeHash.initialized = this.initialized;
        bDSTreeHash.finished = this.finished;
        return bDSTreeHash;
    }
}
