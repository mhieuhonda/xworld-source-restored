package org.bouncycastle.jcajce.provider.asymmetric.x509;

import j$.util.DesugarCollections;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.v;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.CompositePublicKey;
import wf.e0;
import wf.g0;
import wf.i;
import wf.j;
import wf.n;
import wf.o;
import wf.q;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d extends X509CRL {
    protected org.bouncycastle.jcajce.util.b bcHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected j f35400c;
    protected boolean isIndirect;
    protected String sigAlgName;
    protected byte[] sigAlgParams;

    public class a implements org.bouncycastle.jcajce.provider.asymmetric.x509.b {
        public a() {
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.b
        public Signature createSignature(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
            try {
                return d.this.bcHelper.createSignature(str);
            } catch (Exception unused) {
                return Signature.getInstance(str);
            }
        }
    }

    public class b implements org.bouncycastle.jcajce.provider.asymmetric.x509.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f35402a;

        public b(String str) {
            this.f35402a = str;
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.b
        public Signature createSignature(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
            String str2 = this.f35402a;
            return str2 != null ? Signature.getInstance(str, str2) : Signature.getInstance(str);
        }
    }

    public class c implements org.bouncycastle.jcajce.provider.asymmetric.x509.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Provider f35404a;

        public c(Provider provider) {
            this.f35404a = provider;
        }

        @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.b
        public Signature createSignature(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
            return this.f35404a != null ? Signature.getInstance(d.this.getSigAlgName(), this.f35404a) : Signature.getInstance(d.this.getSigAlgName());
        }
    }

    public d(org.bouncycastle.jcajce.util.b bVar, j jVar, String str, byte[] bArr, boolean z10) {
        this.bcHelper = bVar;
        this.f35400c = jVar;
        this.sigAlgName = str;
        this.sigAlgParams = bArr;
        this.isIndirect = z10;
    }

    public static byte[] getExtensionOctets(j jVar, String str) {
        v extensionValue = getExtensionValue(jVar, str);
        if (extensionValue != null) {
            return extensionValue.getOctets();
        }
        return null;
    }

    public static v getExtensionValue(j jVar, String str) {
        n extension;
        o extensions = jVar.getTBSCertList().getExtensions();
        if (extensions == null || (extension = extensions.getExtension(new u(str))) == null) {
            return null;
        }
        return extension.getExtnValue();
    }

    public final void a(PublicKey publicKey, Signature signature, org.bouncycastle.asn1.f fVar, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        if (!f.a(this.f35400c.getSignatureAlgorithm(), this.f35400c.getTBSCertList().getSignature())) {
            throw new CRLException("Signature algorithm on CertificateList does not match TbsCertList.");
        }
        f.i(signature, fVar);
        signature.initVerify(publicKey);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(xg.c.createStream(signature), 512);
            this.f35400c.getTBSCertList().encodeTo(bufferedOutputStream, "DER");
            bufferedOutputStream.close();
            if (!signature.verify(bArr)) {
                throw new SignatureException("CRL does not verify with supplied public key.");
            }
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    public final void b(PublicKey publicKey, org.bouncycastle.jcajce.provider.asymmetric.x509.b bVar) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException, NoSuchProviderException {
        if (!this.f35400c.getSignatureAlgorithm().equals(this.f35400c.getTBSCertList().getSignature())) {
            throw new CRLException("Signature algorithm on CertificateList does not match TBSCertList.");
        }
        int i10 = 0;
        if ((publicKey instanceof CompositePublicKey) && f.f(this.f35400c.getSignatureAlgorithm())) {
            List<PublicKey> publicKeys = ((CompositePublicKey) publicKey).getPublicKeys();
            b0 b0Var = b0.getInstance(this.f35400c.getSignatureAlgorithm().getParameters());
            b0 b0Var2 = b0.getInstance(this.f35400c.getSignature().getOctets());
            boolean z10 = false;
            while (i10 != publicKeys.size()) {
                if (publicKeys.get(i10) != null) {
                    wf.b bVar2 = wf.b.getInstance(b0Var.getObjectAt(i10));
                    try {
                        a(publicKeys.get(i10), bVar.createSignature(f.d(bVar2)), bVar2.getParameters(), org.bouncycastle.asn1.b.getInstance(b0Var2.getObjectAt(i10)).getOctets());
                        e = null;
                        z10 = true;
                    } catch (SignatureException e10) {
                        e = e10;
                    }
                    if (e != null) {
                        throw e;
                    }
                }
                i10++;
            }
            if (!z10) {
                throw new InvalidKeyException("no matching key found");
            }
            return;
        }
        if (!f.f(this.f35400c.getSignatureAlgorithm())) {
            Signature signatureCreateSignature = bVar.createSignature(getSigAlgName());
            byte[] bArr = this.sigAlgParams;
            if (bArr == null) {
                a(publicKey, signatureCreateSignature, null, getSignature());
                return;
            }
            try {
                a(publicKey, signatureCreateSignature, y.fromByteArray(bArr), getSignature());
                return;
            } catch (IOException e11) {
                throw new SignatureException("cannot decode signature parameters: " + e11.getMessage());
            }
        }
        b0 b0Var3 = b0.getInstance(this.f35400c.getSignatureAlgorithm().getParameters());
        b0 b0Var4 = b0.getInstance(this.f35400c.getSignature().getOctets());
        boolean z11 = false;
        while (i10 != b0Var4.size()) {
            wf.b bVar3 = wf.b.getInstance(b0Var3.getObjectAt(i10));
            try {
                a(publicKey, bVar.createSignature(f.d(bVar3)), bVar3.getParameters(), org.bouncycastle.asn1.b.getInstance(b0Var4.getObjectAt(i10)).getOctets());
                e = null;
                z11 = true;
            } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
                e = null;
            } catch (SignatureException e12) {
                e = e12;
            }
            if (e != null) {
                throw e;
            }
            i10++;
        }
        if (!z11) {
            throw new InvalidKeyException("no matching key found");
        }
    }

    public final Set c(boolean z10) {
        o extensions;
        if (getVersion() != 2 || (extensions = this.f35400c.getTBSCertList().getExtensions()) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Enumeration enumerationOids = extensions.oids();
        while (enumerationOids.hasMoreElements()) {
            u uVar = (u) enumerationOids.nextElement();
            if (z10 == extensions.getExtension(uVar).isCritical()) {
                hashSet.add(uVar.getId());
            }
        }
        return hashSet;
    }

    public final Set d() {
        n extension;
        HashSet hashSet = new HashSet();
        Enumeration revokedCertificateEnumeration = this.f35400c.getRevokedCertificateEnumeration();
        vf.c cVar = null;
        while (revokedCertificateEnumeration.hasMoreElements()) {
            e0.b bVar = (e0.b) revokedCertificateEnumeration.nextElement();
            hashSet.add(new org.bouncycastle.jcajce.provider.asymmetric.x509.c(bVar, this.isIndirect, cVar));
            if (this.isIndirect && bVar.hasExtensions() && (extension = bVar.getExtensions().getExtension(n.certificateIssuer)) != null) {
                cVar = vf.c.getInstance(q.getInstance(extension.getParsedValue()).getNames()[0].getName());
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.X509Extension
    public Set getCriticalExtensionOIDs() {
        return c(true);
    }

    @Override // java.security.cert.X509CRL
    public Principal getIssuerDN() {
        return new org.bouncycastle.jce.c(vf.c.getInstance(this.f35400c.getIssuer().toASN1Primitive()));
    }

    @Override // java.security.cert.X509CRL
    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f35400c.getIssuer().getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509CRL
    public Date getNextUpdate() {
        g0 nextUpdate = this.f35400c.getNextUpdate();
        if (nextUpdate == null) {
            return null;
        }
        return nextUpdate.getDate();
    }

    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        return c(false);
    }

    @Override // java.security.cert.X509CRL
    public X509CRLEntry getRevokedCertificate(BigInteger bigInteger) {
        n extension;
        Enumeration revokedCertificateEnumeration = this.f35400c.getRevokedCertificateEnumeration();
        vf.c cVar = null;
        while (revokedCertificateEnumeration.hasMoreElements()) {
            e0.b bVar = (e0.b) revokedCertificateEnumeration.nextElement();
            if (bVar.getUserCertificate().hasValue(bigInteger)) {
                return new org.bouncycastle.jcajce.provider.asymmetric.x509.c(bVar, this.isIndirect, cVar);
            }
            if (this.isIndirect && bVar.hasExtensions() && (extension = bVar.getExtensions().getExtension(n.certificateIssuer)) != null) {
                cVar = vf.c.getInstance(q.getInstance(extension.getParsedValue()).getNames()[0].getName());
            }
        }
        return null;
    }

    @Override // java.security.cert.X509CRL
    public Set getRevokedCertificates() {
        Set setD = d();
        if (setD.isEmpty()) {
            return null;
        }
        return DesugarCollections.unmodifiableSet(setD);
    }

    @Override // java.security.cert.X509CRL
    public String getSigAlgName() {
        return this.sigAlgName;
    }

    @Override // java.security.cert.X509CRL
    public String getSigAlgOID() {
        return this.f35400c.getSignatureAlgorithm().getAlgorithm().getId();
    }

    @Override // java.security.cert.X509CRL
    public byte[] getSigAlgParams() {
        return org.bouncycastle.util.a.clone(this.sigAlgParams);
    }

    @Override // java.security.cert.X509CRL
    public byte[] getSignature() {
        return this.f35400c.getSignature().getOctets();
    }

    @Override // java.security.cert.X509CRL
    public byte[] getTBSCertList() throws CRLException {
        try {
            return this.f35400c.getTBSCertList().getEncoded("DER");
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    @Override // java.security.cert.X509CRL
    public Date getThisUpdate() {
        return this.f35400c.getThisUpdate().getDate();
    }

    @Override // java.security.cert.X509CRL
    public int getVersion() {
        return this.f35400c.getVersionNumber();
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        if (criticalExtensionOIDs == null) {
            return false;
        }
        criticalExtensionOIDs.remove(n.issuingDistributionPoint.getId());
        criticalExtensionOIDs.remove(n.deltaCRLIndicator.getId());
        return !criticalExtensionOIDs.isEmpty();
    }

    @Override // java.security.cert.CRL
    public boolean isRevoked(Certificate certificate) {
        vf.c issuer;
        n extension;
        if (!certificate.getType().equals("X.509")) {
            throw new IllegalArgumentException("X.509 CRL used with non X.509 Cert");
        }
        Enumeration revokedCertificateEnumeration = this.f35400c.getRevokedCertificateEnumeration();
        vf.c issuer2 = this.f35400c.getIssuer();
        if (revokedCertificateEnumeration.hasMoreElements()) {
            X509Certificate x509Certificate = (X509Certificate) certificate;
            BigInteger serialNumber = x509Certificate.getSerialNumber();
            while (revokedCertificateEnumeration.hasMoreElements()) {
                e0.b bVar = e0.b.getInstance(revokedCertificateEnumeration.nextElement());
                if (this.isIndirect && bVar.hasExtensions() && (extension = bVar.getExtensions().getExtension(n.certificateIssuer)) != null) {
                    issuer2 = vf.c.getInstance(q.getInstance(extension.getParsedValue()).getNames()[0].getName());
                }
                if (bVar.getUserCertificate().hasValue(serialNumber)) {
                    if (certificate instanceof X509Certificate) {
                        issuer = vf.c.getInstance(x509Certificate.getIssuerX500Principal().getEncoded());
                    } else {
                        try {
                            issuer = i.getInstance(certificate.getEncoded()).getIssuer();
                        } catch (CertificateEncodingException e10) {
                            throw new IllegalArgumentException("Cannot process certificate: " + e10.getMessage());
                        }
                    }
                    return issuer2.equals(issuer);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0081  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:34:0x0143
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // java.security.cert.CRL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.d.toString():java.lang.String");
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException, NoSuchProviderException {
        b(publicKey, new a());
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String str) {
        v extensionValue = getExtensionValue(this.f35400c, str);
        if (extensionValue == null) {
            return null;
        }
        try {
            return extensionValue.getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("error parsing " + e10.toString());
        }
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey publicKey, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException, NoSuchProviderException {
        b(publicKey, new b(str));
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey publicKey, Provider provider) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        try {
            b(publicKey, new c(provider));
        } catch (NoSuchProviderException e10) {
            throw new NoSuchAlgorithmException("provider issue: " + e10.getMessage());
        }
    }
}
