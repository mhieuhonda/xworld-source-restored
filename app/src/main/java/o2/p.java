package o2;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class p {
    public static Class e(q qVar) {
        return (Class) qVar.retrieveOption(q.OPTION_TARGET_CLASS);
    }

    public static Class f(q qVar, Class cls) {
        return (Class) qVar.retrieveOption(q.OPTION_TARGET_CLASS, cls);
    }

    public static String g(q qVar) {
        return (String) qVar.retrieveOption(q.OPTION_TARGET_NAME);
    }

    public static String h(q qVar, String str) {
        return (String) qVar.retrieveOption(q.OPTION_TARGET_NAME, str);
    }
}
