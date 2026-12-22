package wf;

import java.io.IOException;
import java.util.StringTokenizer;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.z1;

/* JADX INFO: loaded from: classes7.dex */
public class p extends org.bouncycastle.asn1.s implements org.bouncycastle.asn1.e {
    public static final int dNSName = 2;
    public static final int directoryName = 4;
    public static final int ediPartyName = 5;
    public static final int iPAddress = 7;
    public static final int otherName = 0;
    public static final int registeredID = 8;
    public static final int rfc822Name = 1;
    public static final int uniformResourceIdentifier = 6;
    public static final int x400Address = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.f f47483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47484b;

    public p(int i10, String str) {
        this.f47484b = i10;
        if (i10 == 1 || i10 == 2 || i10 == 6) {
            this.f47483a = new p1(str);
            return;
        }
        if (i10 == 8) {
            this.f47483a = new org.bouncycastle.asn1.u(str);
            return;
        }
        if (i10 == 4) {
            this.f47483a = new vf.c(str);
            return;
        }
        if (i10 != 7) {
            throw new IllegalArgumentException("can't process String for tag: " + i10);
        }
        byte[] bArrG = g(str);
        if (bArrG == null) {
            throw new IllegalArgumentException("IP Address is invalid");
        }
        this.f47483a = new s1(bArrG);
    }

    public static p getInstance(Object obj) {
        if (obj == null || (obj instanceof p)) {
            return (p) obj;
        }
        if (!(obj instanceof org.bouncycastle.asn1.j0)) {
            if (obj instanceof byte[]) {
                try {
                    return getInstance(org.bouncycastle.asn1.y.fromByteArray((byte[]) obj));
                } catch (IOException unused) {
                    throw new IllegalArgumentException("unable to parse encoded general name");
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        org.bouncycastle.asn1.j0 j0Var = (org.bouncycastle.asn1.j0) obj;
        int tagNo = j0Var.getTagNo();
        switch (tagNo) {
            case 0:
            case 3:
            case 5:
                return new p(tagNo, org.bouncycastle.asn1.b0.getInstance(j0Var, false));
            case 1:
            case 2:
            case 6:
                return new p(tagNo, org.bouncycastle.asn1.n.getInstance(j0Var, false));
            case 4:
                return new p(tagNo, vf.c.getInstance(j0Var, true));
            case 7:
                return new p(tagNo, org.bouncycastle.asn1.v.getInstance(j0Var, false));
            case 8:
                return new p(tagNo, org.bouncycastle.asn1.u.getInstance(j0Var, false));
            default:
                throw new IllegalArgumentException("unknown tag: " + tagNo);
        }
    }

    public final void b(int[] iArr, byte[] bArr, int i10) {
        for (int i11 = 0; i11 != iArr.length; i11++) {
            int i12 = i11 * 2;
            int i13 = iArr[i11];
            bArr[i12 + i10] = (byte) (i13 >> 8);
            bArr[i12 + 1 + i10] = (byte) i13;
        }
    }

    public final void c(String str, byte[] bArr, int i10) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, "./");
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            bArr[i11 + i10] = (byte) Integer.parseInt(stringTokenizer.nextToken());
            i11++;
        }
    }

    public final void d(String str, byte[] bArr, int i10) {
        int i11 = Integer.parseInt(str);
        for (int i12 = 0; i12 != i11; i12++) {
            int i13 = (i12 / 8) + i10;
            bArr[i13] = (byte) (bArr[i13] | (1 << (7 - (i12 % 8))));
        }
    }

    public final int[] e(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ":", true);
        int[] iArr = new int[8];
        if (str.charAt(0) == ':' && str.charAt(1) == ':') {
            stringTokenizer.nextToken();
        }
        int i10 = -1;
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals(":")) {
                iArr[i11] = 0;
                int i12 = i11;
                i11++;
                i10 = i12;
            } else if (strNextToken.indexOf(46) < 0) {
                int i13 = i11 + 1;
                iArr[i11] = Integer.parseInt(strNextToken, 16);
                if (stringTokenizer.hasMoreTokens()) {
                    stringTokenizer.nextToken();
                }
                i11 = i13;
            } else {
                StringTokenizer stringTokenizer2 = new StringTokenizer(strNextToken, v8.a.JWT_DELIMITER);
                int i14 = i11 + 1;
                iArr[i11] = (Integer.parseInt(stringTokenizer2.nextToken()) << 8) | Integer.parseInt(stringTokenizer2.nextToken());
                i11 += 2;
                iArr[i14] = Integer.parseInt(stringTokenizer2.nextToken()) | (Integer.parseInt(stringTokenizer2.nextToken()) << 8);
            }
        }
        if (i11 != 8) {
            int i15 = i11 - i10;
            int i16 = 8 - i15;
            System.arraycopy(iArr, i10, iArr, i16, i15);
            while (i10 != i16) {
                iArr[i10] = 0;
                i10++;
            }
        }
        return iArr;
    }

    public final int[] f(String str) {
        int[] iArr = new int[8];
        int i10 = Integer.parseInt(str);
        for (int i11 = 0; i11 != i10; i11++) {
            int i12 = i11 / 16;
            iArr[i12] = iArr[i12] | (1 << (15 - (i11 % 16)));
        }
        return iArr;
    }

    public final byte[] g(String str) {
        if (org.bouncycastle.util.h.isValidIPv6WithNetmask(str) || org.bouncycastle.util.h.isValidIPv6(str)) {
            int iIndexOf = str.indexOf(47);
            if (iIndexOf < 0) {
                byte[] bArr = new byte[16];
                b(e(str), bArr, 0);
                return bArr;
            }
            byte[] bArr2 = new byte[32];
            b(e(str.substring(0, iIndexOf)), bArr2, 0);
            String strSubstring = str.substring(iIndexOf + 1);
            b(strSubstring.indexOf(58) > 0 ? e(strSubstring) : f(strSubstring), bArr2, 16);
            return bArr2;
        }
        if (!org.bouncycastle.util.h.isValidIPv4WithNetmask(str) && !org.bouncycastle.util.h.isValidIPv4(str)) {
            return null;
        }
        int iIndexOf2 = str.indexOf(47);
        if (iIndexOf2 < 0) {
            byte[] bArr3 = new byte[4];
            c(str, bArr3, 0);
            return bArr3;
        }
        byte[] bArr4 = new byte[8];
        c(str.substring(0, iIndexOf2), bArr4, 0);
        String strSubstring2 = str.substring(iIndexOf2 + 1);
        if (strSubstring2.indexOf(46) > 0) {
            c(strSubstring2, bArr4, 4);
            return bArr4;
        }
        d(strSubstring2, bArr4, 4);
        return bArr4;
    }

    public org.bouncycastle.asn1.f getName() {
        return this.f47483a;
    }

    public int getTagNo() {
        return this.f47484b;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        int i10 = this.f47484b;
        return new z1(i10 == 4, i10, this.f47483a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r3 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            int r1 = r3.f47484b
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            int r1 = r3.f47484b
            r2 = 1
            if (r1 == r2) goto L32
            r2 = 2
            if (r1 == r2) goto L32
            r2 = 4
            if (r1 == r2) goto L27
            r2 = 6
            if (r1 == r2) goto L32
            org.bouncycastle.asn1.f r1 = r3.f47483a
            java.lang.String r1 = r1.toString()
        L23:
            r0.append(r1)
            goto L3d
        L27:
            org.bouncycastle.asn1.f r1 = r3.f47483a
            vf.c r1 = vf.c.getInstance(r1)
            java.lang.String r1 = r1.toString()
            goto L23
        L32:
            org.bouncycastle.asn1.f r1 = r3.f47483a
            org.bouncycastle.asn1.n r1 = org.bouncycastle.asn1.n.getInstance(r1)
            java.lang.String r1 = r1.getString()
            goto L23
        L3d:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wf.p.toString():java.lang.String");
    }

    public p(int i10, org.bouncycastle.asn1.f fVar) {
        this.f47483a = fVar;
        this.f47484b = i10;
    }

    public static p getInstance(org.bouncycastle.asn1.j0 j0Var, boolean z10) {
        if (z10) {
            return getInstance(org.bouncycastle.asn1.j0.getInstance(j0Var, true));
        }
        throw new IllegalArgumentException("choice item must be explicitly tagged");
    }

    public p(vf.c cVar) {
        this.f47483a = cVar;
        this.f47484b = 4;
    }

    public p(k0 k0Var) {
        this.f47483a = vf.c.getInstance(k0Var);
        this.f47484b = 4;
    }
}
