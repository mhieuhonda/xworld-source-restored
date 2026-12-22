package org.spongycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.spongycastle.pqc.crypto.xmss.f;

/* JADX INFO: loaded from: classes7.dex */
public class BDSStateMap implements Serializable {
    private final Map<Integer, BDS> bdsState = new TreeMap();

    public BDSStateMap() {
    }

    private void updateState(n nVar, long j10, byte[] bArr, byte[] bArr2) {
        s xMSSParameters = nVar.getXMSSParameters();
        int height = xMSSParameters.getHeight();
        long treeIndex = w.getTreeIndex(j10, height);
        int leafIndex = w.getLeafIndex(j10, height);
        f fVar = (f) ((f.b) new f.b().withTreeAddress(treeIndex)).withOTSAddress(leafIndex).build();
        int i10 = (1 << height) - 1;
        if (leafIndex < i10) {
            if (get(0) == null || leafIndex == 0) {
                put(0, new BDS(xMSSParameters, bArr, bArr2, fVar));
            }
            update(0, bArr, bArr2, fVar);
        }
        for (int i11 = 1; i11 < nVar.getLayers(); i11++) {
            int leafIndex2 = w.getLeafIndex(treeIndex, height);
            treeIndex = w.getTreeIndex(treeIndex, height);
            f fVar2 = (f) ((f.b) ((f.b) new f.b().withLayerAddress(i11)).withTreeAddress(treeIndex)).withOTSAddress(leafIndex2).build();
            if (leafIndex2 < i10 && w.isNewAuthenticationPathNeeded(j10, height, i11)) {
                if (get(i11) == null) {
                    put(i11, new BDS(nVar.getXMSSParameters(), bArr, bArr2, fVar2));
                }
                update(i11, bArr, bArr2, fVar2);
            }
        }
    }

    public BDS get(int i10) {
        return this.bdsState.get(org.spongycastle.util.f.valueOf(i10));
    }

    public boolean isEmpty() {
        return this.bdsState.isEmpty();
    }

    public void put(int i10, BDS bds) {
        this.bdsState.put(org.spongycastle.util.f.valueOf(i10), bds);
    }

    public void setXMSS(s sVar) {
        Iterator<Integer> it = this.bdsState.keySet().iterator();
        while (it.hasNext()) {
            BDS bds = this.bdsState.get(it.next());
            bds.setXMSS(sVar);
            bds.validate();
        }
    }

    public BDS update(int i10, byte[] bArr, byte[] bArr2, f fVar) {
        return this.bdsState.put(org.spongycastle.util.f.valueOf(i10), this.bdsState.get(org.spongycastle.util.f.valueOf(i10)).getNextState(bArr, bArr2, fVar));
    }

    public BDSStateMap(n nVar, long j10, byte[] bArr, byte[] bArr2) {
        long j11 = 0;
        while (j11 < j10) {
            byte[] bArr3 = bArr;
            byte[] bArr4 = bArr2;
            updateState(nVar, j11, bArr3, bArr4);
            j11++;
            bArr = bArr3;
            bArr2 = bArr4;
        }
    }

    public BDSStateMap(BDSStateMap bDSStateMap, n nVar, long j10, byte[] bArr, byte[] bArr2) {
        for (Integer num : bDSStateMap.bdsState.keySet()) {
            this.bdsState.put(num, bDSStateMap.bdsState.get(num));
        }
        updateState(nVar, j10, bArr, bArr2);
    }
}
