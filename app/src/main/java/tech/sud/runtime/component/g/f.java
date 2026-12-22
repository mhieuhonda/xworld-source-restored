package tech.sud.runtime.component.g;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f46341a = new f("tableDirectory");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f46342b = new f("name");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f46343c;

    private f(String str) {
        this.f46343c = str;
    }

    public static f a(String str) {
        if (str != null) {
            return new f(str);
        }
        throw new IllegalArgumentException("A TrueType font table name must not be null");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f46343c.equals(((f) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f46343c.hashCode();
    }

    public String toString() {
        return this.f46343c;
    }

    public String a() {
        return this.f46343c;
    }
}
