package org.bouncycastle.pqc.crypto.lms;

/* JADX INFO: loaded from: classes7.dex */
public abstract class v {
    public static void a(byte[] bArr, int i10, int i11, org.bouncycastle.crypto.o oVar) {
        oVar.update(bArr, i10, i11);
    }

    public static void b(byte[] bArr, org.bouncycastle.crypto.o oVar) {
        oVar.update(bArr, 0, bArr.length);
    }

    public static int c(p pVar) {
        if (pVar == null) {
            throw new NullPointerException("lmsParameters cannot be null");
        }
        LMSigParameters lMSigParam = pVar.getLMSigParam();
        return (1 << lMSigParam.getH()) * lMSigParam.getM();
    }

    public static void d(short s10, org.bouncycastle.crypto.o oVar) {
        oVar.update((byte) (s10 >>> 8));
        oVar.update((byte) s10);
    }

    public static void e(int i10, org.bouncycastle.crypto.o oVar) {
        oVar.update((byte) (i10 >>> 24));
        oVar.update((byte) (i10 >>> 16));
        oVar.update((byte) (i10 >>> 8));
        oVar.update((byte) i10);
    }
}
