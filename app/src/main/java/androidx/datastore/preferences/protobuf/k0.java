package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f13433a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0 f13434b = new j0();

    public static i0 a() {
        return f13433a;
    }

    public static i0 b() {
        return f13434b;
    }

    public static i0 c() {
        if (e1.f13356d) {
            return null;
        }
        try {
            return (i0) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
