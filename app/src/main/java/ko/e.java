package ko;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30244c;

    public e(String str, Object obj) {
        this(str, obj, false);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            return ((e) obj).getKey().equals(getKey());
        }
        return false;
    }

    public String getKey() {
        return this.f30242a;
    }

    public Object getValue() {
        return this.f30243b;
    }

    public int hashCode() {
        return this.f30242a.hashCode();
    }

    public boolean isEncoded() {
        return this.f30244c;
    }

    public e(String str, Object obj, boolean z10) {
        this.f30242a = str;
        this.f30243b = obj;
        this.f30244c = z10;
    }
}
