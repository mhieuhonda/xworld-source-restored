package org.spongycastle.jcajce.util;

import java.security.Provider;
import java.security.Security;
import org.spongycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: loaded from: classes7.dex */
public class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Provider f36915a;

    public a() {
        super(a());
    }

    public static Provider a() {
        if (Security.getProvider("SC") != null) {
            return Security.getProvider("SC");
        }
        if (f36915a != null) {
            return f36915a;
        }
        f36915a = new BouncyCastleProvider();
        return f36915a;
    }
}
