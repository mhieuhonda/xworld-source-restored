package org.bouncycastle.asn1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class m0 extends y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f35036b = new a(m0.class, 23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f35037a;

    public class a extends p0 {
        public a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.p0
        public y d(s1 s1Var) {
            return m0.h(s1Var.getOctets());
        }
    }

    public m0(String str) {
        this.f35037a = Strings.toByteArray(str);
        try {
            getDate();
        } catch (ParseException e10) {
            throw new IllegalArgumentException("invalid date string: " + e10.getMessage());
        }
    }

    public static m0 getInstance(Object obj) {
        if (obj == null || (obj instanceof m0)) {
            return (m0) obj;
        }
        if (obj instanceof f) {
            y aSN1Primitive = ((f) obj).toASN1Primitive();
            if (aSN1Primitive instanceof m0) {
                return (m0) aSN1Primitive;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (m0) f35036b.b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static m0 h(byte[] bArr) {
        return new m0(bArr);
    }

    private boolean i(int i10) {
        byte b10;
        byte[] bArr = this.f35037a;
        return bArr.length > i10 && (b10 = bArr[i10]) >= 48 && b10 <= 57;
    }

    @Override // org.bouncycastle.asn1.y
    public boolean b(y yVar) {
        if (yVar instanceof m0) {
            return org.bouncycastle.util.a.areEqual(this.f35037a, ((m0) yVar).f35037a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public void c(x xVar, boolean z10) {
        xVar.m(z10, 23, this.f35037a);
    }

    @Override // org.bouncycastle.asn1.y
    public final boolean d() {
        return false;
    }

    @Override // org.bouncycastle.asn1.y
    public int e(boolean z10) {
        return x.e(z10, this.f35037a.length);
    }

    public Date getAdjustedDate() throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz", w2.EN_Locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpleDateFormat.parse(getAdjustedTime());
    }

    public String getAdjustedTime() {
        StringBuilder sb2;
        String str;
        String time = getTime();
        if (time.charAt(0) < '5') {
            sb2 = new StringBuilder();
            str = "20";
        } else {
            sb2 = new StringBuilder();
            str = "19";
        }
        sb2.append(str);
        sb2.append(time);
        return sb2.toString();
    }

    public Date getDate() throws ParseException {
        return new SimpleDateFormat("yyMMddHHmmssz", w2.EN_Locale).parse(getTime());
    }

    public String getTime() {
        StringBuilder sb2;
        String strSubstring;
        String strFromByteArray = Strings.fromByteArray(this.f35037a);
        if (strFromByteArray.indexOf(45) >= 0 || strFromByteArray.indexOf(43) >= 0) {
            int iIndexOf = strFromByteArray.indexOf(45);
            if (iIndexOf < 0) {
                iIndexOf = strFromByteArray.indexOf(43);
            }
            if (iIndexOf == strFromByteArray.length() - 3) {
                strFromByteArray = strFromByteArray + "00";
            }
            if (iIndexOf == 10) {
                sb2 = new StringBuilder();
                sb2.append(strFromByteArray.substring(0, 10));
                sb2.append("00GMT");
                sb2.append(strFromByteArray.substring(10, 13));
                sb2.append(":");
                strSubstring = strFromByteArray.substring(13, 15);
            } else {
                sb2 = new StringBuilder();
                sb2.append(strFromByteArray.substring(0, 12));
                sb2.append("GMT");
                sb2.append(strFromByteArray.substring(12, 15));
                sb2.append(":");
                strSubstring = strFromByteArray.substring(15, 17);
            }
        } else if (strFromByteArray.length() == 11) {
            sb2 = new StringBuilder();
            sb2.append(strFromByteArray.substring(0, 10));
            strSubstring = "00GMT+00:00";
        } else {
            sb2 = new StringBuilder();
            sb2.append(strFromByteArray.substring(0, 12));
            strSubstring = "GMT+00:00";
        }
        sb2.append(strSubstring);
        return sb2.toString();
    }

    @Override // org.bouncycastle.asn1.y, org.bouncycastle.asn1.s
    public int hashCode() {
        return org.bouncycastle.util.a.hashCode(this.f35037a);
    }

    public String toString() {
        return Strings.fromByteArray(this.f35037a);
    }

    public m0(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'", w2.EN_Locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.f35037a = Strings.toByteArray(simpleDateFormat.format(date));
    }

    public static m0 getInstance(j0 j0Var, boolean z10) {
        return (m0) f35036b.e(j0Var, z10);
    }

    public m0(Date date, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'", locale);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
        this.f35037a = Strings.toByteArray(simpleDateFormat.format(date));
    }

    public m0(byte[] bArr) {
        if (bArr.length < 2) {
            throw new IllegalArgumentException("UTCTime string too short");
        }
        this.f35037a = bArr;
        if (!i(0) || !i(1)) {
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
    }
}
