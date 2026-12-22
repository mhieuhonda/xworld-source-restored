package org.spongycastle.pqc.math.linearalgebra;

import com.facebook.appevents.AppEventsConstants;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37202b;

    public e(int i10) {
        this.f37201a = 0;
        if (i10 >= 32) {
            throw new IllegalArgumentException(" Error: the degree of field is too large ");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException(" Error: the degree of field is non-positive ");
        }
        this.f37201a = i10;
        this.f37202b = n.getIrreduciblePolynomial(i10);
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
        String str = "";
        for (int i11 = 0; i11 < this.f37201a; i11++) {
            str = (((byte) i10) & 1) == 0 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + str : "1" + str;
            i10 >>>= 1;
        }
        return str;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof e)) {
            e eVar = (e) obj;
            if (this.f37201a == eVar.f37201a && this.f37202b == eVar.f37202b) {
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
        return this.f37201a;
    }

    public byte[] getEncoded() {
        return j.I2OSP(this.f37202b);
    }

    public int getPolynomial() {
        return this.f37202b;
    }

    public int getRandomElement(SecureRandom secureRandom) {
        return p.a(secureRandom, 1 << this.f37201a);
    }

    public int getRandomNonZeroElement() {
        return getRandomNonZeroElement(new SecureRandom());
    }

    public int hashCode() {
        return this.f37202b;
    }

    public int inverse(int i10) {
        return exp(i10, (1 << this.f37201a) - 2);
    }

    public boolean isElementOfThisField(int i10) {
        int i11 = this.f37201a;
        return i11 == 31 ? i10 >= 0 : i10 >= 0 && i10 < (1 << i11);
    }

    public int mult(int i10, int i11) {
        return n.modMultiply(i10, i11, this.f37202b);
    }

    public int sqRoot(int i10) {
        for (int i11 = 1; i11 < this.f37201a; i11++) {
            i10 = mult(i10, i10);
        }
        return i10;
    }

    public String toString() {
        return "Finite Field GF(2^" + this.f37201a + ") = GF(2)[X]/<" + a(this.f37202b) + "> ";
    }

    public int getRandomNonZeroElement(SecureRandom secureRandom) {
        int iA = p.a(secureRandom, 1 << this.f37201a);
        int i10 = 0;
        while (iA == 0 && i10 < 1048576) {
            iA = p.a(secureRandom, 1 << this.f37201a);
            i10++;
        }
        if (i10 == 1048576) {
            return 1;
        }
        return iA;
    }

    public e(int i10, int i11) {
        this.f37201a = 0;
        if (i10 == n.degree(i11)) {
            if (n.isIrreducible(i11)) {
                this.f37201a = i10;
                this.f37202b = i11;
                return;
            }
            throw new IllegalArgumentException(" Error: given polynomial is reducible");
        }
        throw new IllegalArgumentException(" Error: the degree is not correct");
    }

    public e(byte[] bArr) {
        this.f37201a = 0;
        if (bArr.length == 4) {
            int iOS2IP = j.OS2IP(bArr);
            this.f37202b = iOS2IP;
            if (n.isIrreducible(iOS2IP)) {
                this.f37201a = n.degree(this.f37202b);
                return;
            }
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        throw new IllegalArgumentException("byte array is not an encoded finite field");
    }

    public e(e eVar) {
        this.f37201a = 0;
        this.f37201a = eVar.f37201a;
        this.f37202b = eVar.f37202b;
    }
}
