package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class g implements org.bouncycastle.util.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t[] f35938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f35939c;

    public g(int i10, t[] tVarArr, s sVar) {
        this.f35937a = i10;
        this.f35938b = tVarArr;
        this.f35939c = sVar;
    }

    public static g getInstance(Object obj, int i10) throws Throwable {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj instanceof DataInputStream) {
            int i11 = ((DataInputStream) obj).readInt();
            if (i11 != i10 - 1) {
                throw new IllegalStateException("nspk exceeded maxNspk");
            }
            t[] tVarArr = new t[i11];
            if (i11 != 0) {
                for (int i12 = 0; i12 < i11; i12++) {
                    tVarArr[i12] = new t(s.getInstance(obj), r.getInstance(obj));
                }
            }
            return new g(i11, tVarArr, s.getInstance(obj));
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return getInstance(oi.a.readAll((InputStream) obj), i10);
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                g gVar = getInstance(dataInputStream2, i10);
                dataInputStream2.close();
                return gVar;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    dataInputStream.close();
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
        if (obj != null && getClass() == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f35937a == gVar.f35937a && org.bouncycastle.util.a.areEqual(this.f35938b, gVar.f35938b) && org.bouncycastle.util.m.areEqual(this.f35939c, gVar.f35939c)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.bouncycastle.util.e
    public byte[] getEncoded() throws IOException {
        a aVarCompose = a.compose();
        aVarCompose.u32str(this.f35937a);
        t[] tVarArr = this.f35938b;
        if (tVarArr != null) {
            for (t tVar : tVarArr) {
                aVarCompose.bytes(tVar);
            }
        }
        aVarCompose.bytes(this.f35939c);
        return aVarCompose.build();
    }

    public s getSignature() {
        return this.f35939c;
    }

    public t[] getSignedPubKey() {
        return this.f35938b;
    }

    public int getlMinus1() {
        return this.f35937a;
    }

    public int hashCode() {
        return (((this.f35937a * 31) + org.bouncycastle.util.a.hashCode(this.f35938b)) * 31) + org.bouncycastle.util.m.hashCode(this.f35939c);
    }
}
