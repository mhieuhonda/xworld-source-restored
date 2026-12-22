package org.apache.http.conn.ssl;

import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f34499b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f34500c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SecureRandom f34501d;

    public static class a implements X509KeyManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X509KeyManager f34502a;

        public a(X509KeyManager x509KeyManager, e eVar) {
            this.f34502a = x509KeyManager;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseClientAlias(String[] strArr, Principal[] principalArr, Socket socket) {
            HashMap map = new HashMap();
            for (String str : strArr) {
                String[] clientAliases = this.f34502a.getClientAliases(str, principalArr);
                if (clientAliases != null) {
                    for (String str2 : clientAliases) {
                        map.put(str2, new d(str, this.f34502a.getCertificateChain(str2)));
                    }
                }
            }
            throw null;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseServerAlias(String str, Principal[] principalArr, Socket socket) {
            HashMap map = new HashMap();
            String[] serverAliases = this.f34502a.getServerAliases(str, principalArr);
            if (serverAliases != null) {
                for (String str2 : serverAliases) {
                    map.put(str2, new d(str, this.f34502a.getCertificateChain(str2)));
                }
            }
            throw null;
        }

        @Override // javax.net.ssl.X509KeyManager
        public X509Certificate[] getCertificateChain(String str) {
            return this.f34502a.getCertificateChain(str);
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getClientAliases(String str, Principal[] principalArr) {
            return this.f34502a.getClientAliases(str, principalArr);
        }

        @Override // javax.net.ssl.X509KeyManager
        public PrivateKey getPrivateKey(String str) {
            return this.f34502a.getPrivateKey(str);
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getServerAliases(String str, Principal[] principalArr) {
            return this.f34502a.getServerAliases(str, principalArr);
        }
    }

    public static class b implements X509TrustManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X509TrustManager f34503a;

        public b(X509TrustManager x509TrustManager, l lVar) {
            this.f34503a = x509TrustManager;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            this.f34503a.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            throw null;
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f34503a.getAcceptedIssuers();
        }
    }

    public SSLContext build() throws NoSuchAlgorithmException, KeyManagementException {
        KeyManager[] keyManagerArr;
        String str = this.f34498a;
        if (str == null) {
            str = "TLS";
        }
        SSLContext sSLContext = SSLContext.getInstance(str);
        TrustManager[] trustManagerArr = null;
        if (this.f34499b.isEmpty()) {
            keyManagerArr = null;
        } else {
            Set set = this.f34499b;
            keyManagerArr = (KeyManager[]) set.toArray(new KeyManager[set.size()]);
        }
        if (!this.f34500c.isEmpty()) {
            Set set2 = this.f34500c;
            trustManagerArr = (TrustManager[]) set2.toArray(new TrustManager[set2.size()]);
        }
        sSLContext.init(keyManagerArr, trustManagerArr, this.f34501d);
        return sSLContext;
    }

    public g loadKeyMaterial(KeyStore keyStore, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException {
        loadKeyMaterial(keyStore, cArr, null);
        return this;
    }

    public g loadTrustMaterial(KeyStore keyStore, l lVar) throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers != null) {
            if (lVar != null) {
                for (int i10 = 0; i10 < trustManagers.length; i10++) {
                    TrustManager trustManager = trustManagers[i10];
                    if (trustManager instanceof X509TrustManager) {
                        trustManagers[i10] = new b((X509TrustManager) trustManager, lVar);
                    }
                }
            }
            Collections.addAll(this.f34500c, trustManagers);
        }
        return this;
    }

    public g setSecureRandom(SecureRandom secureRandom) {
        this.f34501d = secureRandom;
        return this;
    }

    public g useProtocol(String str) {
        this.f34498a = str;
        return this;
    }

    public g useSSL() {
        this.f34498a = "SSL";
        return this;
    }

    public g useTLS() {
        this.f34498a = "TLS";
        return this;
    }

    public g loadKeyMaterial(KeyStore keyStore, char[] cArr, e eVar) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException {
        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, cArr);
        KeyManager[] keyManagers = keyManagerFactory.getKeyManagers();
        if (keyManagers != null) {
            if (eVar != null) {
                for (int i10 = 0; i10 < keyManagers.length; i10++) {
                    KeyManager keyManager = keyManagers[i10];
                    if (keyManager instanceof X509KeyManager) {
                        keyManagers[i10] = new a((X509KeyManager) keyManager, eVar);
                    }
                }
            }
            Collections.addAll(this.f34499b, keyManagers);
        }
        return this;
    }

    public g loadTrustMaterial(KeyStore keyStore) throws NoSuchAlgorithmException, KeyStoreException {
        return loadTrustMaterial(keyStore, null);
    }
}
