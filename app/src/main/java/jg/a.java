package jg;

import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static final u cryptlib;
    public static final u curvey25519;
    public static final u ecc;

    static {
        u uVar = new u("1.3.6.1.4.1.3029");
        cryptlib = uVar;
        u uVarBranch = uVar.branch("1").branch("5");
        ecc = uVarBranch;
        curvey25519 = uVarBranch.branch("1");
    }
}
