package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f37128a;

    public j(i iVar, byte[][] bArr) {
        if (iVar == null) {
            throw new NullPointerException("params == null");
        }
        if (bArr == null) {
            throw new NullPointerException("privateKey == null");
        }
        if (w.hasNullPointer(bArr)) {
            throw new NullPointerException("privateKey byte array == null");
        }
        if (bArr.length != iVar.getLen()) {
            throw new IllegalArgumentException("wrong privateKey format");
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2.length != iVar.getDigestSize()) {
                throw new IllegalArgumentException("wrong privateKey format");
            }
        }
        this.f37128a = w.cloneArray(bArr);
    }

    public byte[][] toByteArray() {
        return w.cloneArray(this.f37128a);
    }
}
