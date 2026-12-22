package cl;

import il.h0;
import il.m;
import il.q;
import il.r;
import java.math.BigInteger;
import org.spongycastle.crypto.h;
import org.spongycastle.crypto.l;
import org.spongycastle.math.ec.g;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f16772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f16773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f16774c;

    public b(l lVar) {
        this.f16772a = lVar;
    }

    public static BigInteger b(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr2[i10] = bArr[(bArr.length - i10) - 1];
        }
        return new BigInteger(1, bArr2);
    }

    public final byte[] a(g gVar) {
        BigInteger bigInteger = gVar.getAffineXCoord().toBigInteger();
        BigInteger bigInteger2 = gVar.getAffineYCoord().toBigInteger();
        int i10 = bigInteger.toByteArray().length > 33 ? 64 : 32;
        int i11 = i10 * 2;
        byte[] bArr = new byte[i11];
        byte[] bArrAsUnsignedByteArray = org.spongycastle.util.b.asUnsignedByteArray(i10, bigInteger);
        byte[] bArrAsUnsignedByteArray2 = org.spongycastle.util.b.asUnsignedByteArray(i10, bigInteger2);
        for (int i12 = 0; i12 != i10; i12++) {
            bArr[i12] = bArrAsUnsignedByteArray[(i10 - i12) - 1];
        }
        for (int i13 = 0; i13 != i10; i13++) {
            bArr[i10 + i13] = bArrAsUnsignedByteArray2[(i10 - i13) - 1];
        }
        this.f16772a.update(bArr, 0, i11);
        byte[] bArr2 = new byte[this.f16772a.getDigestSize()];
        this.f16772a.doFinal(bArr2, 0);
        return bArr2;
    }

    public byte[] calculateAgreement(h hVar) {
        r rVar = (r) hVar;
        m parameters = rVar.getParameters();
        if (!parameters.equals(this.f16773b.getParameters())) {
            throw new IllegalStateException("ECVKO public key has wrong domain parameters");
        }
        g gVarNormalize = rVar.getQ().multiply(parameters.getH().multiply(this.f16774c).multiply(this.f16773b.getD()).mod(parameters.getN())).normalize();
        if (gVarNormalize.isInfinity()) {
            throw new IllegalStateException("Infinity is not a valid agreement value for ECVKO");
        }
        return a(gVarNormalize.normalize());
    }

    public int getFieldSize() {
        return (this.f16773b.getParameters().getCurve().getFieldSize() + 7) / 8;
    }

    public void init(h hVar) {
        h0 h0Var = (h0) hVar;
        this.f16773b = (q) h0Var.getParameters();
        this.f16774c = b(h0Var.getUKM());
    }
}
