package hg;

import eg.l0;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.o;

/* JADX INFO: loaded from: classes7.dex */
public class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cg.a f25507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f25508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f25509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f25510d;

    public d(o oVar) {
        cg.a aVar = new cg.a(oVar);
        this.f25507a = aVar;
        int macSize = aVar.getMacSize();
        this.f25509c = new byte[macSize];
        this.f25508b = new byte[macSize];
    }

    public final BigInteger a(byte[] bArr) {
        int length = bArr.length * 8;
        int iBitLength = this.f25510d.bitLength();
        BigInteger bigIntegerFromUnsignedByteArray = org.bouncycastle.util.b.fromUnsignedByteArray(bArr);
        return length > iBitLength ? bigIntegerFromUnsignedByteArray.shiftRight(length - iBitLength) : bigIntegerFromUnsignedByteArray;
    }

    @Override // hg.a
    public void init(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f25510d = bigInteger;
        BigInteger bigIntegerA = a(bArr);
        if (bigIntegerA.compareTo(bigInteger) >= 0) {
            bigIntegerA = bigIntegerA.subtract(bigInteger);
        }
        int unsignedByteLength = org.bouncycastle.util.b.getUnsignedByteLength(bigInteger);
        byte[] bArrAsUnsignedByteArray = org.bouncycastle.util.b.asUnsignedByteArray(unsignedByteLength, bigInteger2);
        byte[] bArrAsUnsignedByteArray2 = org.bouncycastle.util.b.asUnsignedByteArray(unsignedByteLength, bigIntegerA);
        org.bouncycastle.util.a.fill(this.f25508b, (byte) 0);
        org.bouncycastle.util.a.fill(this.f25509c, (byte) 1);
        this.f25507a.init(new l0(this.f25508b));
        cg.a aVar = this.f25507a;
        byte[] bArr2 = this.f25509c;
        aVar.update(bArr2, 0, bArr2.length);
        this.f25507a.update((byte) 0);
        this.f25507a.update(bArrAsUnsignedByteArray, 0, bArrAsUnsignedByteArray.length);
        this.f25507a.update(bArrAsUnsignedByteArray2, 0, bArrAsUnsignedByteArray2.length);
        initAdditionalInput0(this.f25507a);
        this.f25507a.doFinal(this.f25508b, 0);
        this.f25507a.init(new l0(this.f25508b));
        cg.a aVar2 = this.f25507a;
        byte[] bArr3 = this.f25509c;
        aVar2.update(bArr3, 0, bArr3.length);
        this.f25507a.doFinal(this.f25509c, 0);
        cg.a aVar3 = this.f25507a;
        byte[] bArr4 = this.f25509c;
        aVar3.update(bArr4, 0, bArr4.length);
        this.f25507a.update((byte) 1);
        this.f25507a.update(bArrAsUnsignedByteArray, 0, bArrAsUnsignedByteArray.length);
        this.f25507a.update(bArrAsUnsignedByteArray2, 0, bArrAsUnsignedByteArray2.length);
        initAdditionalInput1(this.f25507a);
        this.f25507a.doFinal(this.f25508b, 0);
        this.f25507a.init(new l0(this.f25508b));
        cg.a aVar4 = this.f25507a;
        byte[] bArr5 = this.f25509c;
        aVar4.update(bArr5, 0, bArr5.length);
        this.f25507a.doFinal(this.f25509c, 0);
    }

    @Override // hg.a
    public boolean isDeterministic() {
        return true;
    }

    @Override // hg.a
    public BigInteger nextK() {
        int unsignedByteLength = org.bouncycastle.util.b.getUnsignedByteLength(this.f25510d);
        byte[] bArr = new byte[unsignedByteLength];
        while (true) {
            int i10 = 0;
            while (i10 < unsignedByteLength) {
                cg.a aVar = this.f25507a;
                byte[] bArr2 = this.f25509c;
                aVar.update(bArr2, 0, bArr2.length);
                this.f25507a.doFinal(this.f25509c, 0);
                int iMin = Math.min(unsignedByteLength - i10, this.f25509c.length);
                System.arraycopy(this.f25509c, 0, bArr, i10, iMin);
                i10 += iMin;
            }
            BigInteger bigIntegerA = a(bArr);
            if (bigIntegerA.signum() > 0 && bigIntegerA.compareTo(this.f25510d) < 0) {
                return bigIntegerA;
            }
            cg.a aVar2 = this.f25507a;
            byte[] bArr3 = this.f25509c;
            aVar2.update(bArr3, 0, bArr3.length);
            this.f25507a.update((byte) 0);
            this.f25507a.doFinal(this.f25508b, 0);
            this.f25507a.init(new l0(this.f25508b));
            cg.a aVar3 = this.f25507a;
            byte[] bArr4 = this.f25509c;
            aVar3.update(bArr4, 0, bArr4.length);
            this.f25507a.doFinal(this.f25509c, 0);
        }
    }

    @Override // hg.a
    public void init(BigInteger bigInteger, SecureRandom secureRandom) {
        throw new IllegalStateException("Operation not supported");
    }

    public void initAdditionalInput0(cg.a aVar) {
    }

    public void initAdditionalInput1(cg.a aVar) {
    }
}
