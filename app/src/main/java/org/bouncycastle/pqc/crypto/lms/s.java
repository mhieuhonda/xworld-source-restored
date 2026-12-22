package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class s implements org.bouncycastle.util.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f35979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LMSigParameters f35980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[][] f35981d;

    public s(int i10, j jVar, LMSigParameters lMSigParameters, byte[][] bArr) {
        this.f35978a = i10;
        this.f35979b = jVar;
        this.f35980c = lMSigParameters;
        this.f35981d = bArr;
    }

    public static s getInstance(Object obj) throws Throwable {
        if (obj instanceof s) {
            return (s) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i10 = dataInputStream.readInt();
            j jVar = j.getInstance(obj);
            LMSigParameters lMSigParametersB = LMSigParameters.b(dataInputStream.readInt());
            int h10 = lMSigParametersB.getH();
            byte[][] bArr = new byte[h10][];
            for (int i11 = 0; i11 < h10; i11++) {
                byte[] bArr2 = new byte[lMSigParametersB.getM()];
                bArr[i11] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new s(i10, jVar, lMSigParametersB, bArr);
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
                s sVar = getInstance(dataInputStream3);
                dataInputStream3.close();
                return sVar;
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
        s sVar = (s) obj;
        if (this.f35978a != sVar.f35978a) {
            return false;
        }
        j jVar = this.f35979b;
        if (jVar == null ? sVar.f35979b != null : !jVar.equals(sVar.f35979b)) {
            return false;
        }
        LMSigParameters lMSigParameters = this.f35980c;
        if (lMSigParameters == null ? sVar.f35980c == null : lMSigParameters.equals(sVar.f35980c)) {
            return Arrays.deepEquals(this.f35981d, sVar.f35981d);
        }
        return false;
    }

    @Override // org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        return a.compose().u32str(this.f35978a).bytes(this.f35979b.getEncoded()).u32str(this.f35980c.getType()).bytes(this.f35981d).build();
    }

    public j getOtsSignature() {
        return this.f35979b;
    }

    public LMSigParameters getParameter() {
        return this.f35980c;
    }

    public int getQ() {
        return this.f35978a;
    }

    public byte[][] getY() {
        return this.f35981d;
    }

    public int hashCode() {
        int i10 = this.f35978a * 31;
        j jVar = this.f35979b;
        int iHashCode = (i10 + (jVar != null ? jVar.hashCode() : 0)) * 31;
        LMSigParameters lMSigParameters = this.f35980c;
        return ((iHashCode + (lMSigParameters != null ? lMSigParameters.hashCode() : 0)) * 31) + Arrays.deepHashCode(this.f35981d);
    }
}
