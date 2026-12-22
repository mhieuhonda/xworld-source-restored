package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class t implements org.bouncycastle.util.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f35982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f35983b;

    public t(s sVar, r rVar) {
        this.f35982a = sVar;
        this.f35983b = rVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            t tVar = (t) obj;
            s sVar = this.f35982a;
            if (sVar == null ? tVar.f35982a != null : !sVar.equals(tVar.f35982a)) {
                return false;
            }
            r rVar = this.f35983b;
            r rVar2 = tVar.f35983b;
            if (rVar != null) {
                return rVar.equals(rVar2);
            }
            if (rVar2 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        return a.compose().bytes(this.f35982a.getEncoded()).bytes(this.f35983b.getEncoded()).build();
    }

    public r getPublicKey() {
        return this.f35983b;
    }

    public s getSignature() {
        return this.f35982a;
    }

    public int hashCode() {
        s sVar = this.f35982a;
        int iHashCode = (sVar != null ? sVar.hashCode() : 0) * 31;
        r rVar = this.f35983b;
        return iHashCode + (rVar != null ? rVar.hashCode() : 0);
    }
}
