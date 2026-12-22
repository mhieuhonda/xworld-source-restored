package wf;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes7.dex */
public class h extends org.bouncycastle.asn1.s {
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
    public static final String[] f47440b = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Hashtable f47441c = new Hashtable();
    public static final int cACompromise = 2;
    public static final int certificateHold = 6;
    public static final int cessationOfOperation = 5;
    public static final int keyCompromise = 1;
    public static final int privilegeWithdrawn = 9;
    public static final int removeFromCRL = 8;
    public static final int superseded = 4;
    public static final int unspecified = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.h f47442a;

    public h(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Invalid CRL reason : not in (0..MAX)");
        }
        this.f47442a = new org.bouncycastle.asn1.h(i10);
    }

    public static h getInstance(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return lookup(org.bouncycastle.asn1.h.getInstance(obj).intValueExact());
        }
        return null;
    }

    public static h lookup(int i10) {
        Integer numValueOf = org.bouncycastle.util.i.valueOf(i10);
        Hashtable hashtable = f47441c;
        if (!hashtable.containsKey(numValueOf)) {
            hashtable.put(numValueOf, new h(i10));
        }
        return (h) hashtable.get(numValueOf);
    }

    public BigInteger getValue() {
        return this.f47442a.getValue();
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        return this.f47442a;
    }

    public String toString() {
        int iIntValue = getValue().intValue();
        return "CRLReason: " + ((iIntValue < 0 || iIntValue > 10) ? "invalid" : f47440b[iIntValue]);
    }
}
