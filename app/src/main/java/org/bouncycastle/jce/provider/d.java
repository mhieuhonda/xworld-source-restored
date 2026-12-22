package org.bouncycastle.jce.provider;

import j$.util.DesugarCollections;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import javax.naming.NamingException;
import javax.naming.directory.InitialDirContext;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map f35499a = DesugarCollections.synchronizedMap(new WeakHashMap());

    public static class a implements vg.a, org.bouncycastle.util.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Collection f35500a;

        public a(org.bouncycastle.util.q qVar) {
            this.f35500a = new ArrayList(qVar.getMatches(null));
        }

        @Override // vg.a, org.bouncycastle.util.q
        public Collection getMatches(org.bouncycastle.util.p pVar) {
            if (pVar == null) {
                return new ArrayList(this.f35500a);
            }
            ArrayList arrayList = new ArrayList();
            for (CRL crl : this.f35500a) {
                if (pVar.match(crl)) {
                    arrayList.add(crl);
                }
            }
            return arrayList;
        }

        @Override // org.bouncycastle.util.j, java.lang.Iterable
        public Iterator<CRL> iterator() {
            return getMatches(null).iterator();
        }
    }

    public static synchronized vg.a a(CertificateFactory certificateFactory, Date date, URI uri) {
        try {
            WeakReference weakReference = (WeakReference) f35499a.get(uri);
            vg.a aVar = weakReference != null ? (vg.a) weakReference.get() : null;
            if (aVar != null) {
                Iterator<CRL> it = aVar.getMatches(null).iterator();
                while (it.hasNext()) {
                    Date nextUpdate = ((X509CRL) it.next()).getNextUpdate();
                    if (nextUpdate == null || !nextUpdate.before(date)) {
                    }
                }
                return aVar;
            }
            a aVar2 = new a(new org.bouncycastle.util.d(uri.getScheme().equals("ldap") ? c(certificateFactory, uri) : b(certificateFactory, uri)));
            f35499a.put(uri, new WeakReference(aVar2));
            return aVar2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static Collection b(CertificateFactory certificateFactory, URI uri) throws IOException, CRLException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) uri.toURL().openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        InputStream inputStream = httpURLConnection.getInputStream();
        Collection<? extends CRL> collectionGenerateCRLs = certificateFactory.generateCRLs(inputStream);
        inputStream.close();
        return collectionGenerateCRLs;
    }

    public static Collection c(CertificateFactory certificateFactory, URI uri) throws CRLException {
        Hashtable hashtable = new Hashtable();
        hashtable.put("java.naming.factory.initial", "com.sun.jndi.ldap.LdapCtxFactory");
        hashtable.put("java.naming.provider.url", uri.toString());
        try {
            byte[] bArr = (byte[]) new InitialDirContext(hashtable).getAttributes("").get("certificateRevocationList;binary").get();
            if (bArr != null && bArr.length != 0) {
                return certificateFactory.generateCRLs(new ByteArrayInputStream(bArr));
            }
            throw new CRLException("no CRL returned from: " + uri);
        } catch (NamingException e10) {
            throw new CRLException("issue connecting to: " + uri.toString(), e10);
        }
    }
}
