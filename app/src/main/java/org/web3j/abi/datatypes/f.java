package org.web3j.abi.datatypes;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f37257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f37258b;

    public f(byte[] bArr, String str) {
        this.f37257a = bArr;
        this.f37258b = str;
    }

    @Override // org.web3j.abi.datatypes.s
    public int bytes32PaddedLength() {
        byte[] bArr = this.f37257a;
        if (bArr.length <= 32) {
            return 32;
        }
        return ((bArr.length / 32) + 1) * 32;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (Arrays.equals(this.f37257a, fVar.f37257a)) {
            return this.f37258b.equals(fVar.f37258b);
        }
        return false;
    }

    @Override // org.web3j.abi.datatypes.s
    public String getTypeAsString() {
        return this.f37258b;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f37257a) * 31) + this.f37258b.hashCode();
    }

    @Override // org.web3j.abi.datatypes.s
    public byte[] getValue() {
        return this.f37257a;
    }
}
