package org.web3j.abi.datatypes;

/* JADX INFO: loaded from: classes7.dex */
public class d implements s {
    public static final d DEFAULT = new d(false);
    public static final String TYPE_NAME = "bool";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37256a;

    public d(boolean z10) {
        this.f37256a = z10;
    }

    @Override // org.web3j.abi.datatypes.s
    public /* bridge */ /* synthetic */ int bytes32PaddedLength() {
        return r.a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f37256a == ((d) obj).f37256a;
    }

    @Override // org.web3j.abi.datatypes.s
    public String getTypeAsString() {
        return TYPE_NAME;
    }

    public int hashCode() {
        return this.f37256a ? 1 : 0;
    }

    @Override // org.web3j.abi.datatypes.s
    public Boolean getValue() {
        return Boolean.valueOf(this.f37256a);
    }

    public d(Boolean bool) {
        this.f37256a = bool.booleanValue();
    }
}
