package org.spongycastle.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class h implements b {
    protected final BigInteger characteristic;

    public h(BigInteger bigInteger) {
        this.characteristic = bigInteger;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return this.characteristic.equals(((h) obj).characteristic);
        }
        return false;
    }

    @Override // org.spongycastle.math.field.b
    public BigInteger getCharacteristic() {
        return this.characteristic;
    }

    @Override // org.spongycastle.math.field.b
    public int getDimension() {
        return 1;
    }

    public int hashCode() {
        return this.characteristic.hashCode();
    }
}
