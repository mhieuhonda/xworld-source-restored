package bl;

import org.spongycastle.asn1.p0;

/* JADX INFO: loaded from: classes7.dex */
public class w extends p0 {
    public static final int AA_COMPROMISE = 32768;
    public static final int AFFILIATION_CHANGED = 16;
    public static final int CA_COMPROMISE = 32;
    public static final int CERTIFICATE_HOLD = 2;
    public static final int CESSATION_OF_OPERATION = 4;
    public static final int KEY_COMPROMISE = 64;
    public static final int PRIVILEGE_WITHDRAWN = 1;
    public static final int SUPERSEDED = 8;
    public static final int UNUSED = 128;
    public static final int aACompromise = 32768;
    public static final int affiliationChanged = 16;
    public static final int cACompromise = 32;
    public static final int certificateHold = 2;
    public static final int cessationOfOperation = 4;
    public static final int keyCompromise = 64;
    public static final int privilegeWithdrawn = 1;
    public static final int superseded = 8;
    public static final int unused = 128;

    public w(int i10) {
        super(org.spongycastle.asn1.c.getBytes(i10), org.spongycastle.asn1.c.getPadBits(i10));
    }

    public w(p0 p0Var) {
        super(p0Var.getBytes(), p0Var.getPadBits());
    }
}
