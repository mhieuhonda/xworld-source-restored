package pi;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f37582b;

    public a(String str, String str2) {
        this.f37581a = str;
        this.f37582b = str2;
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
            return b(this.f37581a, aVar.f37581a) && b(this.f37582b, aVar.f37582b);
        }
        return true;
    }

    public String getName() {
        return this.f37581a;
    }

    public String getValue() {
        return this.f37582b;
    }

    public int hashCode() {
        return a(this.f37581a) + (a(this.f37582b) * 31);
    }
}
