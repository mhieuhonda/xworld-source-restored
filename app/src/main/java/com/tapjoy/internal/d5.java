package com.tapjoy.internal;

import com.tapjoy.internal.a4;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class d5 extends a4<d5, a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b4<d5> f22517f = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22520e;

    public static final class a extends a4.a<d5, a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f22521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f22522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f22523e;

        public d5 b() {
            return new d5(this.f22521c, this.f22522d, this.f22523e, super.a());
        }
    }

    public d5(String str, String str2, String str3) {
        super(f22517f, x8.f23400e);
        this.f22518c = str;
        this.f22519d = str2;
        this.f22520e = str3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d5)) {
            return false;
        }
        d5 d5Var = (d5) obj;
        return a().equals(d5Var.a()) && com.tapjoy.internal.a.b((Object) this.f22518c, (Object) d5Var.f22518c) && com.tapjoy.internal.a.b((Object) this.f22519d, (Object) d5Var.f22519d) && com.tapjoy.internal.a.b((Object) this.f22520e, (Object) d5Var.f22520e);
    }

    public int hashCode() {
        int i10 = this.f22333b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = a().hashCode() * 37;
        String str = this.f22518c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.f22519d;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.f22520e;
        int iHashCode4 = iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        this.f22333b = iHashCode4;
        return iHashCode4;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f22518c != null) {
            sb2.append(", fq7Change=");
            sb2.append(this.f22518c);
        }
        if (this.f22519d != null) {
            sb2.append(", fq30Change=");
            sb2.append(this.f22519d);
        }
        if (this.f22520e != null) {
            sb2.append(", pushId=");
            sb2.append(this.f22520e);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "Meta{");
        sbReplace.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sbReplace.toString();
    }

    public static final class b extends b4<d5> {
        public b() {
            super(z3.LENGTH_DELIMITED, d5.class);
        }

        @Override // com.tapjoy.internal.b4
        public void a(e4 e4Var, d5 d5Var) {
            d5 d5Var2 = d5Var;
            String str = d5Var2.f22518c;
            if (str != null) {
                b4.f22397k.a(e4Var, 1, str);
            }
            String str2 = d5Var2.f22519d;
            if (str2 != null) {
                b4.f22397k.a(e4Var, 2, str2);
            }
            String str3 = d5Var2.f22520e;
            if (str3 != null) {
                b4.f22397k.a(e4Var, 3, str3);
            }
            e4Var.a(d5Var2.a());
        }

        @Override // com.tapjoy.internal.b4
        public int b(d5 d5Var) {
            d5 d5Var2 = d5Var;
            String str = d5Var2.f22518c;
            int iA = str != null ? b4.f22397k.a(1, str) : 0;
            String str2 = d5Var2.f22519d;
            int iA2 = iA + (str2 != null ? b4.f22397k.a(2, str2) : 0);
            String str3 = d5Var2.f22520e;
            return d5Var2.a().b() + iA2 + (str3 != null ? b4.f22397k.a(3, str3) : 0);
        }

        @Override // com.tapjoy.internal.b4
        public d5 a(d4 d4Var) throws IOException {
            a aVar = new a();
            long jB = d4Var.b();
            while (true) {
                int iD = d4Var.d();
                if (iD == -1) {
                    d4Var.a(jB);
                    return aVar.b();
                }
                if (iD == 1) {
                    aVar.f22521c = b4.f22397k.a(d4Var);
                } else if (iD == 2) {
                    aVar.f22522d = b4.f22397k.a(d4Var);
                } else if (iD != 3) {
                    z3 z3Var = d4Var.f22516h;
                    aVar.a(iD, z3Var, z3Var.a().a(d4Var));
                } else {
                    aVar.f22523e = b4.f22397k.a(d4Var);
                }
            }
        }
    }

    public d5(String str, String str2, String str3, x8 x8Var) {
        super(f22517f, x8Var);
        this.f22518c = str;
        this.f22519d = str2;
        this.f22520e = str3;
    }
}
