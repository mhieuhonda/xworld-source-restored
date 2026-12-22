package com.tapjoy.internal;

import com.tapjoy.internal.a4;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class e5 extends a4<e5, a> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b4<e5> f22575q = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f22577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Double f22578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f22579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f22580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f22581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f22582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f22583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f22584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Long f22585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f22586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f22587n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f22588o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f22589p;

    public static final class a extends a4.a<e5, a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f22590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f22591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Double f22592e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f22593f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f22594g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f22595h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f22596i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f22597j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Integer f22598k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Long f22599l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f22600m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f22601n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f22602o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f22603p;

        public e5 b() {
            String str = this.f22590c;
            if (str != null) {
                return new e5(str, this.f22591d, this.f22592e, this.f22593f, this.f22594g, this.f22595h, this.f22596i, this.f22597j, this.f22598k, this.f22599l, this.f22600m, this.f22601n, this.f22602o, this.f22603p, super.a());
            }
            com.tapjoy.internal.a.a(str, "productId");
            throw null;
        }
    }

    public e5(String str, Integer num, Double d10, String str2, String str3, String str4, String str5, String str6, Integer num2, Long l10, String str7, String str8, String str9, String str10, x8 x8Var) {
        super(f22575q, x8Var);
        this.f22576c = str;
        this.f22577d = num;
        this.f22578e = d10;
        this.f22579f = str2;
        this.f22580g = str3;
        this.f22581h = str4;
        this.f22582i = str5;
        this.f22583j = str6;
        this.f22584k = num2;
        this.f22585l = l10;
        this.f22586m = str7;
        this.f22587n = str8;
        this.f22588o = str9;
        this.f22589p = str10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e5)) {
            return false;
        }
        e5 e5Var = (e5) obj;
        return a().equals(e5Var.a()) && this.f22576c.equals(e5Var.f22576c) && com.tapjoy.internal.a.b(this.f22577d, e5Var.f22577d) && com.tapjoy.internal.a.b(this.f22578e, e5Var.f22578e) && com.tapjoy.internal.a.b((Object) this.f22579f, (Object) e5Var.f22579f) && com.tapjoy.internal.a.b((Object) this.f22580g, (Object) e5Var.f22580g) && com.tapjoy.internal.a.b((Object) this.f22581h, (Object) e5Var.f22581h) && com.tapjoy.internal.a.b((Object) this.f22582i, (Object) e5Var.f22582i) && com.tapjoy.internal.a.b((Object) this.f22583j, (Object) e5Var.f22583j) && com.tapjoy.internal.a.b(this.f22584k, e5Var.f22584k) && com.tapjoy.internal.a.b(this.f22585l, e5Var.f22585l) && com.tapjoy.internal.a.b((Object) this.f22586m, (Object) e5Var.f22586m) && com.tapjoy.internal.a.b((Object) this.f22587n, (Object) e5Var.f22587n) && com.tapjoy.internal.a.b((Object) this.f22588o, (Object) e5Var.f22588o) && com.tapjoy.internal.a.b((Object) this.f22589p, (Object) e5Var.f22589p);
    }

    public int hashCode() {
        int i10 = this.f22333b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (this.f22576c.hashCode() + (a().hashCode() * 37)) * 37;
        Integer num = this.f22577d;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 37;
        Double d10 = this.f22578e;
        int iHashCode3 = (iHashCode2 + (d10 != null ? d10.hashCode() : 0)) * 37;
        String str = this.f22579f;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.f22580g;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.f22581h;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 37;
        String str4 = this.f22582i;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 37;
        String str5 = this.f22583j;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 37;
        Integer num2 = this.f22584k;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 37;
        Long l10 = this.f22585l;
        int iHashCode10 = (iHashCode9 + (l10 != null ? l10.hashCode() : 0)) * 37;
        String str6 = this.f22586m;
        int iHashCode11 = (iHashCode10 + (str6 != null ? str6.hashCode() : 0)) * 37;
        String str7 = this.f22587n;
        int iHashCode12 = (iHashCode11 + (str7 != null ? str7.hashCode() : 0)) * 37;
        String str8 = this.f22588o;
        int iHashCode13 = (iHashCode12 + (str8 != null ? str8.hashCode() : 0)) * 37;
        String str9 = this.f22589p;
        int iHashCode14 = iHashCode13 + (str9 != null ? str9.hashCode() : 0);
        this.f22333b = iHashCode14;
        return iHashCode14;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(", productId=");
        sb2.append(this.f22576c);
        if (this.f22577d != null) {
            sb2.append(", productQuantity=");
            sb2.append(this.f22577d);
        }
        if (this.f22578e != null) {
            sb2.append(", productPrice=");
            sb2.append(this.f22578e);
        }
        if (this.f22579f != null) {
            sb2.append(", productPriceCurrency=");
            sb2.append(this.f22579f);
        }
        if (this.f22580g != null) {
            sb2.append(", productType=");
            sb2.append(this.f22580g);
        }
        if (this.f22581h != null) {
            sb2.append(", productTitle=");
            sb2.append(this.f22581h);
        }
        if (this.f22582i != null) {
            sb2.append(", productDescription=");
            sb2.append(this.f22582i);
        }
        if (this.f22583j != null) {
            sb2.append(", transactionId=");
            sb2.append(this.f22583j);
        }
        if (this.f22584k != null) {
            sb2.append(", transactionState=");
            sb2.append(this.f22584k);
        }
        if (this.f22585l != null) {
            sb2.append(", transactionDate=");
            sb2.append(this.f22585l);
        }
        if (this.f22586m != null) {
            sb2.append(", campaignId=");
            sb2.append(this.f22586m);
        }
        if (this.f22587n != null) {
            sb2.append(", currencyPrice=");
            sb2.append(this.f22587n);
        }
        if (this.f22588o != null) {
            sb2.append(", receipt=");
            sb2.append(this.f22588o);
        }
        if (this.f22589p != null) {
            sb2.append(", signature=");
            sb2.append(this.f22589p);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "Purchase{");
        sbReplace.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sbReplace.toString();
    }

    public static final class b extends b4<e5> {
        public b() {
            super(z3.LENGTH_DELIMITED, e5.class);
        }

        @Override // com.tapjoy.internal.b4
        public void a(e4 e4Var, e5 e5Var) {
            e5 e5Var2 = e5Var;
            b4<String> b4Var = b4.f22397k;
            b4Var.a(e4Var, 1, e5Var2.f22576c);
            Integer num = e5Var2.f22577d;
            if (num != null) {
                b4.f22391e.a(e4Var, 2, num);
            }
            Double d10 = e5Var2.f22578e;
            if (d10 != null) {
                b4.f22396j.a(e4Var, 3, d10);
            }
            String str = e5Var2.f22579f;
            if (str != null) {
                b4Var.a(e4Var, 4, str);
            }
            String str2 = e5Var2.f22580g;
            if (str2 != null) {
                b4Var.a(e4Var, 5, str2);
            }
            String str3 = e5Var2.f22581h;
            if (str3 != null) {
                b4Var.a(e4Var, 6, str3);
            }
            String str4 = e5Var2.f22582i;
            if (str4 != null) {
                b4Var.a(e4Var, 7, str4);
            }
            String str5 = e5Var2.f22583j;
            if (str5 != null) {
                b4Var.a(e4Var, 8, str5);
            }
            Integer num2 = e5Var2.f22584k;
            if (num2 != null) {
                b4.f22391e.a(e4Var, 9, num2);
            }
            Long l10 = e5Var2.f22585l;
            if (l10 != null) {
                b4.f22393g.a(e4Var, 10, l10);
            }
            String str6 = e5Var2.f22586m;
            if (str6 != null) {
                b4Var.a(e4Var, 11, str6);
            }
            String str7 = e5Var2.f22587n;
            if (str7 != null) {
                b4Var.a(e4Var, 12, str7);
            }
            String str8 = e5Var2.f22588o;
            if (str8 != null) {
                b4Var.a(e4Var, 13, str8);
            }
            String str9 = e5Var2.f22589p;
            if (str9 != null) {
                b4Var.a(e4Var, 14, str9);
            }
            e4Var.a(e5Var2.a());
        }

        @Override // com.tapjoy.internal.b4
        public int b(e5 e5Var) {
            e5 e5Var2 = e5Var;
            b4<String> b4Var = b4.f22397k;
            int iA = b4Var.a(1, e5Var2.f22576c);
            Integer num = e5Var2.f22577d;
            int iA2 = iA + (num != null ? b4.f22391e.a(2, num) : 0);
            Double d10 = e5Var2.f22578e;
            int iA3 = iA2 + (d10 != null ? b4.f22396j.a(3, d10) : 0);
            String str = e5Var2.f22579f;
            int iA4 = iA3 + (str != null ? b4Var.a(4, str) : 0);
            String str2 = e5Var2.f22580g;
            int iA5 = iA4 + (str2 != null ? b4Var.a(5, str2) : 0);
            String str3 = e5Var2.f22581h;
            int iA6 = iA5 + (str3 != null ? b4Var.a(6, str3) : 0);
            String str4 = e5Var2.f22582i;
            int iA7 = iA6 + (str4 != null ? b4Var.a(7, str4) : 0);
            String str5 = e5Var2.f22583j;
            int iA8 = iA7 + (str5 != null ? b4Var.a(8, str5) : 0);
            Integer num2 = e5Var2.f22584k;
            int iA9 = iA8 + (num2 != null ? b4.f22391e.a(9, num2) : 0);
            Long l10 = e5Var2.f22585l;
            int iA10 = iA9 + (l10 != null ? b4.f22393g.a(10, l10) : 0);
            String str6 = e5Var2.f22586m;
            int iA11 = iA10 + (str6 != null ? b4Var.a(11, str6) : 0);
            String str7 = e5Var2.f22587n;
            int iA12 = iA11 + (str7 != null ? b4Var.a(12, str7) : 0);
            String str8 = e5Var2.f22588o;
            int iA13 = iA12 + (str8 != null ? b4Var.a(13, str8) : 0);
            String str9 = e5Var2.f22589p;
            return e5Var2.a().b() + iA13 + (str9 != null ? b4Var.a(14, str9) : 0);
        }

        @Override // com.tapjoy.internal.b4
        public e5 a(d4 d4Var) throws IOException {
            a aVar = new a();
            long jB = d4Var.b();
            while (true) {
                int iD = d4Var.d();
                if (iD != -1) {
                    switch (iD) {
                        case 1:
                            aVar.f22590c = b4.f22397k.a(d4Var);
                            break;
                        case 2:
                            aVar.f22591d = b4.f22391e.a(d4Var);
                            break;
                        case 3:
                            aVar.f22592e = b4.f22396j.a(d4Var);
                            break;
                        case 4:
                            aVar.f22593f = b4.f22397k.a(d4Var);
                            break;
                        case 5:
                            aVar.f22594g = b4.f22397k.a(d4Var);
                            break;
                        case 6:
                            aVar.f22595h = b4.f22397k.a(d4Var);
                            break;
                        case 7:
                            aVar.f22596i = b4.f22397k.a(d4Var);
                            break;
                        case 8:
                            aVar.f22597j = b4.f22397k.a(d4Var);
                            break;
                        case 9:
                            aVar.f22598k = b4.f22391e.a(d4Var);
                            break;
                        case 10:
                            aVar.f22599l = b4.f22393g.a(d4Var);
                            break;
                        case 11:
                            aVar.f22600m = b4.f22397k.a(d4Var);
                            break;
                        case 12:
                            aVar.f22601n = b4.f22397k.a(d4Var);
                            break;
                        case 13:
                            aVar.f22602o = b4.f22397k.a(d4Var);
                            break;
                        case 14:
                            aVar.f22603p = b4.f22397k.a(d4Var);
                            break;
                        default:
                            z3 z3Var = d4Var.f22516h;
                            aVar.a(iD, z3Var, z3Var.a().a(d4Var));
                            break;
                    }
                } else {
                    d4Var.a(jB);
                    return aVar.b();
                }
            }
        }
    }
}
