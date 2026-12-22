package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class j implements org.bouncycastle.util.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LMOtsParameters f35948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f35949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f35950c;

    public j(LMOtsParameters lMOtsParameters, byte[] bArr, byte[] bArr2) {
        this.f35948a = lMOtsParameters;
        this.f35949b = bArr;
        this.f35950c = bArr2;
    }

    public static j getInstance(Object obj) throws Throwable {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            LMOtsParameters parametersForType = LMOtsParameters.getParametersForType(dataInputStream.readInt());
            byte[] bArr = new byte[parametersForType.getN()];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[parametersForType.getP() * parametersForType.getN()];
            dataInputStream.readFully(bArr2);
            return new j(parametersForType, bArr, bArr2);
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
                j jVar = getInstance(dataInputStream3);
                dataInputStream3.close();
                return jVar;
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

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        LMOtsParameters lMOtsParameters = this.f35948a;
        if (lMOtsParameters == null ? jVar.f35948a != null : !lMOtsParameters.equals(jVar.f35948a)) {
            return false;
        }
        if (Arrays.equals(this.f35949b, jVar.f35949b)) {
            return Arrays.equals(this.f35950c, jVar.f35950c);
        }
        return false;
    }

    public byte[] getC() {
        return this.f35949b;
    }

    @Override // org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        return a.compose().u32str(this.f35948a.getType()).bytes(this.f35949b).bytes(this.f35950c).build();
    }

    public LMOtsParameters getType() {
        return this.f35948a;
    }

    public byte[] getY() {
        return this.f35950c;
    }

    public int hashCode() {
        LMOtsParameters lMOtsParameters = this.f35948a;
        return ((((lMOtsParameters != null ? lMOtsParameters.hashCode() : 0) * 31) + Arrays.hashCode(this.f35949b)) * 31) + Arrays.hashCode(this.f35950c);
    }
}
