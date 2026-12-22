package bl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import org.spongycastle.asn1.j1;
import org.spongycastle.asn1.u0;

/* JADX INFO: loaded from: classes7.dex */
public class a0 extends org.spongycastle.asn1.m implements org.spongycastle.asn1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.asn1.r f16222a;

    public a0(org.spongycastle.asn1.r rVar) {
        if (!(rVar instanceof org.spongycastle.asn1.a0) && !(rVar instanceof org.spongycastle.asn1.i)) {
            throw new IllegalArgumentException("unknown object passed to Time");
        }
        this.f16222a = rVar;
    }

    public static a0 getInstance(org.spongycastle.asn1.y yVar, boolean z10) {
        return getInstance(yVar.getObject());
    }

    public Date getDate() {
        try {
            org.spongycastle.asn1.r rVar = this.f16222a;
            return rVar instanceof org.spongycastle.asn1.a0 ? ((org.spongycastle.asn1.a0) rVar).getAdjustedDate() : ((org.spongycastle.asn1.i) rVar).getDate();
        } catch (ParseException e10) {
            throw new IllegalStateException("invalid date string: " + e10.getMessage());
        }
    }

    public String getTime() {
        org.spongycastle.asn1.r rVar = this.f16222a;
        return rVar instanceof org.spongycastle.asn1.a0 ? ((org.spongycastle.asn1.a0) rVar).getAdjustedTime() : ((org.spongycastle.asn1.i) rVar).getTime();
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public org.spongycastle.asn1.r toASN1Primitive() {
        return this.f16222a;
    }

    public String toString() {
        return getTime();
    }

    public static a0 getInstance(Object obj) {
        if (obj == null || (obj instanceof a0)) {
            return (a0) obj;
        }
        if (obj instanceof org.spongycastle.asn1.a0) {
            return new a0((org.spongycastle.asn1.a0) obj);
        }
        if (obj instanceof org.spongycastle.asn1.i) {
            return new a0((org.spongycastle.asn1.i) obj);
        }
        throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public a0(Date date) {
        SimpleTimeZone simpleTimeZone = new SimpleTimeZone(0, "Z");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        simpleDateFormat.setTimeZone(simpleTimeZone);
        String str = simpleDateFormat.format(date) + "Z";
        int i10 = Integer.parseInt(str.substring(0, 4));
        if (i10 >= 1950 && i10 <= 2049) {
            this.f16222a = new j1(str.substring(2));
        } else {
            this.f16222a = new u0(str);
        }
    }

    public a0(Date date, Locale locale) {
        SimpleTimeZone simpleTimeZone = new SimpleTimeZone(0, "Z");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", locale);
        simpleDateFormat.setTimeZone(simpleTimeZone);
        String str = simpleDateFormat.format(date) + "Z";
        int i10 = Integer.parseInt(str.substring(0, 4));
        if (i10 >= 1950 && i10 <= 2049) {
            this.f16222a = new j1(str.substring(2));
        } else {
            this.f16222a = new u0(str);
        }
    }
}
