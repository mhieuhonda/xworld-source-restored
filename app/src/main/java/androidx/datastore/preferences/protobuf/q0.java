package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f13498a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o0 f13499b = new p0();

    public static o0 a() {
        return f13498a;
    }

    public static o0 b() {
        return f13499b;
    }

    public static o0 c() {
        if (e1.f13356d) {
            return null;
        }
        try {
            return (o0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
