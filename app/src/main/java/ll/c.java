package ll;

import il.c0;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.l;

/* JADX INFO: loaded from: classes7.dex */
public class c implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f33027e = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hl.a f33028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f33029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f33030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f33031d;

    public c(l lVar) {
        hl.a aVar = new hl.a(lVar);
        this.f33028a = aVar;
        this.f33030c = new byte[aVar.getMacSize()];
        this.f33029b = new byte[aVar.getMacSize()];
    }

    public final BigInteger a(byte[] bArr) {
        BigInteger bigInteger = new BigInteger(1, bArr);
        return bArr.length * 8 > this.f33031d.bitLength() ? bigInteger.shiftRight((bArr.length * 8) - this.f33031d.bitLength()) : bigInteger;
    }

    @Override // ll.a
    public void init(BigInteger bigInteger, SecureRandom secureRandom) {
        throw new IllegalStateException("Operation not supported");
    }

    @Override // ll.a
    public boolean isDeterministic() {
        return true;
    }

    @Override // ll.a
    public BigInteger nextK() {
        int iBitLength = (this.f33031d.bitLength() + 7) / 8;
        byte[] bArr = new byte[iBitLength];
        while (true) {
            int i10 = 0;
            while (i10 < iBitLength) {
                hl.a aVar = this.f33028a;
                byte[] bArr2 = this.f33030c;
                aVar.update(bArr2, 0, bArr2.length);
                this.f33028a.doFinal(this.f33030c, 0);
                int iMin = Math.min(iBitLength - i10, this.f33030c.length);
                System.arraycopy(this.f33030c, 0, bArr, i10, iMin);
                i10 += iMin;
            }
            BigInteger bigIntegerA = a(bArr);
            if (bigIntegerA.compareTo(f33027e) > 0 && bigIntegerA.compareTo(this.f33031d) < 0) {
                return bigIntegerA;
            }
            hl.a aVar2 = this.f33028a;
            byte[] bArr3 = this.f33030c;
            aVar2.update(bArr3, 0, bArr3.length);
            this.f33028a.update((byte) 0);
            this.f33028a.doFinal(this.f33029b, 0);
            this.f33028a.init(new c0(this.f33029b));
            hl.a aVar3 = this.f33028a;
            byte[] bArr4 = this.f33030c;
            aVar3.update(bArr4, 0, bArr4.length);
            this.f33028a.doFinal(this.f33030c, 0);
        }
    }

    @Override // ll.a
    public void init(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f33031d = bigInteger;
        org.spongycastle.util.a.fill(this.f33030c, (byte) 1);
        org.spongycastle.util.a.fill(this.f33029b, (byte) 0);
        int iBitLength = (bigInteger.bitLength() + 7) / 8;
        byte[] bArr2 = new byte[iBitLength];
        byte[] bArrAsUnsignedByteArray = org.spongycastle.util.b.asUnsignedByteArray(bigInteger2);
        System.arraycopy(bArrAsUnsignedByteArray, 0, bArr2, iBitLength - bArrAsUnsignedByteArray.length, bArrAsUnsignedByteArray.length);
        int iBitLength2 = (bigInteger.bitLength() + 7) / 8;
        byte[] bArr3 = new byte[iBitLength2];
        BigInteger bigIntegerA = a(bArr);
        if (bigIntegerA.compareTo(bigInteger) >= 0) {
            bigIntegerA = bigIntegerA.subtract(bigInteger);
        }
        byte[] bArrAsUnsignedByteArray2 = org.spongycastle.util.b.asUnsignedByteArray(bigIntegerA);
        System.arraycopy(bArrAsUnsignedByteArray2, 0, bArr3, iBitLength2 - bArrAsUnsignedByteArray2.length, bArrAsUnsignedByteArray2.length);
        this.f33028a.init(new c0(this.f33029b));
        hl.a aVar = this.f33028a;
        byte[] bArr4 = this.f33030c;
        aVar.update(bArr4, 0, bArr4.length);
        this.f33028a.update((byte) 0);
        this.f33028a.update(bArr2, 0, iBitLength);
        this.f33028a.update(bArr3, 0, iBitLength2);
        this.f33028a.doFinal(this.f33029b, 0);
        this.f33028a.init(new c0(this.f33029b));
        hl.a aVar2 = this.f33028a;
        byte[] bArr5 = this.f33030c;
        aVar2.update(bArr5, 0, bArr5.length);
        this.f33028a.doFinal(this.f33030c, 0);
        hl.a aVar3 = this.f33028a;
        byte[] bArr6 = this.f33030c;
        aVar3.update(bArr6, 0, bArr6.length);
        this.f33028a.update((byte) 1);
        this.f33028a.update(bArr2, 0, iBitLength);
        this.f33028a.update(bArr3, 0, iBitLength2);
        this.f33028a.doFinal(this.f33029b, 0);
        this.f33028a.init(new c0(this.f33029b));
        hl.a aVar4 = this.f33028a;
        byte[] bArr7 = this.f33030c;
        aVar4.update(bArr7, 0, bArr7.length);
        this.f33028a.doFinal(this.f33030c, 0);
    }
}
