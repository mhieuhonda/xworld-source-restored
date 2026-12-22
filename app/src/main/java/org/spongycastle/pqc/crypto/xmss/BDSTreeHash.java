package org.spongycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.Stack;
import org.spongycastle.pqc.crypto.xmss.c;
import org.spongycastle.pqc.crypto.xmss.e;
import org.spongycastle.pqc.crypto.xmss.f;

/* JADX INFO: loaded from: classes7.dex */
class BDSTreeHash implements Serializable {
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
        return this.tailNode.clone();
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

    public void update(Stack<XMSSNode> stack, g gVar, byte[] bArr, byte[] bArr2, f fVar) {
        if (fVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.finished || !this.initialized) {
            throw new IllegalStateException("finished or not initialized");
        }
        f fVar2 = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withOTSAddress(this.nextIndex).withChainAddress(fVar.getChainAddress()).withHashAddress(fVar.getHashAddress()).withKeyAndMask(fVar.getKeyAndMask())).build();
        e eVar = (e) ((e.b) ((e.b) new e.b().withLayerAddress(fVar2.getLayerAddress())).withTreeAddress(fVar2.getTreeAddress())).withLTreeAddress(this.nextIndex).build();
        c cVar = (c) ((c.b) ((c.b) new c.b().withLayerAddress(fVar2.getLayerAddress())).withTreeAddress(fVar2.getTreeAddress())).withTreeIndex(this.nextIndex).build();
        gVar.d(gVar.getWOTSPlusSecretKey(bArr2, fVar2), bArr);
        XMSSNode xMSSNodeA = q.a(gVar, gVar.getPublicKey(fVar2), eVar);
        while (!stack.isEmpty() && stack.peek().getHeight() == xMSSNodeA.getHeight() && stack.peek().getHeight() != this.initialHeight) {
            c cVar2 = (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar.getLayerAddress())).withTreeAddress(cVar.getTreeAddress())).withTreeHeight(cVar.getTreeHeight()).withTreeIndex((cVar.getTreeIndex() - 1) / 2).withKeyAndMask(cVar.getKeyAndMask())).build();
            XMSSNode xMSSNodeB = q.b(gVar, stack.pop(), xMSSNodeA, cVar2);
            XMSSNode xMSSNode = new XMSSNode(xMSSNodeB.getHeight() + 1, xMSSNodeB.getValue());
            cVar = (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar2.getLayerAddress())).withTreeAddress(cVar2.getTreeAddress())).withTreeHeight(cVar2.getTreeHeight() + 1).withTreeIndex(cVar2.getTreeIndex()).withKeyAndMask(cVar2.getKeyAndMask())).build();
            xMSSNodeA = xMSSNode;
        }
        XMSSNode xMSSNode2 = this.tailNode;
        if (xMSSNode2 == null) {
            this.tailNode = xMSSNodeA;
        } else if (xMSSNode2.getHeight() == xMSSNodeA.getHeight()) {
            c cVar3 = (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar.getLayerAddress())).withTreeAddress(cVar.getTreeAddress())).withTreeHeight(cVar.getTreeHeight()).withTreeIndex((cVar.getTreeIndex() - 1) / 2).withKeyAndMask(cVar.getKeyAndMask())).build();
            xMSSNodeA = new XMSSNode(this.tailNode.getHeight() + 1, q.b(gVar, this.tailNode, xMSSNodeA, cVar3).getValue());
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
}
