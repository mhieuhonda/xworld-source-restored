package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import org.bouncycastle.pqc.crypto.xmss.g;

/* JADX INFO: loaded from: classes7.dex */
public class BDSStateMap implements Serializable {
    private static final long serialVersionUID = -3464451825208522308L;
    private final Map<Integer, BDS> bdsState = new TreeMap();
    private transient long maxIndex;

    public BDSStateMap(long j10) {
        this.maxIndex = j10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.maxIndex = objectInputStream.available() != 0 ? objectInputStream.readLong() : 0L;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(this.maxIndex);
    }

    public BDS get(int i10) {
        return this.bdsState.get(org.bouncycastle.util.i.valueOf(i10));
    }

    public long getMaxIndex() {
        return this.maxIndex;
    }

    public boolean isEmpty() {
        return this.bdsState.isEmpty();
    }

    public void put(int i10, BDS bds) {
        this.bdsState.put(org.bouncycastle.util.i.valueOf(i10), bds);
    }

    public BDS update(int i10, byte[] bArr, byte[] bArr2, g gVar) {
        return this.bdsState.put(org.bouncycastle.util.i.valueOf(i10), this.bdsState.get(org.bouncycastle.util.i.valueOf(i10)).getNextState(bArr, bArr2, gVar));
    }

    public void updateState(p pVar, long j10, byte[] bArr, byte[] bArr2) {
        u xMSSParameters = pVar.getXMSSParameters();
        int height = xMSSParameters.getHeight();
        long treeIndex = y.getTreeIndex(j10, height);
        int leafIndex = y.getLeafIndex(j10, height);
        g gVar = (g) ((g.b) new g.b().withTreeAddress(treeIndex)).withOTSAddress(leafIndex).build();
        int i10 = (1 << height) - 1;
        if (leafIndex < i10) {
            if (get(0) == null || leafIndex == 0) {
                put(0, new BDS(xMSSParameters, bArr, bArr2, gVar));
            }
            update(0, bArr, bArr2, gVar);
        }
        for (int i11 = 1; i11 < pVar.getLayers(); i11++) {
            int leafIndex2 = y.getLeafIndex(treeIndex, height);
            treeIndex = y.getTreeIndex(treeIndex, height);
            g gVar2 = (g) ((g.b) ((g.b) new g.b().withLayerAddress(i11)).withTreeAddress(treeIndex)).withOTSAddress(leafIndex2).build();
            if (this.bdsState.get(Integer.valueOf(i11)) == null || y.isNewBDSInitNeeded(j10, height, i11)) {
                this.bdsState.put(Integer.valueOf(i11), new BDS(xMSSParameters, bArr, bArr2, gVar2));
            }
            if (leafIndex2 < i10 && y.isNewAuthenticationPathNeeded(j10, height, i11)) {
                update(i11, bArr, bArr2, gVar2);
            }
        }
    }

    public BDSStateMap withWOTSDigest(org.bouncycastle.asn1.u uVar) {
        BDSStateMap bDSStateMap = new BDSStateMap(this.maxIndex);
        for (Integer num : this.bdsState.keySet()) {
            bDSStateMap.bdsState.put(num, this.bdsState.get(num).withWOTSDigest(uVar));
        }
        return bDSStateMap;
    }

    public BDSStateMap(BDSStateMap bDSStateMap, long j10) {
        for (Integer num : bDSStateMap.bdsState.keySet()) {
            this.bdsState.put(num, new BDS(bDSStateMap.bdsState.get(num)));
        }
        this.maxIndex = j10;
    }

    public BDSStateMap(p pVar, long j10, byte[] bArr, byte[] bArr2) {
        this.maxIndex = (1 << pVar.getHeight()) - 1;
        for (long j11 = 0; j11 < j10; j11++) {
            updateState(pVar, j11, bArr, bArr2);
        }
    }
}
