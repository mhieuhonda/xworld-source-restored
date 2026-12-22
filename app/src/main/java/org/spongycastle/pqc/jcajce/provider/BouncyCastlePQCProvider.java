package org.spongycastle.pqc.jcajce.provider;

import bl.x;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import org.spongycastle.asn1.n;
import uk.d;

/* JADX INFO: loaded from: classes7.dex */
public class BouncyCastlePQCProvider extends Provider implements nl.a {
    private static final String ALGORITHM_PACKAGE = "org.spongycastle.pqc.jcajce.provider.";
    public static final nl.b CONFIGURATION = null;
    public static String PROVIDER_NAME = "BCPQC";
    private static String info = "BouncyCastle Post-Quantum Security Provider v1.58";
    private static final Map keyInfoConverters = new HashMap();
    private static final String[] ALGORITHMS = {"Rainbow", "McEliece", "SPHINCS", "NH", "XMSS"};

    public class a implements PrivilegedAction {
        public a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            BouncyCastlePQCProvider.this.setup();
            return null;
        }
    }

    public static class b implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f37193a;

        public b(String str) {
            this.f37193a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName(this.f37193a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public BouncyCastlePQCProvider() {
        super(PROVIDER_NAME, 1.58d, info);
        AccessController.doPrivileged(new a());
    }

    private static ol.b getAsymmetricKeyInfoConverter(n nVar) {
        ol.b bVar;
        Map map = keyInfoConverters;
        synchronized (map) {
            bVar = (ol.b) map.get(nVar);
        }
        return bVar;
    }

    public static PrivateKey getPrivateKey(d dVar) throws IOException {
        ol.b asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(dVar.getPrivateKeyAlgorithm().getAlgorithm());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.generatePrivate(dVar);
    }

    public static PublicKey getPublicKey(x xVar) throws IOException {
        ol.b asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(xVar.getAlgorithm().getAlgorithm());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.generatePublic(xVar);
    }

    private void loadAlgorithms(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            Class clsLoadClass = loadClass(BouncyCastlePQCProvider.class, str + strArr[i10] + "$Mappings");
            if (clsLoadClass != null) {
                try {
                    ((ol.a) clsLoadClass.newInstance()).configure(this);
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i10] + "$Mappings : " + e10);
                }
            }
        }
    }

    public static Class loadClass(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new b(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setup() {
        loadAlgorithms(ALGORITHM_PACKAGE, ALGORITHMS);
    }

    @Override // nl.a
    public void addAlgorithm(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + str + ") found");
    }

    @Override // nl.a
    public void addAttributes(String str, Map<String, String> map) {
        for (String str2 : map.keySet()) {
            String str3 = str + " " + str2;
            if (containsKey(str3)) {
                throw new IllegalStateException("duplicate provider attribute key (" + str3 + ") found");
            }
            put(str3, map.get(str2));
        }
    }

    @Override // nl.a
    public void addKeyInfoConverter(n nVar, ol.b bVar) {
        Map map = keyInfoConverters;
        synchronized (map) {
            map.put(nVar, bVar);
        }
    }

    @Override // nl.a
    public boolean hasAlgorithm(String str, String str2) {
        if (containsKey(str + v8.a.JWT_DELIMITER + str2)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Alg.Alias.");
        sb2.append(str);
        sb2.append(v8.a.JWT_DELIMITER);
        sb2.append(str2);
        return containsKey(sb2.toString());
    }

    @Override // nl.a
    public void setParameter(String str, Object obj) {
        synchronized (CONFIGURATION) {
        }
    }

    @Override // nl.a
    public void addAlgorithm(String str, n nVar, String str2) {
        if (containsKey(str + v8.a.JWT_DELIMITER + str2)) {
            addAlgorithm(str + v8.a.JWT_DELIMITER + nVar, str2);
            addAlgorithm(str + ".OID." + nVar, str2);
            return;
        }
        throw new IllegalStateException("primary key (" + str + v8.a.JWT_DELIMITER + str2 + ") not found");
    }
}
