package c7;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f16489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16490b;

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof androidx.core.util.e)) {
            return false;
        }
        androidx.core.util.e eVar = (androidx.core.util.e) obj;
        return a(eVar.first, this.f16489a) && a(eVar.second, this.f16490b);
    }

    public int hashCode() {
        Object obj = this.f16489a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f16490b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public void set(Object obj, Object obj2) {
        this.f16489a = obj;
        this.f16490b = obj2;
    }

    public String toString() {
        return "Pair{" + this.f16489a + " " + this.f16490b + "}";
    }
}
