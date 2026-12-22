package org.bouncycastle.pqc.legacy.math.linearalgebra;

import com.facebook.appevents.AppEventsConstants;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36287b;

    public e(int i10) {
        this.f36286a = 0;
        if (i10 >= 32) {
            throw new IllegalArgumentException(" Error: the degree of field is too large ");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException(" Error: the degree of field is non-positive ");
        }
        this.f36286a = i10;
        this.f36287b = n.getIrreduciblePolynomial(i10);
    }

    public static String a(int i10) {
        if (i10 == 0) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
        String str = ((byte) (i10 & 1)) == 1 ? "1" : "";
        int i11 = i10 >>> 1;
        int i12 = 1;
        while (i11 != 0) {
            if (((byte) (i11 & 1)) == 1) {
                str = str + "+x^" + i12;
            }
            i11 >>>= 1;
            i12++;
        }
        return str;
    }

    public int add(int i10, int i11) {
        return i10 ^ i11;
    }

    public String elementToStr(int i10) {
        StringBuilder sb2;
        String str;
        String string = "";
        for (int i11 = 0; i11 < this.f36286a; i11++) {
            if ((((byte) i10) & 1) == 0) {
                sb2 = new StringBuilder();
                str = AppEventsConstants.EVENT_PARAM_VALUE_NO;
            } else {
                sb2 = new StringBuilder();
                str = "1";
            }
            sb2.append(str);
            sb2.append(string);
            string = sb2.toString();
            i10 >>>= 1;
        }
        return string;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof e)) {
            e eVar = (e) obj;
            if (this.f36286a == eVar.f36286a && this.f36287b == eVar.f36287b) {
                return true;
            }
        }
        return false;
    }

    public int exp(int i10, int i11) {
        if (i11 == 0) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i11 < 0) {
            i10 = inverse(i10);
            i11 = -i11;
        }
        int iMult = 1;
        while (i11 != 0) {
            if ((i11 & 1) == 1) {
                iMult = mult(iMult, i10);
            }
            i10 = mult(i10, i10);
            i11 >>>= 1;
        }
        return iMult;
    }

    public int getDegree() {
        return this.f36286a;
    }

    public byte[] getEncoded() {
        return j.I2OSP(this.f36287b);
    }

    public int getPolynomial() {
        return this.f36287b;
    }

    public int getRandomElement(SecureRandom secureRandom) {
        return p.a(secureRandom, 1 << this.f36286a);
    }

    public int getRandomNonZeroElement() {
        return getRandomNonZeroElement(org.bouncycastle.crypto.i.getSecureRandom());
    }

    public int hashCode() {
        return this.f36287b;
    }

    public int inverse(int i10) {
        return exp(i10, (1 << this.f36286a) - 2);
    }

    public boolean isElementOfThisField(int i10) {
        int i11 = this.f36286a;
        return i11 == 31 ? i10 >= 0 : i10 >= 0 && i10 < (1 << i11);
    }

    public int mult(int i10, int i11) {
        return n.modMultiply(i10, i11, this.f36287b);
    }

    public int sqRoot(int i10) {
        for (int i11 = 1; i11 < this.f36286a; i11++) {
            i10 = mult(i10, i10);
        }
        return i10;
    }

    public String toString() {
        return "Finite Field GF(2^" + this.f36286a + ") = GF(2)[X]/<" + a(this.f36287b) + "> ";
    }

    public e(int i10, int i11) {
        this.f36286a = 0;
        if (i10 != n.degree(i11)) {
            throw new IllegalArgumentException(" Error: the degree is not correct");
        }
        if (!n.isIrreducible(i11)) {
            throw new IllegalArgumentException(" Error: given polynomial is reducible");
        }
        this.f36286a = i10;
        this.f36287b = i11;
    }

    public int getRandomNonZeroElement(SecureRandom secureRandom) {
        int iA = p.a(secureRandom, 1 << this.f36286a);
        int i10 = 0;
        while (iA == 0 && i10 < 1048576) {
            iA = p.a(secureRandom, 1 << this.f36286a);
            i10++;
        }
        if (i10 == 1048576) {
            return 1;
        }
        return iA;
    }

    public e(e eVar) {
        this.f36286a = 0;
        this.f36286a = eVar.f36286a;
        this.f36287b = eVar.f36287b;
    }

    public e(byte[] bArr) {
        this.f36286a = 0;
        if (bArr.length != 4) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        int iOS2IP = j.OS2IP(bArr);
        this.f36287b = iOS2IP;
        if (!n.isIrreducible(iOS2IP)) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        this.f36286a = n.degree(this.f36287b);
    }
}
