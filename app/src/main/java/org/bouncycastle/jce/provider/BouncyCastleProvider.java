package org.bouncycastle.jce.provider;

import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bouncycastle.crypto.CryptoServiceConstraintsException;
import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public final class BouncyCastleProvider extends Provider implements yg.a {
    private static final String ASYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.asymmetric.";
    private static final String DIGEST_PACKAGE = "org.bouncycastle.jcajce.provider.digest.";
    private static final String KEYSTORE_PACKAGE = "org.bouncycastle.jcajce.provider.keystore.";
    private static final String SECURE_RANDOM_PACKAGE = "org.bouncycastle.jcajce.provider.drbg.";
    private static final String SYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.symmetric.";
    private Map<String, Provider.Service> serviceMap;
    private static final Logger LOG = Logger.getLogger(BouncyCastleProvider.class.getName());
    private static String info = "BouncyCastle Security Provider v1.78.1";
    public static final yg.b CONFIGURATION = new org.bouncycastle.jce.provider.a();
    private static final Map keyInfoConverters = new HashMap();
    private static final Class revChkClass = org.bouncycastle.jcajce.provider.symmetric.util.a.loadClass(BouncyCastleProvider.class, "java.security.cert.PKIXRevocationChecker");
    private static final String[] SYMMETRIC_GENERIC = {"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};
    private static final String[] SYMMETRIC_MACS = {"SipHash", "SipHash128", "Poly1305"};
    private static final org.bouncycastle.crypto.g[] SYMMETRIC_CIPHERS = {service(BouncyCastleKeyManagementRepository.AES, 256), service("ARC4", 20), service("ARIA", 256), service("Blowfish", 128), service("Camellia", 256), service("CAST5", 128), service("CAST6", 256), service("ChaCha", 128), service("DES", 56), service("DESede", 112), service("GOST28147", 128), service("Grainv1", 128), service("Grain128", 128), service("HC128", 128), service("HC256", 256), service("IDEA", 128), service("Noekeon", 128), service("RC2", 128), service("RC5", 128), service("RC6", 256), service("Rijndael", 256), service("Salsa20", 128), service("SEED", 128), service("Serpent", 256), service("Shacal2", 128), service("Skipjack", 80), service("SM4", 128), service("TEA", 128), service("Twofish", 256), service("Threefish", 128), service("VMPC", 128), service("VMPCKSA3", 128), service("XTEA", 128), service("XSalsa20", 128), service("OpenSSLPBKDF", 128), service("DSTU7624", 256), service("GOST3412_2015", 256), service("Zuc", 128)};
    private static final String[] ASYMMETRIC_GENERIC = {"X509", "IES", "COMPOSITE", "EXTERNAL", "CompositeSignatures"};
    private static final String[] ASYMMETRIC_CIPHERS = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC", "LMS", "SPHINCSPlus", "Dilithium", "Falcon", "NTRU"};
    private static final String[] DIGESTS = {"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka", "Blake3"};
    public static final String PROVIDER_NAME = "BC";
    private static final String[] KEYSTORES = {PROVIDER_NAME, "BCFKS", "PKCS12"};
    private static final String[] SECURE_RANDOMS = {"DRBG"};

    public class a implements PrivilegedAction {
        public a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            BouncyCastleProvider.this.setup();
            return null;
        }
    }

    public class b implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f35465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f35466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f35467c;

        public b(String str, String str2, String str3) {
            this.f35465a = str;
            this.f35466b = str2;
            this.f35467c = str3;
        }

        @Override // java.security.PrivilegedAction
        public Provider.Service run() {
            Provider.Service service = BouncyCastleProvider.super.getService(this.f35465a, this.f35466b);
            if (service == null) {
                return null;
            }
            BouncyCastleProvider.this.serviceMap.put(this.f35467c, service);
            BouncyCastleProvider.super.remove(service.getType() + v8.a.JWT_DELIMITER + service.getAlgorithm());
            BouncyCastleProvider.super.putService(service);
            return service;
        }
    }

    public static class c implements org.bouncycastle.crypto.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f35469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35470b;

        public c(String str, int i10) {
            this.f35469a = str;
            this.f35470b = i10;
        }

        @Override // org.bouncycastle.crypto.g
        public int bitsOfSecurity() {
            return this.f35470b;
        }

        @Override // org.bouncycastle.crypto.g
        public Object getParams() {
            return null;
        }

        @Override // org.bouncycastle.crypto.g
        public CryptoServicePurpose getPurpose() {
            return CryptoServicePurpose.ANY;
        }

        @Override // org.bouncycastle.crypto.g
        public String getServiceName() {
            return this.f35469a;
        }
    }

    public BouncyCastleProvider() {
        super(PROVIDER_NAME, 1.7801d, info);
        this.serviceMap = new ConcurrentHashMap();
        AccessController.doPrivileged(new a());
    }

    private static zg.b getAsymmetricKeyInfoConverter(org.bouncycastle.asn1.u uVar) {
        zg.b bVar;
        Map map = keyInfoConverters;
        synchronized (map) {
            bVar = (zg.b) map.get(uVar);
        }
        return bVar;
    }

    public static PrivateKey getPrivateKey(qf.d dVar) throws IOException {
        zg.b asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(dVar.getPrivateKeyAlgorithm().getAlgorithm());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.generatePrivate(dVar);
    }

    public static PublicKey getPublicKey(wf.d0 d0Var) throws IOException {
        if (d0Var.getAlgorithm().getAlgorithm().on(lf.a.picnic_key)) {
            return new ei.a().generatePublic(d0Var);
        }
        zg.b asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(d0Var.getAlgorithm().getAlgorithm());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.generatePublic(d0Var);
    }

    private void loadAlgorithms(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            loadServiceClass(str, strArr[i10]);
        }
    }

    private void loadPQCKeys() {
        addKeyInfoConverter(lf.a.sphincsPlus, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_128s_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_128f_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_128s_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_128f_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_128s_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_128f_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_192s_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_192f_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_192s_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_192f_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_192s_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_192f_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_256s_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_256f_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_256s_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_256f_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_256s_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_256f_r3, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_128s_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_128f_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_128s_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_128f_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_128s_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_128f_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_192s_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_192f_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_192s_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_192f_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_192s_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_192f_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_256s_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_256f_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_256s_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_256f_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_256s_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_haraka_256f_r3_simple, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_128s, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_192s, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_sha2_256s, new gi.a());
        addKeyInfoConverter(new org.bouncycastle.asn1.u("1.3.9999.6.4.10"), new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_128f, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_192f, new gi.a());
        addKeyInfoConverter(lf.a.sphincsPlus_shake_256f, new gi.a());
        addKeyInfoConverter(ih.k.sphincs256, new fi.a());
        addKeyInfoConverter(ih.k.newHope, new ci.a());
        addKeyInfoConverter(ih.k.xmss, new ii.b());
        addKeyInfoConverter(ng.a.id_alg_xmss, new ii.b());
        addKeyInfoConverter(ih.k.xmss_mt, new ii.c());
        addKeyInfoConverter(ng.a.id_alg_xmssmt, new ii.c());
        addKeyInfoConverter(qf.c.id_alg_hss_lms_hashsig, new bi.a());
        addKeyInfoConverter(lf.a.picnic_key, new ei.a());
        addKeyInfoConverter(lf.a.falcon_512, new yh.a());
        addKeyInfoConverter(lf.a.falcon_1024, new yh.a());
        addKeyInfoConverter(lf.a.dilithium2, new xh.a());
        addKeyInfoConverter(lf.a.dilithium3, new xh.a());
        addKeyInfoConverter(lf.a.dilithium5, new xh.a());
        addKeyInfoConverter(lf.a.dilithium2_aes, new xh.a());
        addKeyInfoConverter(lf.a.dilithium3_aes, new xh.a());
        addKeyInfoConverter(lf.a.dilithium5_aes, new xh.a());
        addKeyInfoConverter(lf.a.kyber512, new ai.a());
        addKeyInfoConverter(lf.a.kyber768, new ai.a());
        org.bouncycastle.asn1.u uVar = lf.a.kyber1024;
        addKeyInfoConverter(uVar, new ai.a());
        addKeyInfoConverter(lf.a.mceliece348864_r3, new wh.a());
        addKeyInfoConverter(lf.a.mceliece460896_r3, new wh.a());
        addKeyInfoConverter(lf.a.mceliece6688128_r3, new wh.a());
        addKeyInfoConverter(lf.a.mceliece6960119_r3, new wh.a());
        addKeyInfoConverter(lf.a.mceliece8192128_r3, new wh.a());
        addKeyInfoConverter(lf.a.bike128, new vh.a());
        addKeyInfoConverter(lf.a.bike192, new vh.a());
        addKeyInfoConverter(lf.a.bike256, new vh.a());
        addKeyInfoConverter(lf.a.hqc128, new zh.a());
        addKeyInfoConverter(lf.a.hqc192, new zh.a());
        addKeyInfoConverter(lf.a.hqc256, new zh.a());
        addKeyInfoConverter(uVar, new ai.a());
        addKeyInfoConverter(lf.a.kyber512_aes, new ai.a());
        addKeyInfoConverter(lf.a.kyber768_aes, new ai.a());
        addKeyInfoConverter(lf.a.kyber1024_aes, new ai.a());
        addKeyInfoConverter(lf.a.ntruhps2048509, new di.a());
        addKeyInfoConverter(lf.a.ntruhps2048677, new di.a());
        addKeyInfoConverter(lf.a.ntruhps4096821, new di.a());
        addKeyInfoConverter(lf.a.ntruhrss701, new di.a());
    }

    private void loadServiceClass(String str, String str2) {
        Class clsLoadClass = org.bouncycastle.jcajce.provider.symmetric.util.a.loadClass(BouncyCastleProvider.class, str + str2 + "$Mappings");
        if (clsLoadClass != null) {
            try {
                ((zg.a) clsLoadClass.newInstance()).configure(this);
            } catch (Exception e10) {
                throw new InternalError("cannot create instance of " + str + str2 + "$Mappings : " + e10);
            }
        }
    }

    private static org.bouncycastle.crypto.g service(String str, int i10) {
        return new c(str, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setup() {
        String str;
        String str2;
        loadAlgorithms(DIGEST_PACKAGE, DIGESTS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_GENERIC);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_MACS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_CIPHERS);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_GENERIC);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_CIPHERS);
        loadAlgorithms(KEYSTORE_PACKAGE, KEYSTORES);
        loadAlgorithms(SECURE_RANDOM_PACKAGE, SECURE_RANDOMS);
        loadPQCKeys();
        put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        Class cls = revChkClass;
        put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        if (cls != null) {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
        } else {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
        }
        put("CertPathBuilder.RFC3280", str2);
        put("CertPathValidator.PKIX", str);
        put("CertPathBuilder.PKIX", str2);
        put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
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
        put(str + " ImplementedIn", o5.a.TAG_SOFTWARE);
        for (String str2 : map.keySet()) {
            String str3 = str + " " + str2;
            if (containsKey(str3)) {
                throw new IllegalStateException("duplicate provider attribute key (" + str3 + ") found");
            }
            put(str3, map.get(str2));
        }
    }

    @Override // yg.a
    public void addKeyInfoConverter(org.bouncycastle.asn1.u uVar, zg.b bVar) {
        Map map = keyInfoConverters;
        synchronized (map) {
            map.put(uVar, bVar);
        }
    }

    @Override // yg.a
    public zg.b getKeyInfoConverter(org.bouncycastle.asn1.u uVar) {
        return (zg.b) keyInfoConverters.get(uVar);
    }

    @Override // java.security.Provider
    public final Provider.Service getService(String str, String str2) {
        Provider.Service service;
        String str3 = str + v8.a.JWT_DELIMITER + Strings.toUpperCase(str2);
        Provider.Service service2 = this.serviceMap.get(str3);
        if (service2 != null) {
            return service2;
        }
        synchronized (this) {
            try {
                service = (Provider.Service) (!this.serviceMap.containsKey(str3) ? AccessController.doPrivileged(new b(str, str2, str3)) : this.serviceMap.get(str3));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return service;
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
        yg.b bVar = CONFIGURATION;
        synchronized (bVar) {
            ((org.bouncycastle.jce.provider.a) bVar).a(str, obj);
        }
    }

    private void loadAlgorithms(String str, org.bouncycastle.crypto.g[] gVarArr) {
        for (int i10 = 0; i10 != gVarArr.length; i10++) {
            org.bouncycastle.crypto.g gVar = gVarArr[i10];
            try {
                org.bouncycastle.crypto.i.checkConstraints(gVar);
                loadServiceClass(str, gVar.getServiceName());
            } catch (CryptoServiceConstraintsException unused) {
                Logger logger = LOG;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine("service for " + gVar.getServiceName() + " ignored due to constraints");
                }
            }
        }
    }

    @Override // yg.a
    public void addAlgorithm(String str, String str2, Map<String, String> map) {
        addAlgorithm(str, str2);
        addAttributes(str, map);
    }

    @Override // yg.a
    public void addAlgorithm(String str, org.bouncycastle.asn1.u uVar, String str2) {
        addAlgorithm(str + v8.a.JWT_DELIMITER + uVar, str2);
        addAlgorithm(str + ".OID." + uVar, str2);
    }

    @Override // yg.a
    public void addAlgorithm(String str, org.bouncycastle.asn1.u uVar, String str2, Map<String, String> map) {
        addAlgorithm(str, uVar, str2);
        addAttributes(str + v8.a.JWT_DELIMITER + uVar, map);
        addAttributes(str + ".OID." + uVar, map);
    }
}
