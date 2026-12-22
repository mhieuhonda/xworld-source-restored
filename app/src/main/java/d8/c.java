package d8;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f24051b;

    public c(Class<Object> cls, String str) {
        this.f24050a = str;
        this.f24051b = cls;
    }

    public static <T, V> c of(Class<T> cls, Class<V> cls2, String str) {
        return new d(cls, cls2, str);
    }

    public abstract Object get(Object obj);

    public String getName() {
        return this.f24050a;
    }

    public Class<Object> getType() {
        return this.f24051b;
    }

    public boolean isReadOnly() {
        return false;
    }

    public void set(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Property " + getName() + " is read-only");
    }
}
