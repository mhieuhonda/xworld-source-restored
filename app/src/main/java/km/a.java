package km;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f30223b;

    public a(String str, String str2) {
        this.f30222a = str;
        this.f30223b = str2;
    }

    public final int a(String str) {
        if (str == null) {
            return 1;
        }
        return str.hashCode();
    }

    public final boolean b(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (aVar != this) {
            return b(this.f30222a, aVar.f30222a) && b(this.f30223b, aVar.f30223b);
        }
        return true;
    }

    public String getName() {
        return this.f30222a;
    }

    public String getValue() {
        return this.f30223b;
    }

    public int hashCode() {
        return a(this.f30222a) + (a(this.f30223b) * 31);
    }
}
