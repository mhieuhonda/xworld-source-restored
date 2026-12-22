package org.web3j.abi.datatypes;

/* JADX INFO: loaded from: classes7.dex */
public class v implements s {
    public static final v DEFAULT = new v("");
    public static final String TYPE_NAME = "string";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37265a;

    public v(String str) {
        this.f37265a = str;
    }

    @Override // org.web3j.abi.datatypes.s
    public int bytes32PaddedLength() {
        return this.f37265a.isEmpty() ? 32 : 64;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            String str = this.f37265a;
            String str2 = ((v) obj).f37265a;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // org.web3j.abi.datatypes.s
    public String getTypeAsString() {
        return TYPE_NAME;
    }

    public int hashCode() {
        String str = this.f37265a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return this.f37265a;
    }

    @Override // org.web3j.abi.datatypes.s
    public String getValue() {
        return this.f37265a;
    }
}
