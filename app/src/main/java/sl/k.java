package sl;

import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class k implements AlgorithmParameterSpec, rl.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f45667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f45668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f45669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f45670d;

    public k(String str, String str2, String str3) {
        kk.d byOID;
        try {
            byOID = kk.c.getByOID(new org.spongycastle.asn1.n(str));
        } catch (IllegalArgumentException unused) {
            org.spongycastle.asn1.n oid = kk.c.getOID(str);
            if (oid != null) {
                str = oid.getId();
                byOID = kk.c.getByOID(oid);
            } else {
                byOID = null;
            }
        }
        if (byOID == null) {
            throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
        }
        this.f45667a = new m(byOID.getP(), byOID.getQ(), byOID.getA());
        this.f45668b = str;
        this.f45669c = str2;
        this.f45670d = str3;
    }

    public static k fromPublicKeyAlg(kk.e eVar) {
        return eVar.getEncryptionParamSet() != null ? new k(eVar.getPublicKeyParamSet().getId(), eVar.getDigestParamSet().getId(), eVar.getEncryptionParamSet().getId()) : new k(eVar.getPublicKeyParamSet().getId(), eVar.getDigestParamSet().getId());
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f45667a.equals(kVar.f45667a) && this.f45669c.equals(kVar.f45669c)) {
                String str = this.f45670d;
                String str2 = kVar.f45670d;
                if (str == str2) {
                    return true;
                }
                if (str != null && str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // rl.e
    public String getDigestParamSetOID() {
        return this.f45669c;
    }

    @Override // rl.e
    public String getEncryptionParamSetOID() {
        return this.f45670d;
    }

    @Override // rl.e
    public String getPublicKeyParamSetOID() {
        return this.f45668b;
    }

    @Override // rl.e
    public m getPublicKeyParameters() {
        return this.f45667a;
    }

    public int hashCode() {
        int iHashCode = this.f45667a.hashCode() ^ this.f45669c.hashCode();
        String str = this.f45670d;
        return iHashCode ^ (str != null ? str.hashCode() : 0);
    }

    public k(String str, String str2) {
        this(str, str2, null);
    }

    public k(String str) {
        this(str, kk.a.gostR3411_94_CryptoProParamSet.getId(), null);
    }

    public k(m mVar) {
        this.f45667a = mVar;
        this.f45669c = kk.a.gostR3411_94_CryptoProParamSet.getId();
        this.f45670d = null;
    }
}
