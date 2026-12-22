package ye;

import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f47941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f47944e;

    public f(String str, int i10, k kVar) {
        jf.a.notNull(str, "Scheme name");
        jf.a.check(i10 > 0 && i10 <= 65535, "Port is invalid");
        jf.a.notNull(kVar, "Socket factory");
        this.f47940a = str.toLowerCase(Locale.ENGLISH);
        this.f47942c = i10;
        if (kVar instanceof g) {
            this.f47943d = true;
            this.f47941b = kVar;
        } else if (kVar instanceof b) {
            this.f47943d = true;
            this.f47941b = new h((b) kVar);
        } else {
            this.f47943d = false;
            this.f47941b = kVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f47940a.equals(fVar.f47940a) && this.f47942c == fVar.f47942c && this.f47943d == fVar.f47943d) {
                return true;
            }
        }
        return false;
    }

    public int getDefaultPort() {
        return this.f47942c;
    }

    public String getName() {
        return this.f47940a;
    }

    public k getSchemeSocketFactory() {
        return this.f47941b;
    }

    @Deprecated
    public m getSocketFactory() {
        k kVar = this.f47941b;
        return kVar instanceof l ? ((l) kVar).getFactory() : this.f47943d ? new d((b) kVar) : new n(kVar);
    }

    public int hashCode() {
        return jf.f.hashCode(jf.f.hashCode(jf.f.hashCode(17, this.f47942c), this.f47940a), this.f47943d);
    }

    public boolean isLayered() {
        return this.f47943d;
    }

    public int resolvePort(int i10) {
        return i10 <= 0 ? this.f47942c : i10;
    }

    public String toString() {
        if (this.f47944e == null) {
            this.f47944e = this.f47940a + kotlinx.serialization.json.internal.b.COLON + Integer.toString(this.f47942c);
        }
        return this.f47944e;
    }

    @Deprecated
    public f(String str, m mVar, int i10) {
        jf.a.notNull(str, "Scheme name");
        jf.a.notNull(mVar, "Socket factory");
        jf.a.check(i10 > 0 && i10 <= 65535, "Port is invalid");
        this.f47940a = str.toLowerCase(Locale.ENGLISH);
        if (mVar instanceof c) {
            this.f47941b = new i((c) mVar);
            this.f47943d = true;
        } else {
            this.f47941b = new l(mVar);
            this.f47943d = false;
        }
        this.f47942c = i10;
    }
}
