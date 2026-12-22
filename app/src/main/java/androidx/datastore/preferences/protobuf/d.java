package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f13341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f13342b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f13343c;

    static {
        f13343c = (f13341a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    public static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class b() {
        return f13342b;
    }

    public static boolean c() {
        if (f13341a) {
            return true;
        }
        return (f13342b == null || f13343c) ? false : true;
    }
}
