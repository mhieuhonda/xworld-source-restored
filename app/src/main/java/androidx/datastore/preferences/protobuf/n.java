package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f13477a = c();

    public static final o a(String str) {
        Class cls = f13477a;
        if (cls == null) {
            return null;
        }
        try {
            return (o) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean b(o oVar) {
        Class cls;
        return (e1.f13356d || (cls = f13477a) == null || !cls.isAssignableFrom(oVar.getClass())) ? false : true;
    }

    public static Class c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static o create() {
        o oVarA = a("newInstance");
        return oVarA != null ? oVarA : new o();
    }

    public static o createEmpty() {
        o oVarA = a("getEmptyRegistry");
        return oVarA != null ? oVarA : o.f13485d;
    }
}
