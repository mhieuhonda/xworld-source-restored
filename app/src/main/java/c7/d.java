package c7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static final d COMPOSITION = new d("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f16484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f16485b;

    public d(String... strArr) {
        this.f16484a = Arrays.asList(strArr);
    }

    public final boolean a() {
        return ((String) this.f16484a.get(r0.size() - 1)).equals("**");
    }

    public d addKey(String str) {
        d dVar = new d(this);
        dVar.f16484a.add(str);
        return dVar;
    }

    public final boolean b(String str) {
        return "__container".equals(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            d dVar = (d) obj;
            if (!this.f16484a.equals(dVar.f16484a)) {
                return false;
            }
            e eVar = this.f16485b;
            e eVar2 = dVar.f16485b;
            if (eVar != null) {
                return eVar.equals(eVar2);
            }
            if (eVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public boolean fullyResolvesTo(String str, int i10) {
        if (i10 >= this.f16484a.size()) {
            return false;
        }
        boolean z10 = i10 == this.f16484a.size() - 1;
        String str2 = (String) this.f16484a.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.f16484a.size() + (-2) && a())) && (str2.equals(str) || str2.equals(Marker.ANY_MARKER));
        }
        if (!z10 && ((String) this.f16484a.get(i10 + 1)).equals(str)) {
            return i10 == this.f16484a.size() + (-2) || (i10 == this.f16484a.size() + (-3) && a());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.f16484a.size() - 1) {
            return false;
        }
        return ((String) this.f16484a.get(i11)).equals(str);
    }

    public e getResolvedElement() {
        return this.f16485b;
    }

    public int hashCode() {
        int iHashCode = this.f16484a.hashCode() * 31;
        e eVar = this.f16485b;
        return iHashCode + (eVar != null ? eVar.hashCode() : 0);
    }

    public int incrementDepthBy(String str, int i10) {
        if (b(str)) {
            return 0;
        }
        if (((String) this.f16484a.get(i10)).equals("**")) {
            return (i10 != this.f16484a.size() - 1 && ((String) this.f16484a.get(i10 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public String keysToString() {
        return this.f16484a.toString();
    }

    public boolean matches(String str, int i10) {
        if (b(str)) {
            return true;
        }
        if (i10 >= this.f16484a.size()) {
            return false;
        }
        return ((String) this.f16484a.get(i10)).equals(str) || ((String) this.f16484a.get(i10)).equals("**") || ((String) this.f16484a.get(i10)).equals(Marker.ANY_MARKER);
    }

    public boolean propagateToChildren(String str, int i10) {
        return "__container".equals(str) || i10 < this.f16484a.size() - 1 || ((String) this.f16484a.get(i10)).equals("**");
    }

    public d resolve(e eVar) {
        d dVar = new d(this);
        dVar.f16485b = eVar;
        return dVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f16484a);
        sb2.append(",resolved=");
        sb2.append(this.f16485b != null);
        sb2.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sb2.toString();
    }

    public d(d dVar) {
        this.f16484a = new ArrayList(dVar.f16484a);
        this.f16485b = dVar.f16485b;
    }
}
