package org.bouncycastle.pqc.crypto.lms;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k {
    public static q generateKeys(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters, int i10, byte[] bArr, byte[] bArr2) throws IllegalArgumentException {
        if (bArr2 != null && bArr2.length >= lMSigParameters.getM()) {
            return new q(lMSigParameters, lMOtsParameters, i10, bArr, 1 << lMSigParameters.getH(), bArr2);
        }
        throw new IllegalArgumentException("root seed is less than " + lMSigParameters.getM());
    }

    public static s generateSign(l lVar) {
        return new s(lVar.c().getQ(), u.lm_ots_generate_signature(lVar.c(), lVar.e(), lVar.a()), lVar.f(), lVar.b());
    }

    public static boolean verifySignature(r rVar, l lVar) {
        s sVar = (s) lVar.getSignature();
        LMSigParameters parameter = sVar.getParameter();
        int h10 = parameter.getH();
        byte[][] y10 = sVar.getY();
        byte[] bArrLm_ots_validate_signature_calculate = u.lm_ots_validate_signature_calculate(lVar);
        int q10 = (1 << h10) + sVar.getQ();
        byte[] i10 = rVar.getI();
        org.bouncycastle.crypto.o oVarD = b.d(parameter);
        int digestSize = oVarD.getDigestSize();
        byte[] bArr = new byte[digestSize];
        oVarD.update(i10, 0, i10.length);
        v.e(q10, oVarD);
        v.d((short) -32126, oVarD);
        oVarD.update(bArrLm_ots_validate_signature_calculate, 0, bArrLm_ots_validate_signature_calculate.length);
        oVarD.doFinal(bArr, 0);
        int i11 = 0;
        while (q10 > 1) {
            if ((q10 & 1) == 1) {
                oVarD.update(i10, 0, i10.length);
                v.e(q10 / 2, oVarD);
                v.d((short) -31869, oVarD);
                byte[] bArr2 = y10[i11];
                oVarD.update(bArr2, 0, bArr2.length);
                oVarD.update(bArr, 0, digestSize);
            } else {
                oVarD.update(i10, 0, i10.length);
                v.e(q10 / 2, oVarD);
                v.d((short) -31869, oVarD);
                oVarD.update(bArr, 0, digestSize);
                byte[] bArr3 = y10[i11];
                oVarD.update(bArr3, 0, bArr3.length);
            }
            oVarD.doFinal(bArr, 0);
            q10 /= 2;
            i11++;
            if (i11 == y10.length && q10 > 1) {
                return false;
            }
        }
        return rVar.b(bArr);
    }

    public static s generateSign(q qVar, byte[] bArr) {
        l lVarGenerateLMSContext = qVar.generateLMSContext();
        lVarGenerateLMSContext.update(bArr, 0, bArr.length);
        return generateSign(lVarGenerateLMSContext);
    }

    public static boolean verifySignature(r rVar, s sVar, byte[] bArr) {
        l lVarA = rVar.a(sVar);
        v.b(bArr, lVarA);
        return verifySignature(rVar, lVarA);
    }

    public static boolean verifySignature(r rVar, byte[] bArr, byte[] bArr2) {
        l lVarGenerateLMSContext = rVar.generateLMSContext(bArr);
        v.b(bArr2, lVarGenerateLMSContext);
        return verifySignature(rVar, lVarGenerateLMSContext);
    }
}
