package bl;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes7.dex */
public class f extends org.spongycastle.asn1.m {
    public static final int AA_COMPROMISE = 10;
    public static final int AFFILIATION_CHANGED = 3;
    public static final int CA_COMPROMISE = 2;
    public static final int CERTIFICATE_HOLD = 6;
    public static final int CESSATION_OF_OPERATION = 5;
    public static final int KEY_COMPROMISE = 1;
    public static final int PRIVILEGE_WITHDRAWN = 9;
    public static final int REMOVE_FROM_CRL = 8;
    public static final int SUPERSEDED = 4;
    public static final int UNSPECIFIED = 0;
    public static final int aACompromise = 10;
    public static final int affiliationChanged = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f16242b = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Hashtable f16243c = new Hashtable();
    public static final int cACompromise = 2;
    public static final int certificateHold = 6;
    public static final int cessationOfOperation = 5;
    public static final int keyCompromise = 1;
    public static final int privilegeWithdrawn = 9;
    public static final int removeFromCRL = 8;
    public static final int superseded = 4;
    public static final int unspecified = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.asn1.h f16244a;

    public f(int i10) {
        this.f16244a = new org.spongycastle.asn1.h(i10);
    }

    public static f getInstance(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return lookup(org.spongycastle.asn1.h.getInstance(obj).getValue().intValue());
        }
        return null;
    }

    public static f lookup(int i10) {
        Integer numValueOf = org.spongycastle.util.f.valueOf(i10);
        Hashtable hashtable = f16243c;
        if (!hashtable.containsKey(numValueOf)) {
            hashtable.put(numValueOf, new f(i10));
        }
        return (f) hashtable.get(numValueOf);
    }

    public BigInteger getValue() {
        return this.f16244a.getValue();
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public org.spongycastle.asn1.r toASN1Primitive() {
        return this.f16244a;
    }

    public String toString() {
        int iIntValue = getValue().intValue();
        return "CRLReason: " + ((iIntValue < 0 || iIntValue > 10) ? "invalid" : f16242b[iIntValue]);
    }
}
