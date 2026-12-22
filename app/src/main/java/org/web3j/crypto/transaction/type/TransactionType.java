package org.web3j.crypto.transaction.type;

/* JADX INFO: loaded from: classes7.dex */
public enum TransactionType {
    LEGACY(null),
    EIP1559((byte) 2);

    Byte type;

    TransactionType(Byte b10) {
        this.type = b10;
    }

    public Byte getRlpType() {
        return this.type;
    }
}
