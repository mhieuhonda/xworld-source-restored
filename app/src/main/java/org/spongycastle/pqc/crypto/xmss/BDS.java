package org.spongycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import org.spongycastle.pqc.crypto.xmss.c;
import org.spongycastle.pqc.crypto.xmss.e;
import org.spongycastle.pqc.crypto.xmss.f;

/* JADX INFO: loaded from: classes7.dex */
public final class BDS implements Serializable {
    private static final long serialVersionUID = 1;
    private List<XMSSNode> authenticationPath;
    private int index;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f37088k;
    private Map<Integer, XMSSNode> keep;
    private Map<Integer, LinkedList<XMSSNode>> retain;
    private XMSSNode root;
    private Stack<XMSSNode> stack;
    private final List<BDSTreeHash> treeHashInstances;
    private final int treeHeight;
    private boolean used;
    private transient g wotsPlus;

    public BDS(s sVar, int i10) {
        this(sVar.c(), sVar.getHeight(), sVar.b());
        this.index = i10;
        this.used = true;
    }

    private BDSTreeHash getBDSTreeHashInstanceForUpdate() {
        BDSTreeHash bDSTreeHash = null;
        for (BDSTreeHash bDSTreeHash2 : this.treeHashInstances) {
            if (!bDSTreeHash2.isFinished() && bDSTreeHash2.isInitialized() && (bDSTreeHash == null || bDSTreeHash2.getHeight() < bDSTreeHash.getHeight() || (bDSTreeHash2.getHeight() == bDSTreeHash.getHeight() && bDSTreeHash2.getIndexLeaf() < bDSTreeHash.getIndexLeaf()))) {
                bDSTreeHash = bDSTreeHash2;
            }
        }
        return bDSTreeHash;
    }

    private void initialize(byte[] bArr, byte[] bArr2, f fVar) {
        if (fVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        e eVar = (e) ((e.b) ((e.b) new e.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).build();
        c cVar = (c) ((c.b) ((c.b) new c.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).build();
        for (int i10 = 0; i10 < (1 << this.treeHeight); i10++) {
            fVar = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withOTSAddress(i10).withChainAddress(fVar.getChainAddress()).withHashAddress(fVar.getHashAddress()).withKeyAndMask(fVar.getKeyAndMask())).build();
            g gVar = this.wotsPlus;
            gVar.d(gVar.getWOTSPlusSecretKey(bArr2, fVar), bArr);
            k publicKey = this.wotsPlus.getPublicKey(fVar);
            eVar = (e) ((e.b) ((e.b) ((e.b) new e.b().withLayerAddress(eVar.getLayerAddress())).withTreeAddress(eVar.getTreeAddress())).withLTreeAddress(i10).withTreeHeight(eVar.getTreeHeight()).withTreeIndex(eVar.getTreeIndex()).withKeyAndMask(eVar.getKeyAndMask())).build();
            XMSSNode xMSSNodeA = q.a(this.wotsPlus, publicKey, eVar);
            cVar = (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar.getLayerAddress())).withTreeAddress(cVar.getTreeAddress())).withTreeIndex(i10).withKeyAndMask(cVar.getKeyAndMask())).build();
            while (!this.stack.isEmpty() && this.stack.peek().getHeight() == xMSSNodeA.getHeight()) {
                int iFloor = (int) Math.floor(i10 / (1 << xMSSNodeA.getHeight()));
                if (iFloor == 1) {
                    this.authenticationPath.add(xMSSNodeA.clone());
                }
                if (iFloor == 3 && xMSSNodeA.getHeight() < this.treeHeight - this.f37088k) {
                    this.treeHashInstances.get(xMSSNodeA.getHeight()).setNode(xMSSNodeA.clone());
                }
                if (iFloor >= 3 && (iFloor & 1) == 1 && xMSSNodeA.getHeight() >= this.treeHeight - this.f37088k && xMSSNodeA.getHeight() <= this.treeHeight - 2) {
                    if (this.retain.get(Integer.valueOf(xMSSNodeA.getHeight())) == null) {
                        LinkedList<XMSSNode> linkedList = new LinkedList<>();
                        linkedList.add(xMSSNodeA.clone());
                        this.retain.put(Integer.valueOf(xMSSNodeA.getHeight()), linkedList);
                    } else {
                        this.retain.get(Integer.valueOf(xMSSNodeA.getHeight())).add(xMSSNodeA.clone());
                    }
                }
                c cVar2 = (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar.getLayerAddress())).withTreeAddress(cVar.getTreeAddress())).withTreeHeight(cVar.getTreeHeight()).withTreeIndex((cVar.getTreeIndex() - 1) / 2).withKeyAndMask(cVar.getKeyAndMask())).build();
                XMSSNode xMSSNodeB = q.b(this.wotsPlus, this.stack.pop(), xMSSNodeA, cVar2);
                XMSSNode xMSSNode = new XMSSNode(xMSSNodeB.getHeight() + 1, xMSSNodeB.getValue());
                cVar = (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar2.getLayerAddress())).withTreeAddress(cVar2.getTreeAddress())).withTreeHeight(cVar2.getTreeHeight() + 1).withTreeIndex(cVar2.getTreeIndex()).withKeyAndMask(cVar2.getKeyAndMask())).build();
                xMSSNodeA = xMSSNode;
            }
            this.stack.push(xMSSNodeA);
        }
        this.root = this.stack.pop();
    }

    private void nextAuthenticationPath(byte[] bArr, byte[] bArr2, f fVar) {
        byte[] bArr3;
        byte[] bArr4;
        if (fVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.used) {
            throw new IllegalStateException("index already used");
        }
        if (this.index > (1 << this.treeHeight) - 2) {
            throw new IllegalStateException("index out of bounds");
        }
        e eVar = (e) ((e.b) ((e.b) new e.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).build();
        c cVar = (c) ((c.b) ((c.b) new c.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).build();
        int iCalculateTau = w.calculateTau(this.index, this.treeHeight);
        if (((this.index >> (iCalculateTau + 1)) & 1) == 0 && iCalculateTau < this.treeHeight - 1) {
            this.keep.put(Integer.valueOf(iCalculateTau), this.authenticationPath.get(iCalculateTau).clone());
        }
        int i10 = 0;
        if (iCalculateTau == 0) {
            fVar = (f) ((f.b) ((f.b) ((f.b) new f.b().withLayerAddress(fVar.getLayerAddress())).withTreeAddress(fVar.getTreeAddress())).withOTSAddress(this.index).withChainAddress(fVar.getChainAddress()).withHashAddress(fVar.getHashAddress()).withKeyAndMask(fVar.getKeyAndMask())).build();
            g gVar = this.wotsPlus;
            gVar.d(gVar.getWOTSPlusSecretKey(bArr2, fVar), bArr);
            this.authenticationPath.set(0, q.a(this.wotsPlus, this.wotsPlus.getPublicKey(fVar), (e) ((e.b) ((e.b) ((e.b) new e.b().withLayerAddress(eVar.getLayerAddress())).withTreeAddress(eVar.getTreeAddress())).withLTreeAddress(this.index).withTreeHeight(eVar.getTreeHeight()).withTreeIndex(eVar.getTreeIndex()).withKeyAndMask(eVar.getKeyAndMask())).build()));
        } else {
            int i11 = iCalculateTau - 1;
            XMSSNode xMSSNodeB = q.b(this.wotsPlus, this.authenticationPath.get(i11), this.keep.get(Integer.valueOf(i11)), (c) ((c.b) ((c.b) ((c.b) new c.b().withLayerAddress(cVar.getLayerAddress())).withTreeAddress(cVar.getTreeAddress())).withTreeHeight(i11).withTreeIndex(this.index >> iCalculateTau).withKeyAndMask(cVar.getKeyAndMask())).build());
            this.authenticationPath.set(iCalculateTau, new XMSSNode(xMSSNodeB.getHeight() + 1, xMSSNodeB.getValue()));
            this.keep.remove(Integer.valueOf(i11));
            for (int i12 = 0; i12 < iCalculateTau; i12++) {
                if (i12 < this.treeHeight - this.f37088k) {
                    this.authenticationPath.set(i12, this.treeHashInstances.get(i12).getTailNode());
                } else {
                    this.authenticationPath.set(i12, this.retain.get(Integer.valueOf(i12)).removeFirst());
                }
            }
            int iMin = Math.min(iCalculateTau, this.treeHeight - this.f37088k);
            for (int i13 = 0; i13 < iMin; i13++) {
                int i14 = this.index + 1 + ((1 << i13) * 3);
                if (i14 < (1 << this.treeHeight)) {
                    this.treeHashInstances.get(i13).initialize(i14);
                }
            }
        }
        f fVar2 = fVar;
        while (i10 < ((this.treeHeight - this.f37088k) >> 1)) {
            BDSTreeHash bDSTreeHashInstanceForUpdate = getBDSTreeHashInstanceForUpdate();
            if (bDSTreeHashInstanceForUpdate != null) {
                bArr3 = bArr;
                bArr4 = bArr2;
                bDSTreeHashInstanceForUpdate.update(this.stack, this.wotsPlus, bArr3, bArr4, fVar2);
            } else {
                bArr3 = bArr;
                bArr4 = bArr2;
            }
            i10++;
            bArr = bArr3;
            bArr2 = bArr4;
        }
        this.index++;
    }

    public List<XMSSNode> getAuthenticationPath() {
        ArrayList arrayList = new ArrayList();
        Iterator<XMSSNode> it = this.authenticationPath.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().clone());
        }
        return arrayList;
    }

    public int getIndex() {
        return this.index;
    }

    public BDS getNextState(byte[] bArr, byte[] bArr2, f fVar) {
        return new BDS(this, bArr, bArr2, fVar);
    }

    public XMSSNode getRoot() {
        return this.root.clone();
    }

    public int getTreeHeight() {
        return this.treeHeight;
    }

    public boolean isUsed() {
        return this.used;
    }

    public void setXMSS(s sVar) {
        if (this.treeHeight != sVar.getHeight()) {
            throw new IllegalStateException("wrong height");
        }
        this.wotsPlus = sVar.c();
    }

    public void validate() {
        if (this.authenticationPath == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.retain == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.stack == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.treeHashInstances == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (this.keep == null) {
            throw new IllegalStateException("keep == null");
        }
        if (!w.isIndexValid(this.treeHeight, this.index)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    public BDS(s sVar, byte[] bArr, byte[] bArr2, f fVar) {
        this(sVar.c(), sVar.getHeight(), sVar.b());
        initialize(bArr, bArr2, fVar);
    }

    public BDS(s sVar, byte[] bArr, byte[] bArr2, f fVar, int i10) {
        this(sVar.c(), sVar.getHeight(), sVar.b());
        initialize(bArr, bArr2, fVar);
        while (this.index < i10) {
            nextAuthenticationPath(bArr, bArr2, fVar);
            this.used = false;
        }
    }

    private BDS(g gVar, int i10, int i11) {
        this.wotsPlus = gVar;
        this.treeHeight = i10;
        this.f37088k = i11;
        if (i11 <= i10 && i11 >= 2) {
            int i12 = i10 - i11;
            if (i12 % 2 == 0) {
                this.authenticationPath = new ArrayList();
                this.retain = new TreeMap();
                this.stack = new Stack<>();
                this.treeHashInstances = new ArrayList();
                for (int i13 = 0; i13 < i12; i13++) {
                    this.treeHashInstances.add(new BDSTreeHash(i13));
                }
                this.keep = new TreeMap();
                this.index = 0;
                this.used = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    private BDS(BDS bds, byte[] bArr, byte[] bArr2, f fVar) {
        this.wotsPlus = bds.wotsPlus;
        this.treeHeight = bds.treeHeight;
        this.f37088k = bds.f37088k;
        this.root = bds.root;
        this.authenticationPath = new ArrayList(bds.authenticationPath);
        this.retain = bds.retain;
        this.stack = (Stack) bds.stack.clone();
        this.treeHashInstances = bds.treeHashInstances;
        this.keep = new TreeMap(bds.keep);
        this.index = bds.index;
        nextAuthenticationPath(bArr, bArr2, fVar);
        bds.used = true;
    }
}
