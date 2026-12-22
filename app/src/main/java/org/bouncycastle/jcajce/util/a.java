package org.bouncycastle.jcajce.util;

import java.security.Provider;
import java.security.Security;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: loaded from: classes7.dex */
public class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Provider f35461a;

    public a() {
        super(a());
    }

    public static synchronized Provider a() {
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider instanceof BouncyCastleProvider) {
            return provider;
        }
        if (f35461a != null) {
            return f35461a;
        }
        f35461a = new BouncyCastleProvider();
        return f35461a;
    }
}
