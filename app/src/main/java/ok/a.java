package ok;

import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final n hash_algorithms;
    public static final n id_ac_generic_hybrid;
    public static final n id_kem_rsa;
    public static final n is18033_2;
    public static final n iso_encryption_algorithms;
    public static final n ripemd128;
    public static final n ripemd160;
    public static final n whirlpool;

    static {
        n nVar = new n("1.0.10118");
        iso_encryption_algorithms = nVar;
        n nVarBranch = nVar.branch("3.0");
        hash_algorithms = nVarBranch;
        ripemd160 = nVarBranch.branch("49");
        ripemd128 = nVarBranch.branch("50");
        whirlpool = nVarBranch.branch("55");
        n nVar2 = new n("1.0.18033.2");
        is18033_2 = nVar2;
        id_ac_generic_hybrid = nVar2.branch("1.2");
        id_kem_rsa = nVar2.branch("2.4");
    }
}
