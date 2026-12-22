package org.bouncycastle.pqc.jcajce.provider;

import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.u;
import qf.d;
import wf.d0;

/* JADX INFO: loaded from: classes7.dex */
public class BouncyCastlePQCProvider extends Provider implements yg.a {
    private static final String ALGORITHM_PACKAGE = "org.bouncycastle.pqc.jcajce.provider.";
    public static final yg.b CONFIGURATION = null;
    public static String PROVIDER_NAME = "BCPQC";
    private static String info = "BouncyCastle Post-Quantum Security Provider v1.78.1";
    private static final Map keyInfoConverters = new HashMap();
    private static final String[] ALGORITHMS = {"SPHINCS", "LMS", "NH", "XMSS", "SPHINCSPlus", "CMCE", "Frodo", "SABER", "Picnic", "NTRU", "Falcon", "Kyber", "Dilithium", "NTRUPrime", "BIKE", "HQC", "Rainbow"};

    public class a implements PrivilegedAction {
        public a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            BouncyCastlePQCProvider.this.setup();
            return null;
        }
    }

    public class b implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f36281a;

        public b(String str) {
            this.f36281a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName(this.f36281a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public BouncyCastlePQCProvider() {
        super(PROVIDER_NAME, 1.7801d, info);
        AccessController.doPrivileged(new a());
    }

    private static zg.b getAsymmetricKeyInfoConverter(u uVar) {
        zg.b bVar;
        Map map = keyInfoConverters;
        synchronized (map) {
            bVar = (zg.b) map.get(uVar);
        }
        return bVar;
    }

    public static PrivateKey getPrivateKey(d dVar) throws IOException {
        zg.b asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(dVar.getPrivateKeyAlgorithm().getAlgorithm());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.generatePrivate(dVar);
    }

    public static PublicKey getPublicKey(d0 d0Var) throws IOException {
        zg.b asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(d0Var.getAlgorithm().getAlgorithm());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.generatePublic(d0Var);
    }

    private void loadAlgorithms(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            Class clsLoadClass = loadClass(BouncyCastlePQCProvider.class, str + strArr[i10] + "$Mappings");
            if (clsLoadClass != null) {
                try {
                    ((zg.a) clsLoadClass.newInstance()).configure(this);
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

    @Override // yg.a
    public void addAlgorithm(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + str + ") found");
    }

    @Override // yg.a
    public void addAttributes(String str, Map<String, String> map) {
        for (String str2 : map.keySet()) {
            String str3 = str + " " + str2;
            if (containsKey(str3)) {
                throw new IllegalStateException("duplicate provider attribute key (" + str3 + ") found");
            }
            put(str3, map.get(str2));
        }
    }

    @Override // yg.a
    public void addKeyInfoConverter(u uVar, zg.b bVar) {
        Map map = keyInfoConverters;
        synchronized (map) {
            map.put(uVar, bVar);
        }
    }

    @Override // yg.a
    public zg.b getKeyInfoConverter(u uVar) {
        return (zg.b) keyInfoConverters.get(uVar);
    }

    @Override // yg.a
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

    @Override // yg.a
    public void setParameter(String str, Object obj) {
        synchronized (CONFIGURATION) {
        }
    }

    @Override // yg.a
    public void addAlgorithm(String str, String str2, Map<String, String> map) {
        addAlgorithm(str, str2);
        addAttributes(str, map);
    }

    @Override // yg.a
    public void addAlgorithm(String str, u uVar, String str2) {
        if (!containsKey(str + v8.a.JWT_DELIMITER + str2)) {
            throw new IllegalStateException("primary key (" + str + v8.a.JWT_DELIMITER + str2 + ") not found");
        }
        addAlgorithm(str + v8.a.JWT_DELIMITER + uVar, str2);
        addAlgorithm(str + ".OID." + uVar, str2);
    }

    @Override // yg.a
    public void addAlgorithm(String str, u uVar, String str2, Map<String, String> map) {
        addAlgorithm(str, uVar, str2);
        addAttributes(str + v8.a.JWT_DELIMITER + uVar, map);
        addAttributes(str + ".OID." + uVar, map);
    }
}
