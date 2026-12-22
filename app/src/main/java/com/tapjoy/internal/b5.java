package com.tapjoy.internal;

import com.tapjoy.internal.a4;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class b5 extends a4<b5, a> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b4<b5> f22403u = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f22407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f22408g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f22409h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f22410i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f22411j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f22412k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f22413l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f22414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f22415n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f22416o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f22417p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f22418q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f22419r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f22420s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f22421t;

    public static final class a extends a4.a<b5, a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f22422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f22423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f22424e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f22425f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f22426g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f22427h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Integer f22428i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Integer f22429j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Integer f22430k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f22431l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f22432m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f22433n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f22434o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f22435p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public String f22436q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f22437r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public String f22438s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public String f22439t;

        public b5 b() {
            return new b5(this.f22422c, this.f22423d, this.f22424e, this.f22425f, this.f22426g, this.f22427h, this.f22428i, this.f22429j, this.f22430k, this.f22431l, this.f22432m, this.f22433n, this.f22434o, this.f22435p, this.f22436q, this.f22437r, this.f22438s, this.f22439t, super.a());
        }
    }

    public b5(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, Integer num3, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, x8 x8Var) {
        super(f22403u, x8Var);
        this.f22404c = str;
        this.f22405d = str2;
        this.f22406e = str3;
        this.f22407f = str4;
        this.f22408g = str5;
        this.f22409h = str6;
        this.f22410i = num;
        this.f22411j = num2;
        this.f22412k = num3;
        this.f22413l = str7;
        this.f22414m = str8;
        this.f22415n = str9;
        this.f22416o = str10;
        this.f22417p = str11;
        this.f22418q = str12;
        this.f22419r = str13;
        this.f22420s = str14;
        this.f22421t = str15;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b5)) {
            return false;
        }
        b5 b5Var = (b5) obj;
        return a().equals(b5Var.a()) && com.tapjoy.internal.a.b((Object) this.f22404c, (Object) b5Var.f22404c) && com.tapjoy.internal.a.b((Object) this.f22405d, (Object) b5Var.f22405d) && com.tapjoy.internal.a.b((Object) this.f22406e, (Object) b5Var.f22406e) && com.tapjoy.internal.a.b((Object) this.f22407f, (Object) b5Var.f22407f) && com.tapjoy.internal.a.b((Object) this.f22408g, (Object) b5Var.f22408g) && com.tapjoy.internal.a.b((Object) this.f22409h, (Object) b5Var.f22409h) && com.tapjoy.internal.a.b(this.f22410i, b5Var.f22410i) && com.tapjoy.internal.a.b(this.f22411j, b5Var.f22411j) && com.tapjoy.internal.a.b(this.f22412k, b5Var.f22412k) && com.tapjoy.internal.a.b((Object) this.f22413l, (Object) b5Var.f22413l) && com.tapjoy.internal.a.b((Object) this.f22414m, (Object) b5Var.f22414m) && com.tapjoy.internal.a.b((Object) this.f22415n, (Object) b5Var.f22415n) && com.tapjoy.internal.a.b((Object) this.f22416o, (Object) b5Var.f22416o) && com.tapjoy.internal.a.b((Object) this.f22417p, (Object) b5Var.f22417p) && com.tapjoy.internal.a.b((Object) this.f22418q, (Object) b5Var.f22418q) && com.tapjoy.internal.a.b((Object) this.f22419r, (Object) b5Var.f22419r) && com.tapjoy.internal.a.b((Object) this.f22420s, (Object) b5Var.f22420s) && com.tapjoy.internal.a.b((Object) this.f22421t, (Object) b5Var.f22421t);
    }

    public int hashCode() {
        int i10 = this.f22333b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = a().hashCode() * 37;
        String str = this.f22404c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.f22405d;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.f22406e;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 37;
        String str4 = this.f22407f;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 37;
        String str5 = this.f22408g;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 37;
        String str6 = this.f22409h;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 37;
        Integer num = this.f22410i;
        int iHashCode8 = (iHashCode7 + (num != null ? num.hashCode() : 0)) * 37;
        Integer num2 = this.f22411j;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 37;
        Integer num3 = this.f22412k;
        int iHashCode10 = (iHashCode9 + (num3 != null ? num3.hashCode() : 0)) * 37;
        String str7 = this.f22413l;
        int iHashCode11 = (iHashCode10 + (str7 != null ? str7.hashCode() : 0)) * 37;
        String str8 = this.f22414m;
        int iHashCode12 = (iHashCode11 + (str8 != null ? str8.hashCode() : 0)) * 37;
        String str9 = this.f22415n;
        int iHashCode13 = (iHashCode12 + (str9 != null ? str9.hashCode() : 0)) * 37;
        String str10 = this.f22416o;
        int iHashCode14 = (iHashCode13 + (str10 != null ? str10.hashCode() : 0)) * 37;
        String str11 = this.f22417p;
        int iHashCode15 = (iHashCode14 + (str11 != null ? str11.hashCode() : 0)) * 37;
        String str12 = this.f22418q;
        int iHashCode16 = (iHashCode15 + (str12 != null ? str12.hashCode() : 0)) * 37;
        String str13 = this.f22419r;
        int iHashCode17 = (iHashCode16 + (str13 != null ? str13.hashCode() : 0)) * 37;
        String str14 = this.f22420s;
        int iHashCode18 = (iHashCode17 + (str14 != null ? str14.hashCode() : 0)) * 37;
        String str15 = this.f22421t;
        int iHashCode19 = iHashCode18 + (str15 != null ? str15.hashCode() : 0);
        this.f22333b = iHashCode19;
        return iHashCode19;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f22404c != null) {
            sb2.append(", mac=");
            sb2.append(this.f22404c);
        }
        if (this.f22405d != null) {
            sb2.append(", deviceId=");
            sb2.append(this.f22405d);
        }
        if (this.f22406e != null) {
            sb2.append(", deviceMaker=");
            sb2.append(this.f22406e);
        }
        if (this.f22407f != null) {
            sb2.append(", deviceModel=");
            sb2.append(this.f22407f);
        }
        if (this.f22408g != null) {
            sb2.append(", osName=");
            sb2.append(this.f22408g);
        }
        if (this.f22409h != null) {
            sb2.append(", osVer=");
            sb2.append(this.f22409h);
        }
        if (this.f22410i != null) {
            sb2.append(", displayD=");
            sb2.append(this.f22410i);
        }
        if (this.f22411j != null) {
            sb2.append(", displayW=");
            sb2.append(this.f22411j);
        }
        if (this.f22412k != null) {
            sb2.append(", displayH=");
            sb2.append(this.f22412k);
        }
        if (this.f22413l != null) {
            sb2.append(", locale=");
            sb2.append(this.f22413l);
        }
        if (this.f22414m != null) {
            sb2.append(", timezone=");
            sb2.append(this.f22414m);
        }
        if (this.f22415n != null) {
            sb2.append(", pkgId=");
            sb2.append(this.f22415n);
        }
        if (this.f22416o != null) {
            sb2.append(", pkgSign=");
            sb2.append(this.f22416o);
        }
        if (this.f22417p != null) {
            sb2.append(", sdk=");
            sb2.append(this.f22417p);
        }
        if (this.f22418q != null) {
            sb2.append(", countrySim=");
            sb2.append(this.f22418q);
        }
        if (this.f22419r != null) {
            sb2.append(", countryNet=");
            sb2.append(this.f22419r);
        }
        if (this.f22420s != null) {
            sb2.append(", imei=");
            sb2.append(this.f22420s);
        }
        if (this.f22421t != null) {
            sb2.append(", androidId=");
            sb2.append(this.f22421t);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "Info{");
        sbReplace.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sbReplace.toString();
    }

    public static final class b extends b4<b5> {
        public b() {
            super(z3.LENGTH_DELIMITED, b5.class);
        }

        @Override // com.tapjoy.internal.b4
        public void a(e4 e4Var, b5 b5Var) {
            b5 b5Var2 = b5Var;
            String str = b5Var2.f22404c;
            if (str != null) {
                b4.f22397k.a(e4Var, 1, str);
            }
            String str2 = b5Var2.f22405d;
            if (str2 != null) {
                b4.f22397k.a(e4Var, 2, str2);
            }
            String str3 = b5Var2.f22406e;
            if (str3 != null) {
                b4.f22397k.a(e4Var, 3, str3);
            }
            String str4 = b5Var2.f22407f;
            if (str4 != null) {
                b4.f22397k.a(e4Var, 4, str4);
            }
            String str5 = b5Var2.f22408g;
            if (str5 != null) {
                b4.f22397k.a(e4Var, 5, str5);
            }
            String str6 = b5Var2.f22409h;
            if (str6 != null) {
                b4.f22397k.a(e4Var, 6, str6);
            }
            Integer num = b5Var2.f22410i;
            if (num != null) {
                b4.f22391e.a(e4Var, 7, num);
            }
            Integer num2 = b5Var2.f22411j;
            if (num2 != null) {
                b4.f22391e.a(e4Var, 8, num2);
            }
            Integer num3 = b5Var2.f22412k;
            if (num3 != null) {
                b4.f22391e.a(e4Var, 9, num3);
            }
            String str7 = b5Var2.f22413l;
            if (str7 != null) {
                b4.f22397k.a(e4Var, 10, str7);
            }
            String str8 = b5Var2.f22414m;
            if (str8 != null) {
                b4.f22397k.a(e4Var, 11, str8);
            }
            String str9 = b5Var2.f22415n;
            if (str9 != null) {
                b4.f22397k.a(e4Var, 12, str9);
            }
            String str10 = b5Var2.f22416o;
            if (str10 != null) {
                b4.f22397k.a(e4Var, 13, str10);
            }
            String str11 = b5Var2.f22417p;
            if (str11 != null) {
                b4.f22397k.a(e4Var, 14, str11);
            }
            String str12 = b5Var2.f22418q;
            if (str12 != null) {
                b4.f22397k.a(e4Var, 15, str12);
            }
            String str13 = b5Var2.f22419r;
            if (str13 != null) {
                b4.f22397k.a(e4Var, 16, str13);
            }
            String str14 = b5Var2.f22420s;
            if (str14 != null) {
                b4.f22397k.a(e4Var, 17, str14);
            }
            String str15 = b5Var2.f22421t;
            if (str15 != null) {
                b4.f22397k.a(e4Var, 18, str15);
            }
            e4Var.a(b5Var2.a());
        }

        @Override // com.tapjoy.internal.b4
        public int b(b5 b5Var) {
            b5 b5Var2 = b5Var;
            String str = b5Var2.f22404c;
            int iA = str != null ? b4.f22397k.a(1, str) : 0;
            String str2 = b5Var2.f22405d;
            int iA2 = iA + (str2 != null ? b4.f22397k.a(2, str2) : 0);
            String str3 = b5Var2.f22406e;
            int iA3 = iA2 + (str3 != null ? b4.f22397k.a(3, str3) : 0);
            String str4 = b5Var2.f22407f;
            int iA4 = iA3 + (str4 != null ? b4.f22397k.a(4, str4) : 0);
            String str5 = b5Var2.f22408g;
            int iA5 = iA4 + (str5 != null ? b4.f22397k.a(5, str5) : 0);
            String str6 = b5Var2.f22409h;
            int iA6 = iA5 + (str6 != null ? b4.f22397k.a(6, str6) : 0);
            Integer num = b5Var2.f22410i;
            int iA7 = iA6 + (num != null ? b4.f22391e.a(7, num) : 0);
            Integer num2 = b5Var2.f22411j;
            int iA8 = iA7 + (num2 != null ? b4.f22391e.a(8, num2) : 0);
            Integer num3 = b5Var2.f22412k;
            int iA9 = iA8 + (num3 != null ? b4.f22391e.a(9, num3) : 0);
            String str7 = b5Var2.f22413l;
            int iA10 = iA9 + (str7 != null ? b4.f22397k.a(10, str7) : 0);
            String str8 = b5Var2.f22414m;
            int iA11 = iA10 + (str8 != null ? b4.f22397k.a(11, str8) : 0);
            String str9 = b5Var2.f22415n;
            int iA12 = iA11 + (str9 != null ? b4.f22397k.a(12, str9) : 0);
            String str10 = b5Var2.f22416o;
            int iA13 = iA12 + (str10 != null ? b4.f22397k.a(13, str10) : 0);
            String str11 = b5Var2.f22417p;
            int iA14 = iA13 + (str11 != null ? b4.f22397k.a(14, str11) : 0);
            String str12 = b5Var2.f22418q;
            int iA15 = iA14 + (str12 != null ? b4.f22397k.a(15, str12) : 0);
            String str13 = b5Var2.f22419r;
            int iA16 = iA15 + (str13 != null ? b4.f22397k.a(16, str13) : 0);
            String str14 = b5Var2.f22420s;
            int iA17 = iA16 + (str14 != null ? b4.f22397k.a(17, str14) : 0);
            String str15 = b5Var2.f22421t;
            return b5Var2.a().b() + iA17 + (str15 != null ? b4.f22397k.a(18, str15) : 0);
        }

        @Override // com.tapjoy.internal.b4
        public b5 a(d4 d4Var) throws IOException {
            a aVar = new a();
            long jB = d4Var.b();
            while (true) {
                int iD = d4Var.d();
                if (iD != -1) {
                    switch (iD) {
                        case 1:
                            aVar.f22422c = b4.f22397k.a(d4Var);
                            break;
                        case 2:
                            aVar.f22423d = b4.f22397k.a(d4Var);
                            break;
                        case 3:
                            aVar.f22424e = b4.f22397k.a(d4Var);
                            break;
                        case 4:
                            aVar.f22425f = b4.f22397k.a(d4Var);
                            break;
                        case 5:
                            aVar.f22426g = b4.f22397k.a(d4Var);
                            break;
                        case 6:
                            aVar.f22427h = b4.f22397k.a(d4Var);
                            break;
                        case 7:
                            aVar.f22428i = b4.f22391e.a(d4Var);
                            break;
                        case 8:
                            aVar.f22429j = b4.f22391e.a(d4Var);
                            break;
                        case 9:
                            aVar.f22430k = b4.f22391e.a(d4Var);
                            break;
                        case 10:
                            aVar.f22431l = b4.f22397k.a(d4Var);
                            break;
                        case 11:
                            aVar.f22432m = b4.f22397k.a(d4Var);
                            break;
                        case 12:
                            aVar.f22433n = b4.f22397k.a(d4Var);
                            break;
                        case 13:
                            aVar.f22434o = b4.f22397k.a(d4Var);
                            break;
                        case 14:
                            aVar.f22435p = b4.f22397k.a(d4Var);
                            break;
                        case 15:
                            aVar.f22436q = b4.f22397k.a(d4Var);
                            break;
                        case 16:
                            aVar.f22437r = b4.f22397k.a(d4Var);
                            break;
                        case 17:
                            aVar.f22438s = b4.f22397k.a(d4Var);
                            break;
                        case 18:
                            aVar.f22439t = b4.f22397k.a(d4Var);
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
