package hf;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25490a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SecureRandom f25496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Provider f25497h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25492c = KeyManagerFactory.getDefaultAlgorithm();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25493d = KeyStore.getDefaultType();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25495f = TrustManagerFactory.getDefaultAlgorithm();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f25491b = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f25494e = new LinkedHashSet();

    public static class a extends X509ExtendedKeyManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X509ExtendedKeyManager f25498a;

        public a(X509ExtendedKeyManager x509ExtendedKeyManager, hf.b bVar) {
            this.f25498a = x509ExtendedKeyManager;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseClientAlias(String[] strArr, Principal[] principalArr, Socket socket) {
            getClientAliasMap(strArr, principalArr);
            throw null;
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineClientAlias(String[] strArr, Principal[] principalArr, SSLEngine sSLEngine) {
            getClientAliasMap(strArr, principalArr);
            throw null;
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineServerAlias(String str, Principal[] principalArr, SSLEngine sSLEngine) {
            getServerAliasMap(str, principalArr);
            throw null;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseServerAlias(String str, Principal[] principalArr, Socket socket) {
            getServerAliasMap(str, principalArr);
            throw null;
        }

        @Override // javax.net.ssl.X509KeyManager
        public X509Certificate[] getCertificateChain(String str) {
            return this.f25498a.getCertificateChain(str);
        }

        public Map<String, hf.a> getClientAliasMap(String[] strArr, Principal[] principalArr) {
            HashMap map = new HashMap();
            for (String str : strArr) {
                String[] clientAliases = this.f25498a.getClientAliases(str, principalArr);
                if (clientAliases != null) {
                    for (String str2 : clientAliases) {
                        map.put(str2, new hf.a(str, this.f25498a.getCertificateChain(str2)));
                    }
                }
            }
            return map;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getClientAliases(String str, Principal[] principalArr) {
            return this.f25498a.getClientAliases(str, principalArr);
        }

        @Override // javax.net.ssl.X509KeyManager
        public PrivateKey getPrivateKey(String str) {
            return this.f25498a.getPrivateKey(str);
        }

        public Map<String, hf.a> getServerAliasMap(String str, Principal[] principalArr) {
            HashMap map = new HashMap();
            String[] serverAliases = this.f25498a.getServerAliases(str, principalArr);
            if (serverAliases != null) {
                for (String str2 : serverAliases) {
                    map.put(str2, new hf.a(str, this.f25498a.getCertificateChain(str2)));
                }
            }
            return map;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getServerAliases(String str, Principal[] principalArr) {
            return this.f25498a.getServerAliases(str, principalArr);
        }
    }

    public static class b implements X509TrustManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X509TrustManager f25499a;

        public b(X509TrustManager x509TrustManager, e eVar) {
            this.f25499a = x509TrustManager;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            this.f25499a.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            throw null;
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f25499a.getAcceptedIssuers();
        }
    }

    public static c create() {
        return new c();
    }

    public SSLContext build() throws NoSuchAlgorithmException, KeyManagementException {
        String str = this.f25490a;
        if (str == null) {
            str = "TLS";
        }
        Provider provider = this.f25497h;
        SSLContext sSLContext = provider != null ? SSLContext.getInstance(str, provider) : SSLContext.getInstance(str);
        initSSLContext(sSLContext, this.f25491b, this.f25494e, this.f25496g);
        return sSLContext;
    }

    public void initSSLContext(SSLContext sSLContext, Collection<KeyManager> collection, Collection<TrustManager> collection2, SecureRandom secureRandom) throws KeyManagementException {
        sSLContext.init(!collection.isEmpty() ? (KeyManager[]) collection.toArray(new KeyManager[collection.size()]) : null, collection2.isEmpty() ? null : (TrustManager[]) collection2.toArray(new TrustManager[collection2.size()]), secureRandom);
    }

    public c loadKeyMaterial(KeyStore keyStore, char[] cArr, hf.b bVar) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException {
        String defaultAlgorithm = this.f25492c;
        if (defaultAlgorithm == null) {
            defaultAlgorithm = KeyManagerFactory.getDefaultAlgorithm();
        }
        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(defaultAlgorithm);
        keyManagerFactory.init(keyStore, cArr);
        KeyManager[] keyManagers = keyManagerFactory.getKeyManagers();
        if (keyManagers != null) {
            if (bVar != null) {
                for (int i10 = 0; i10 < keyManagers.length; i10++) {
                    KeyManager keyManager = keyManagers[i10];
                    if (keyManager instanceof X509ExtendedKeyManager) {
                        keyManagers[i10] = new a((X509ExtendedKeyManager) keyManager, bVar);
                    }
                }
            }
            Collections.addAll(this.f25491b, keyManagers);
        }
        return this;
    }

    public c loadTrustMaterial(KeyStore keyStore, e eVar) throws NoSuchAlgorithmException, KeyStoreException {
        String defaultAlgorithm = this.f25495f;
        if (defaultAlgorithm == null) {
            defaultAlgorithm = TrustManagerFactory.getDefaultAlgorithm();
        }
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(defaultAlgorithm);
        trustManagerFactory.init(keyStore);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers != null) {
            if (eVar != null) {
                for (int i10 = 0; i10 < trustManagers.length; i10++) {
                    TrustManager trustManager = trustManagers[i10];
                    if (trustManager instanceof X509TrustManager) {
                        trustManagers[i10] = new b((X509TrustManager) trustManager, eVar);
                    }
                }
            }
            Collections.addAll(this.f25494e, trustManagers);
        }
        return this;
    }

    public c setKeyManagerFactoryAlgorithm(String str) {
        this.f25492c = str;
        return this;
    }

    public c setKeyStoreType(String str) {
        this.f25493d = str;
        return this;
    }

    public c setProtocol(String str) {
        this.f25490a = str;
        return this;
    }

    public c setProvider(Provider provider) {
        this.f25497h = provider;
        return this;
    }

    public c setSecureRandom(SecureRandom secureRandom) {
        this.f25496g = secureRandom;
        return this;
    }

    public c setTrustManagerFactoryAlgorithm(String str) {
        this.f25495f = str;
        return this;
    }

    public String toString() {
        return "[provider=" + this.f25497h + ", protocol=" + this.f25490a + ", keyStoreType=" + this.f25493d + ", keyManagerFactoryAlgorithm=" + this.f25492c + ", keyManagers=" + this.f25491b + ", trustManagerFactoryAlgorithm=" + this.f25495f + ", trustManagers=" + this.f25494e + ", secureRandom=" + this.f25496g + "]";
    }

    @Deprecated
    public c useProtocol(String str) {
        this.f25490a = str;
        return this;
    }

    public c setProvider(String str) {
        this.f25497h = Security.getProvider(str);
        return this;
    }

    public c loadKeyMaterial(KeyStore keyStore, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException {
        return loadKeyMaterial(keyStore, cArr, (hf.b) null);
    }

    public c loadTrustMaterial(e eVar) throws NoSuchAlgorithmException, KeyStoreException {
        return loadTrustMaterial((KeyStore) null, eVar);
    }

    public c loadKeyMaterial(File file, char[] cArr, char[] cArr2, hf.b bVar) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        jf.a.notNull(file, "Keystore file");
        KeyStore keyStore = KeyStore.getInstance(this.f25493d);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            keyStore.load(fileInputStream, cArr);
            fileInputStream.close();
            return loadKeyMaterial(keyStore, cArr2, bVar);
        } catch (Throwable th2) {
            fileInputStream.close();
            throw th2;
        }
    }

    public c loadTrustMaterial(File file, char[] cArr, e eVar) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        jf.a.notNull(file, "Truststore file");
        KeyStore keyStore = KeyStore.getInstance(this.f25493d);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            keyStore.load(fileInputStream, cArr);
            fileInputStream.close();
            return loadTrustMaterial(keyStore, eVar);
        } catch (Throwable th2) {
            fileInputStream.close();
            throw th2;
        }
    }

    public c loadKeyMaterial(File file, char[] cArr, char[] cArr2) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        return loadKeyMaterial(file, cArr, cArr2, (hf.b) null);
    }

    public c loadTrustMaterial(File file, char[] cArr) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        return loadTrustMaterial(file, cArr, (e) null);
    }

    public c loadKeyMaterial(URL url, char[] cArr, char[] cArr2, hf.b bVar) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        jf.a.notNull(url, "Keystore URL");
        KeyStore keyStore = KeyStore.getInstance(this.f25493d);
        InputStream inputStreamOpenStream = url.openStream();
        try {
            keyStore.load(inputStreamOpenStream, cArr);
            inputStreamOpenStream.close();
            return loadKeyMaterial(keyStore, cArr2, bVar);
        } catch (Throwable th2) {
            inputStreamOpenStream.close();
            throw th2;
        }
    }

    public c loadTrustMaterial(File file) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        return loadTrustMaterial(file, (char[]) null);
    }

    public c loadTrustMaterial(URL url, char[] cArr, e eVar) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        jf.a.notNull(url, "Truststore URL");
        KeyStore keyStore = KeyStore.getInstance(this.f25493d);
        InputStream inputStreamOpenStream = url.openStream();
        try {
            keyStore.load(inputStreamOpenStream, cArr);
            inputStreamOpenStream.close();
            return loadTrustMaterial(keyStore, eVar);
        } catch (Throwable th2) {
            inputStreamOpenStream.close();
            throw th2;
        }
    }

    public c loadKeyMaterial(URL url, char[] cArr, char[] cArr2) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        return loadKeyMaterial(url, cArr, cArr2, (hf.b) null);
    }

    public c loadTrustMaterial(URL url, char[] cArr) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        return loadTrustMaterial(url, cArr, (e) null);
    }
}
