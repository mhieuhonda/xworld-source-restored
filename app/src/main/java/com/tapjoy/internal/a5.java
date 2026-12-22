package com.tapjoy.internal;

import com.tapjoy.internal.a4;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class a5 extends a4<a5, a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b4<a5> f22336e = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f22338d;

    public static final class a extends a4.a<a5, a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f22339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Long f22340d;

        public a5 b() {
            Long l10;
            String str = this.f22339c;
            if (str != null && (l10 = this.f22340d) != null) {
                return new a5(str, l10, super.a());
            }
            com.tapjoy.internal.a.a(str, "name", this.f22340d, "value");
            throw null;
        }
    }

    public a5(String str, Long l10, x8 x8Var) {
        super(f22336e, x8Var);
        this.f22337c = str;
        this.f22338d = l10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a5)) {
            return false;
        }
        a5 a5Var = (a5) obj;
        return a().equals(a5Var.a()) && this.f22337c.equals(a5Var.f22337c) && this.f22338d.equals(a5Var.f22338d);
    }

    public int hashCode() {
        int i10 = this.f22333b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = this.f22338d.hashCode() + ((this.f22337c.hashCode() + (a().hashCode() * 37)) * 37);
        this.f22333b = iHashCode;
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(", name=");
        sb2.append(this.f22337c);
        sb2.append(", value=");
        sb2.append(this.f22338d);
        StringBuilder sbReplace = sb2.replace(0, 2, "EventValue{");
        sbReplace.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sbReplace.toString();
    }

    public static final class b extends b4<a5> {
        public b() {
            super(z3.LENGTH_DELIMITED, a5.class);
        }

        @Override // com.tapjoy.internal.b4
        public void a(e4 e4Var, a5 a5Var) {
            a5 a5Var2 = a5Var;
            b4.f22397k.a(e4Var, 1, a5Var2.f22337c);
            b4.f22393g.a(e4Var, 2, a5Var2.f22338d);
            e4Var.a(a5Var2.a());
        }

        @Override // com.tapjoy.internal.b4
        public int b(a5 a5Var) {
            a5 a5Var2 = a5Var;
            return a5Var2.a().b() + b4.f22393g.a(2, a5Var2.f22338d) + b4.f22397k.a(1, a5Var2.f22337c);
        }

        @Override // com.tapjoy.internal.b4
        public a5 a(d4 d4Var) throws IOException {
            a aVar = new a();
            long jB = d4Var.b();
            while (true) {
                int iD = d4Var.d();
                if (iD == -1) {
                    d4Var.a(jB);
                    return aVar.b();
                }
                if (iD == 1) {
                    aVar.f22339c = b4.f22397k.a(d4Var);
                } else if (iD != 2) {
                    z3 z3Var = d4Var.f22516h;
                    aVar.a(iD, z3Var, z3Var.a().a(d4Var));
                } else {
                    aVar.f22340d = b4.f22393g.a(d4Var);
                }
            }
        }
    }
}
