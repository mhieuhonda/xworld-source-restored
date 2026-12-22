package org.spongycastle.jcajce.provider.symmetric.util;

import il.c0;
import il.f0;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import org.spongycastle.asn1.n;
import org.spongycastle.crypto.h;
import org.spongycastle.crypto.p;

/* JADX INFO: loaded from: classes7.dex */
public class BCPBEKey implements PBEKey {
    String algorithm;
    int digest;
    int ivSize;
    int keySize;
    n oid;
    h param;
    PBEKeySpec pbeKeySpec;
    boolean tryWrong = false;
    int type;

    public BCPBEKey(String str, n nVar, int i10, int i11, int i12, int i13, PBEKeySpec pBEKeySpec, h hVar) {
        this.algorithm = str;
        this.oid = nVar;
        this.type = i10;
        this.digest = i11;
        this.keySize = i12;
        this.ivSize = i13;
        this.pbeKeySpec = pBEKeySpec;
        this.param = hVar;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    public int getDigest() {
        return this.digest;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        h hVar = this.param;
        if (hVar != null) {
            return (hVar instanceof f0 ? (c0) ((f0) hVar).getParameters() : (c0) hVar).getKey();
        }
        int i10 = this.type;
        return i10 == 2 ? p.PKCS12PasswordToBytes(this.pbeKeySpec.getPassword()) : i10 == 5 ? p.PKCS5PasswordToUTF8Bytes(this.pbeKeySpec.getPassword()) : p.PKCS5PasswordToBytes(this.pbeKeySpec.getPassword());
    }

    @Override // java.security.Key
    public String getFormat() {
        return "RAW";
    }

    @Override // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        return this.pbeKeySpec.getIterationCount();
    }

    public int getIvSize() {
        return this.ivSize;
    }

    public int getKeySize() {
        return this.keySize;
    }

    public n getOID() {
        return this.oid;
    }

    public h getParam() {
        return this.param;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public char[] getPassword() {
        return this.pbeKeySpec.getPassword();
    }

    @Override // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        return this.pbeKeySpec.getSalt();
    }

    public int getType() {
        return this.type;
    }

    public void setTryWrongPKCS12Zero(boolean z10) {
        this.tryWrong = z10;
    }

    public boolean shouldTryWrongPKCS12() {
        return this.tryWrong;
    }
}
