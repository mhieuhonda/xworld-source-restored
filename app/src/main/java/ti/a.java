package ti;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static Class<?> getClass(String str) throws ClassNotFoundException {
        return Class.forName(str, true, Thread.currentThread().getContextClassLoader());
    }
}
