package com.tapjoy.internal;

import com.tapjoy.internal.a4;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class v4 extends a4<v4, a> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b4<v4> f23253g = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f23255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f23257f;

    public static final class a extends a4.a<v4, a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f23258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f23259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f23260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f23261f;

        public v4 b() {
            return new v4(this.f23258c, this.f23259d, this.f23260e, this.f23261f, super.a());
        }
    }

    public v4(String str, Integer num, String str2, String str3, x8 x8Var) {
        super(f23253g, x8Var);
        this.f23254c = str;
        this.f23255d = num;
        this.f23256e = str2;
        this.f23257f = str3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v4)) {
            return false;
        }
        v4 v4Var = (v4) obj;
        return a().equals(v4Var.a()) && com.tapjoy.internal.a.b((Object) this.f23254c, (Object) v4Var.f23254c) && com.tapjoy.internal.a.b(this.f23255d, v4Var.f23255d) && com.tapjoy.internal.a.b((Object) this.f23256e, (Object) v4Var.f23256e) && com.tapjoy.internal.a.b((Object) this.f23257f, (Object) v4Var.f23257f);
    }

    public int hashCode() {
        int i10 = this.f22333b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = a().hashCode() * 37;
        String str = this.f23254c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        Integer num = this.f23255d;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 37;
        String str2 = this.f23256e;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.f23257f;
        int iHashCode5 = iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        this.f22333b = iHashCode5;
        return iHashCode5;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f23254c != null) {
            sb2.append(", pkgVer=");
            sb2.append(this.f23254c);
        }
        if (this.f23255d != null) {
            sb2.append(", pkgRev=");
            sb2.append(this.f23255d);
        }
        if (this.f23256e != null) {
            sb2.append(", installer=");
            sb2.append(this.f23256e);
        }
        if (this.f23257f != null) {
            sb2.append(", store=");
            sb2.append(this.f23257f);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "App{");
        sbReplace.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sbReplace.toString();
    }

    public static final class b extends b4<v4> {
        public b() {
            super(z3.LENGTH_DELIMITED, v4.class);
        }

        @Override // com.tapjoy.internal.b4
        public void a(e4 e4Var, v4 v4Var) {
            v4 v4Var2 = v4Var;
            String str = v4Var2.f23254c;
            if (str != null) {
                b4.f22397k.a(e4Var, 1, str);
            }
            Integer num = v4Var2.f23255d;
            if (num != null) {
                b4.f22391e.a(e4Var, 2, num);
            }
            String str2 = v4Var2.f23256e;
            if (str2 != null) {
                b4.f22397k.a(e4Var, 4, str2);
            }
            String str3 = v4Var2.f23257f;
            if (str3 != null) {
                b4.f22397k.a(e4Var, 5, str3);
            }
            e4Var.a(v4Var2.a());
        }

        @Override // com.tapjoy.internal.b4
        public int b(v4 v4Var) {
            v4 v4Var2 = v4Var;
            String str = v4Var2.f23254c;
            int iA = str != null ? b4.f22397k.a(1, str) : 0;
            Integer num = v4Var2.f23255d;
            int iA2 = iA + (num != null ? b4.f22391e.a(2, num) : 0);
            String str2 = v4Var2.f23256e;
            int iA3 = iA2 + (str2 != null ? b4.f22397k.a(4, str2) : 0);
            String str3 = v4Var2.f23257f;
            return v4Var2.a().b() + iA3 + (str3 != null ? b4.f22397k.a(5, str3) : 0);
        }

        @Override // com.tapjoy.internal.b4
        public v4 a(d4 d4Var) throws IOException {
            a aVar = new a();
            long jB = d4Var.b();
            while (true) {
                int iD = d4Var.d();
                if (iD == -1) {
                    d4Var.a(jB);
                    return aVar.b();
                }
                if (iD == 1) {
                    aVar.f23258c = b4.f22397k.a(d4Var);
                } else if (iD == 2) {
                    aVar.f23259d = b4.f22391e.a(d4Var);
                } else if (iD == 3) {
                    b4.f22397k.a(d4Var);
                } else if (iD == 4) {
                    aVar.f23260e = b4.f22397k.a(d4Var);
                } else if (iD != 5) {
                    z3 z3Var = d4Var.f22516h;
                    aVar.a(iD, z3Var, z3Var.a().a(d4Var));
                } else {
                    aVar.f23261f = b4.f22397k.a(d4Var);
                }
            }
        }
    }
}
