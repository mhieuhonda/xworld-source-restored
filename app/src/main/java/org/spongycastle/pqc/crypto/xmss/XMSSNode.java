package org.spongycastle.pqc.crypto.xmss;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class XMSSNode implements Serializable {
    private static final long serialVersionUID = 1;
    private final int height;
    private final byte[] value;

    public XMSSNode(int i10, byte[] bArr) {
        this.height = i10;
        this.value = bArr;
    }

    public int getHeight() {
        return this.height;
    }

    public byte[] getValue() {
        return w.cloneArray(this.value);
    }

    public XMSSNode clone() {
        return new XMSSNode(getHeight(), getValue());
    }
}
