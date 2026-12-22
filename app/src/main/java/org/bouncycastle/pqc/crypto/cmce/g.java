package org.bouncycastle.pqc.crypto.cmce;

/* JADX INFO: loaded from: classes7.dex */
public class g extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f35850c;

    public g(f fVar, byte[] bArr) {
        super(true, fVar);
        this.f35850c = org.bouncycastle.util.a.clone(bArr);
    }

    public byte[] getAlpha() {
        return org.bouncycastle.util.a.copyOfRange(this.f35850c, (getParameters().getT() * 2) + 40, this.f35850c.length - 32);
    }

    public byte[] getC() {
        return org.bouncycastle.util.a.copyOfRange(this.f35850c, 32, 40);
    }

    public byte[] getDelta() {
        return org.bouncycastle.util.a.copyOfRange(this.f35850c, 0, 32);
    }

    public byte[] getEncoded() {
        return org.bouncycastle.util.a.clone(this.f35850c);
    }

    public byte[] getG() {
        return org.bouncycastle.util.a.copyOfRange(this.f35850c, 40, (getParameters().getT() * 2) + 40);
    }

    public byte[] getPrivateKey() {
        return org.bouncycastle.util.a.clone(this.f35850c);
    }

    public byte[] getS() {
        byte[] bArr = this.f35850c;
        return org.bouncycastle.util.a.copyOfRange(bArr, bArr.length - 32, bArr.length);
    }

    public byte[] reconstructPublicKey() {
        d dVarA = getParameters().a();
        byte[] bArr = new byte[dVarA.getPublicKeySize()];
        dVarA.generate_public_key_from_private_key(this.f35850c);
        return bArr;
    }

    public g(f fVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(true, fVar);
        byte[] bArr6 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length + bArr5.length];
        this.f35850c = bArr6;
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr6, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr6, length2, bArr3.length);
        int length3 = length2 + bArr3.length;
        System.arraycopy(bArr4, 0, bArr6, length3, bArr4.length);
        System.arraycopy(bArr5, 0, bArr6, length3 + bArr4.length, bArr5.length);
    }
}
