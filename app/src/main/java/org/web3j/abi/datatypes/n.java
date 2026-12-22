package org.web3j.abi.datatypes;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f37263b;

    public n(String str, BigInteger bigInteger) {
        this.f37262a = str;
        this.f37263b = bigInteger;
    }

    @Override // org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            n nVar = (n) obj;
            if (!this.f37262a.equals(nVar.f37262a)) {
                return false;
            }
            BigInteger bigInteger = this.f37263b;
            BigInteger bigInteger2 = nVar.f37263b;
            if (bigInteger != null) {
                return bigInteger.equals(bigInteger2);
            }
            if (bigInteger2 == null) {
                return true;
            }
        }
        return false;
    }

    public abstract int getBitSize();

    @Override // org.web3j.abi.datatypes.s
    public String getTypeAsString() {
        return this.f37262a;
    }

    public int hashCode() {
        int iHashCode = this.f37262a.hashCode() * 31;
        BigInteger bigInteger = this.f37263b;
        return iHashCode + (bigInteger != null ? bigInteger.hashCode() : 0);
    }

    @Override // org.web3j.abi.datatypes.s
    public BigInteger getValue() {
        return this.f37263b;
    }
}
