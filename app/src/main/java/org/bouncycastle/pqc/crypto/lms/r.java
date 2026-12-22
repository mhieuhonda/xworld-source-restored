package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class r extends o implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LMSigParameters f35974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LMOtsParameters f35975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f35976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f35977e;

    public r(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters, byte[] bArr, byte[] bArr2) {
        super(false);
        this.f35974b = lMSigParameters;
        this.f35975c = lMOtsParameters;
        this.f35976d = org.bouncycastle.util.a.clone(bArr2);
        this.f35977e = org.bouncycastle.util.a.clone(bArr);
    }

    public static r getInstance(Object obj) throws Throwable {
        if (obj instanceof r) {
            return (r) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            LMSigParameters lMSigParametersB = LMSigParameters.b(dataInputStream.readInt());
            LMOtsParameters parametersForType = LMOtsParameters.getParametersForType(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[lMSigParametersB.getM()];
            dataInputStream.readFully(bArr2);
            return new r(lMSigParametersB, parametersForType, bArr2, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return getInstance(oi.a.readAll((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                r rVar = getInstance(dataInputStream3);
                dataInputStream3.close();
                return rVar;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public l a(s sVar) {
        int type = getOtsParameters().getType();
        if (sVar.getOtsSignature().getType().getType() == type) {
            return new i(LMOtsParameters.getParametersForType(type), this.f35976d, sVar.getQ(), null).b(sVar);
        }
        throw new IllegalArgumentException("ots type from lsm signature does not match ots signature type from embedded ots signature");
    }

    public boolean b(byte[] bArr) {
        return org.bouncycastle.util.a.constantTimeAreEqual(this.f35977e, bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f35974b.equals(rVar.f35974b) && this.f35975c.equals(rVar.f35975c) && org.bouncycastle.util.a.areEqual(this.f35976d, rVar.f35976d)) {
            return org.bouncycastle.util.a.areEqual(this.f35977e, rVar.f35977e);
        }
        return false;
    }

    @Override // org.bouncycastle.pqc.crypto.lms.n
    public l generateLMSContext(byte[] bArr) {
        try {
            return a(s.getInstance(bArr));
        } catch (IOException e10) {
            throw new IllegalStateException("cannot parse signature: " + e10.getMessage());
        }
    }

    @Override // org.bouncycastle.pqc.crypto.lms.o, org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        return toByteArray();
    }

    public byte[] getI() {
        return org.bouncycastle.util.a.clone(this.f35976d);
    }

    public p getLMSParameters() {
        return new p(getSigParameters(), getOtsParameters());
    }

    public LMOtsParameters getOtsParameters() {
        return this.f35975c;
    }

    public LMSigParameters getSigParameters() {
        return this.f35974b;
    }

    public byte[] getT1() {
        return org.bouncycastle.util.a.clone(this.f35977e);
    }

    public int hashCode() {
        return (((((this.f35974b.hashCode() * 31) + this.f35975c.hashCode()) * 31) + org.bouncycastle.util.a.hashCode(this.f35976d)) * 31) + org.bouncycastle.util.a.hashCode(this.f35977e);
    }

    public byte[] toByteArray() {
        return a.compose().u32str(this.f35974b.getType()).u32str(this.f35975c.getType()).bytes(this.f35976d).bytes(this.f35977e).build();
    }

    @Override // org.bouncycastle.pqc.crypto.lms.n
    public boolean verify(l lVar) {
        return k.verifySignature(this, lVar);
    }
}
