package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f13334a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y0 f13335b = new z0();

    public static y0 a() {
        return f13334a;
    }

    public static y0 b() {
        return f13335b;
    }

    public static y0 c() {
        if (e1.f13356d) {
            return null;
        }
        try {
            return (y0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
