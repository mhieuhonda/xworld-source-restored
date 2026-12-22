package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    public static class a implements org.bouncycastle.crypto.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final org.bouncycastle.crypto.o f35925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35926b;

        public a(org.bouncycastle.crypto.o oVar, int i10) {
            this.f35925a = oVar;
            this.f35926b = i10;
        }

        @Override // org.bouncycastle.crypto.o
        public int doFinal(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[this.f35925a.getDigestSize()];
            this.f35925a.doFinal(bArr2, 0);
            System.arraycopy(bArr2, 0, bArr, i10, this.f35926b);
            return this.f35926b;
        }

        @Override // org.bouncycastle.crypto.o
        public String getAlgorithmName() {
            return this.f35925a.getAlgorithmName() + "/" + (this.f35926b * 8);
        }

        @Override // org.bouncycastle.crypto.o
        public int getDigestSize() {
            return this.f35926b;
        }

        @Override // org.bouncycastle.crypto.o
        public void reset() {
            this.f35925a.reset();
        }

        @Override // org.bouncycastle.crypto.o
        public void update(byte b10) {
            this.f35925a.update(b10);
        }

        @Override // org.bouncycastle.crypto.o
        public void update(byte[] bArr, int i10, int i11) {
            this.f35925a.update(bArr, i10, i11);
        }
    }

    public static org.bouncycastle.crypto.o a(org.bouncycastle.asn1.u uVar) {
        if (uVar.equals((y) of.b.id_sha256)) {
            return new org.bouncycastle.crypto.digests.h();
        }
        if (uVar.equals((y) of.b.id_shake256_len)) {
            return new org.bouncycastle.crypto.digests.m(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + uVar);
    }

    public static org.bouncycastle.crypto.o b(org.bouncycastle.asn1.u uVar, int i10) {
        org.bouncycastle.crypto.o oVarA = a(uVar);
        return (of.b.id_shake256_len.equals((y) uVar) || oVarA.getDigestSize() != i10) ? new a(oVarA, i10) : oVarA;
    }

    public static org.bouncycastle.crypto.o c(LMOtsParameters lMOtsParameters) {
        return b(lMOtsParameters.getDigestOID(), lMOtsParameters.getN());
    }

    public static org.bouncycastle.crypto.o d(LMSigParameters lMSigParameters) {
        return b(lMSigParameters.getDigestOID(), lMSigParameters.getM());
    }
}
