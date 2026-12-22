package pg;

import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final u hash_algorithms;
    public static final u id_ac_generic_hybrid;
    public static final u id_kem_rsa;
    public static final u is18033_2;
    public static final u iso_encryption_algorithms;
    public static final u ripemd128;
    public static final u ripemd160;
    public static final u whirlpool;

    static {
        u uVar = new u("1.0.10118");
        iso_encryption_algorithms = uVar;
        u uVarBranch = uVar.branch("3.0");
        hash_algorithms = uVarBranch;
        ripemd160 = uVarBranch.branch("49");
        ripemd128 = uVarBranch.branch("50");
        whirlpool = uVarBranch.branch("55");
        u uVar2 = new u("1.0.18033.2");
        is18033_2 = uVar2;
        id_ac_generic_hybrid = uVar2.branch("1.2");
        id_kem_rsa = uVar2.branch("2.4");
    }
}
