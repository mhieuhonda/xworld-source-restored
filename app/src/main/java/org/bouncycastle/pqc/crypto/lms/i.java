package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class i implements org.bouncycastle.util.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LMOtsParameters f35944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f35945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f35947d;

    public i(LMOtsParameters lMOtsParameters, byte[] bArr, int i10, byte[] bArr2) {
        this.f35944a = lMOtsParameters;
        this.f35945b = bArr;
        this.f35946c = i10;
        this.f35947d = bArr2;
    }

    public static i getInstance(Object obj) throws Exception {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            LMOtsParameters parametersForType = LMOtsParameters.getParametersForType(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            int i10 = dataInputStream.readInt();
            byte[] bArr2 = new byte[parametersForType.getN()];
            dataInputStream.readFully(bArr2);
            return new i(parametersForType, bArr, i10, bArr2);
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
                i iVar = getInstance(dataInputStream3);
                dataInputStream3.close();
                return iVar;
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

    public l a(j jVar) {
        org.bouncycastle.crypto.o oVarC = b.c(this.f35944a);
        v.b(this.f35945b, oVarC);
        v.e(this.f35946c, oVarC);
        v.d((short) -32383, oVarC);
        v.b(jVar.getC(), oVarC);
        return new l(this, jVar, oVarC);
    }

    public l b(s sVar) {
        org.bouncycastle.crypto.o oVarC = b.c(this.f35944a);
        v.b(this.f35945b, oVarC);
        v.e(this.f35946c, oVarC);
        v.d((short) -32383, oVarC);
        v.b(sVar.getOtsSignature().getC(), oVarC);
        return new l(this, sVar, oVarC);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f35946c == iVar.f35946c && org.bouncycastle.util.m.areEqual(this.f35944a, iVar.f35944a) && org.bouncycastle.util.a.areEqual(this.f35945b, iVar.f35945b) && org.bouncycastle.util.a.areEqual(this.f35947d, iVar.f35947d)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        return a.compose().u32str(this.f35944a.getType()).bytes(this.f35945b).u32str(this.f35946c).bytes(this.f35947d).build();
    }

    public byte[] getI() {
        return this.f35945b;
    }

    public byte[] getK() {
        return this.f35947d;
    }

    public LMOtsParameters getParameter() {
        return this.f35944a;
    }

    public int getQ() {
        return this.f35946c;
    }

    public int hashCode() {
        return (((((this.f35946c * 31) + org.bouncycastle.util.m.hashCode(this.f35944a)) * 31) + org.bouncycastle.util.a.hashCode(this.f35945b)) * 31) + org.bouncycastle.util.a.hashCode(this.f35947d);
    }
}
