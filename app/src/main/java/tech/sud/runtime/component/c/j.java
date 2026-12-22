package tech.sud.runtime.component.c;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f46241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static j f46242b;

    private j() {
        f46241a = a(b("android.os.SystemProperties"));
    }

    public static j a() {
        if (f46242b == null) {
            synchronized (j.class) {
                try {
                    if (f46242b == null) {
                        f46242b = new j();
                    }
                } finally {
                }
            }
        }
        return f46242b;
    }

    private Class b(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            tech.sud.runtime.component.h.f.e("SystemProperties", e10.getMessage());
            try {
                return ClassLoader.getSystemClassLoader().loadClass(str);
            } catch (ClassNotFoundException e11) {
                tech.sud.runtime.component.h.f.e("SystemProperties", e11.getMessage());
                return null;
            }
        }
    }

    private Method a(Class cls) {
        if (cls != null) {
            try {
                return cls.getMethod("get", String.class);
            } catch (Exception e10) {
                tech.sud.runtime.component.h.f.e("SystemProperties", e10.getMessage());
            }
        }
        return null;
    }

    public final String a(String str) {
        if (str == null) {
            return "";
        }
        try {
            Method method = f46241a;
            String str2 = (String) (method != null ? method.invoke(null, str) : null);
            if (str2 != null) {
                return str2.trim();
            }
        } catch (Exception unused) {
        }
        return "";
    }
}
