package uk;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.k;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;
import org.spongycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class e extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f46726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f46727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f46728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f46729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f46730e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BigInteger f46731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BigInteger f46732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BigInteger f46733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BigInteger f46734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s f46735k;

    public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f46735k = null;
        this.f46726a = BigInteger.valueOf(0L);
        this.f46727b = bigInteger;
        this.f46728c = bigInteger2;
        this.f46729d = bigInteger3;
        this.f46730e = bigInteger4;
        this.f46731g = bigInteger5;
        this.f46732h = bigInteger6;
        this.f46733i = bigInteger7;
        this.f46734j = bigInteger8;
    }

    public static e getInstance(y yVar, boolean z10) {
        return getInstance(s.getInstance(yVar, z10));
    }

    public BigInteger getCoefficient() {
        return this.f46734j;
    }

    public BigInteger getExponent1() {
        return this.f46732h;
    }

    public BigInteger getExponent2() {
        return this.f46733i;
    }

    public BigInteger getModulus() {
        return this.f46727b;
    }

    public BigInteger getPrime1() {
        return this.f46730e;
    }

    public BigInteger getPrime2() {
        return this.f46731g;
    }

    public BigInteger getPrivateExponent() {
        return this.f46729d;
    }

    public BigInteger getPublicExponent() {
        return this.f46728c;
    }

    public BigInteger getVersion() {
        return this.f46726a;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        gVar.add(new k(this.f46726a));
        gVar.add(new k(getModulus()));
        gVar.add(new k(getPublicExponent()));
        gVar.add(new k(getPrivateExponent()));
        gVar.add(new k(getPrime1()));
        gVar.add(new k(getPrime2()));
        gVar.add(new k(getExponent1()));
        gVar.add(new k(getExponent2()));
        gVar.add(new k(getCoefficient()));
        s sVar = this.f46735k;
        if (sVar != null) {
            gVar.add(sVar);
        }
        return new d1(gVar);
    }

    public static e getInstance(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(s.getInstance(obj));
        }
        return null;
    }

    public e(s sVar) {
        this.f46735k = null;
        Enumeration objects = sVar.getObjects();
        BigInteger value = ((k) objects.nextElement()).getValue();
        if (value.intValue() != 0 && value.intValue() != 1) {
            throw new IllegalArgumentException("wrong version for RSA private key");
        }
        this.f46726a = value;
        this.f46727b = ((k) objects.nextElement()).getValue();
        this.f46728c = ((k) objects.nextElement()).getValue();
        this.f46729d = ((k) objects.nextElement()).getValue();
        this.f46730e = ((k) objects.nextElement()).getValue();
        this.f46731g = ((k) objects.nextElement()).getValue();
        this.f46732h = ((k) objects.nextElement()).getValue();
        this.f46733i = ((k) objects.nextElement()).getValue();
        this.f46734j = ((k) objects.nextElement()).getValue();
        if (objects.hasMoreElements()) {
            this.f46735k = (s) objects.nextElement();
        }
    }
}
