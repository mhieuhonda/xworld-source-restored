package org.spongycastle.jcajce.provider.symmetric.util;

import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: org.spongycastle.jcajce.provider.symmetric.util.a$a, reason: collision with other inner class name */
    public static class C0517a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f36914a;

        public C0517a(String str) {
            this.f36914a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName(this.f36914a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static Class loadClass(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new C0517a(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
