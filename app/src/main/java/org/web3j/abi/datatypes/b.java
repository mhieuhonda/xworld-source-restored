package org.web3j.abi.datatypes;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class b implements s {
    public static final b DEFAULT = new b(BigInteger.ZERO);
    public static final int DEFAULT_LENGTH = 160;
    public static final String TYPE_NAME = "address";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f37254a;

    public b(u uVar) {
        this.f37254a = uVar;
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
            b bVar = (b) obj;
            u uVar = this.f37254a;
            if (uVar != null) {
                return uVar.f37263b.equals(bVar.f37254a.f37263b);
            }
            if (bVar.f37254a == null) {
                return true;
            }
        }
        return false;
    }

    @Override // org.web3j.abi.datatypes.s
    public String getTypeAsString() {
        return "address";
    }

    public int hashCode() {
        u uVar = this.f37254a;
        if (uVar != null) {
            return uVar.hashCode();
        }
        return 0;
    }

    public String toString() {
        return um.j.toHexStringWithPrefixZeroPadded(this.f37254a.getValue(), this.f37254a.getBitSize() >> 2);
    }

    public u toUint() {
        return this.f37254a;
    }

    @Override // org.web3j.abi.datatypes.s
    public String getValue() {
        return toString();
    }

    public b(BigInteger bigInteger) {
        this(160, bigInteger);
    }

    public b(int i10, BigInteger bigInteger) {
        this(new u(i10, bigInteger));
    }

    public b(String str) {
        this(160, str);
    }

    public b(int i10, String str) {
        this(i10, um.j.toBigInt(str));
    }
}
