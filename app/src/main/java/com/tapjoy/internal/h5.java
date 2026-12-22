package com.tapjoy.internal;

import com.tapjoy.internal.a4;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class h5 extends a4<h5, a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b4<h5> f22715d = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f22716c;

    public static final class a extends a4.a<h5, a> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<String> f22717c = com.tapjoy.internal.a.c();

        public h5 b() {
            return new h5(this.f22717c, super.a());
        }
    }

    public h5(List<String> list, x8 x8Var) {
        super(f22715d, x8Var);
        this.f22716c = com.tapjoy.internal.a.a("elements", (List) list);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h5)) {
            return false;
        }
        h5 h5Var = (h5) obj;
        return a().equals(h5Var.a()) && this.f22716c.equals(h5Var.f22716c);
    }

    public int hashCode() {
        int i10 = this.f22333b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = this.f22716c.hashCode() + (a().hashCode() * 37);
        this.f22333b = iHashCode;
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f22716c.isEmpty()) {
            sb2.append(", elements=");
            sb2.append(this.f22716c);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "StringList{");
        sbReplace.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sbReplace.toString();
    }

    public static final class b extends b4<h5> {
        public b() {
            super(z3.LENGTH_DELIMITED, h5.class);
        }

        @Override // com.tapjoy.internal.b4
        public void a(e4 e4Var, h5 h5Var) {
            h5 h5Var2 = h5Var;
            b4.f22397k.a().a(e4Var, 1, h5Var2.f22716c);
            e4Var.a(h5Var2.a());
        }

        @Override // com.tapjoy.internal.b4
        public int b(h5 h5Var) {
            h5 h5Var2 = h5Var;
            return h5Var2.a().b() + b4.f22397k.a().a(1, h5Var2.f22716c);
        }

        @Override // com.tapjoy.internal.b4
        public h5 a(d4 d4Var) throws IOException {
            a aVar = new a();
            long jB = d4Var.b();
            while (true) {
                int iD = d4Var.d();
                if (iD == -1) {
                    d4Var.a(jB);
                    return aVar.b();
                }
                if (iD != 1) {
                    z3 z3Var = d4Var.f22516h;
                    aVar.a(iD, z3Var, z3Var.a().a(d4Var));
                } else {
                    aVar.f22717c.add(b4.f22397k.a(d4Var));
                }
            }
        }
    }
}
