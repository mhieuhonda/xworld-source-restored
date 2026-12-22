package dh;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public class k implements AlgorithmParameterSpec, ch.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f24235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f24237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f24238d;

    public k(m mVar) {
        this.f24235a = mVar;
        this.f24237c = mf.a.gostR3411_94_CryptoProParamSet.getId();
        this.f24238d = null;
    }

    public static k fromPublicKeyAlg(mf.e eVar) {
        return eVar.getEncryptionParamSet() != null ? new k(eVar.getPublicKeyParamSet().getId(), eVar.getDigestParamSet().getId(), eVar.getEncryptionParamSet().getId()) : eVar.getDigestParamSet() != null ? new k(eVar.getPublicKeyParamSet().getId(), eVar.getDigestParamSet().getId()) : new k(eVar.getPublicKeyParamSet().getId(), null);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f24235a.equals(kVar.f24235a) && ((str = this.f24237c) == (str2 = kVar.f24237c) || (str != null && str.equals(str2)))) {
                String str3 = this.f24238d;
                String str4 = kVar.f24238d;
                if (str3 == str4) {
                    return true;
                }
                if (str3 != null && str3.equals(str4)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ch.e
    public String getDigestParamSetOID() {
        return this.f24237c;
    }

    @Override // ch.e
    public String getEncryptionParamSetOID() {
        return this.f24238d;
    }

    @Override // ch.e
    public String getPublicKeyParamSetOID() {
        return this.f24236b;
    }

    @Override // ch.e
    public m getPublicKeyParameters() {
        return this.f24235a;
    }

    public int hashCode() {
        int iHashCode = this.f24235a.hashCode() ^ this.f24237c.hashCode();
        String str = this.f24238d;
        return iHashCode ^ (str != null ? str.hashCode() : 0);
    }

    public k(String str) {
        this(str, mf.a.gostR3411_94_CryptoProParamSet.getId(), null);
    }

    public k(String str, String str2) {
        this(str, str2, null);
    }

    public k(String str, String str2, String str3) {
        mf.d byOID;
        try {
            byOID = mf.c.getByOID(new u(str));
        } catch (IllegalArgumentException unused) {
            u oid = mf.c.getOID(str);
            if (oid != null) {
                str = oid.getId();
                byOID = mf.c.getByOID(oid);
            } else {
                byOID = null;
            }
        }
        if (byOID == null) {
            throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
        }
        this.f24235a = new m(byOID.getP(), byOID.getQ(), byOID.getA());
        this.f24236b = str;
        this.f24237c = str2;
        this.f24238d = str3;
    }
}
