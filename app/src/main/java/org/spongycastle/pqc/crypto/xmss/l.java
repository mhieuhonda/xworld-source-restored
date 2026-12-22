package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[][] f37130a;

    public l(i iVar, byte[][] bArr) {
        if (iVar == null) {
            throw new NullPointerException("params == null");
        }
        if (bArr == null) {
            throw new NullPointerException("signature == null");
        }
        if (w.hasNullPointer(bArr)) {
            throw new NullPointerException("signature byte array == null");
        }
        if (bArr.length != iVar.getLen()) {
            throw new IllegalArgumentException("wrong signature size");
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2.length != iVar.getDigestSize()) {
                throw new IllegalArgumentException("wrong signature format");
            }
        }
        this.f37130a = w.cloneArray(bArr);
    }

    public byte[][] toByteArray() {
        return w.cloneArray(this.f37130a);
    }
}
