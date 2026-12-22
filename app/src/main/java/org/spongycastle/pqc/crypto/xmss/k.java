package org.spongycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f37129a;

    public k(i iVar, byte[][] bArr) {
        if (iVar == null) {
            throw new NullPointerException("params == null");
        }
        if (bArr == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (w.hasNullPointer(bArr)) {
            throw new NullPointerException("publicKey byte array == null");
        }
        if (bArr.length != iVar.getLen()) {
            throw new IllegalArgumentException("wrong publicKey size");
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2.length != iVar.getDigestSize()) {
                throw new IllegalArgumentException("wrong publicKey format");
            }
        }
        this.f37129a = w.cloneArray(bArr);
    }

    public byte[][] toByteArray() {
        return w.cloneArray(this.f37129a);
    }
}
