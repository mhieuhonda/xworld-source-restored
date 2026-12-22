package org.web3j.crypto;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandom f37286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f37287b;

    static {
        if (a()) {
            new LinuxSecureRandom();
        }
        f37286a = new SecureRandom();
        f37287b = -1;
    }

    public static boolean a() {
        if (f37287b == -1) {
            String property = System.getProperty("java.runtime.name");
            f37287b = (property == null || !property.equals("Android Runtime")) ? 0 : 1;
        }
        return f37287b == 1;
    }

    public static SecureRandom b() {
        return f37286a;
    }
}
