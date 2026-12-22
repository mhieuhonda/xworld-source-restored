package kg;

import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final u bsi_de;
    public static final u id_CA;
    public static final u id_CA_DH;
    public static final u id_CA_DH_3DES_CBC_CBC;
    public static final u id_CA_ECDH;
    public static final u id_CA_ECDH_3DES_CBC_CBC;
    public static final u id_EAC_ePassport;
    public static final u id_PK;
    public static final u id_PK_DH;
    public static final u id_PK_ECDH;
    public static final u id_TA;
    public static final u id_TA_ECDSA;
    public static final u id_TA_ECDSA_SHA_1;
    public static final u id_TA_ECDSA_SHA_224;
    public static final u id_TA_ECDSA_SHA_256;
    public static final u id_TA_ECDSA_SHA_384;
    public static final u id_TA_ECDSA_SHA_512;
    public static final u id_TA_RSA;
    public static final u id_TA_RSA_PSS_SHA_1;
    public static final u id_TA_RSA_PSS_SHA_256;
    public static final u id_TA_RSA_PSS_SHA_512;
    public static final u id_TA_RSA_v1_5_SHA_1;
    public static final u id_TA_RSA_v1_5_SHA_256;
    public static final u id_TA_RSA_v1_5_SHA_512;

    static {
        u uVar = new u("0.4.0.127.0.7");
        bsi_de = uVar;
        u uVarBranch = uVar.branch("2.2.1");
        id_PK = uVarBranch;
        id_PK_DH = uVarBranch.branch("1");
        id_PK_ECDH = uVarBranch.branch("2");
        u uVarBranch2 = uVar.branch("2.2.3");
        id_CA = uVarBranch2;
        u uVarBranch3 = uVarBranch2.branch("1");
        id_CA_DH = uVarBranch3;
        id_CA_DH_3DES_CBC_CBC = uVarBranch3.branch("1");
        u uVarBranch4 = uVarBranch2.branch("2");
        id_CA_ECDH = uVarBranch4;
        id_CA_ECDH_3DES_CBC_CBC = uVarBranch4.branch("1");
        u uVarBranch5 = uVar.branch("2.2.2");
        id_TA = uVarBranch5;
        u uVarBranch6 = uVarBranch5.branch("1");
        id_TA_RSA = uVarBranch6;
        id_TA_RSA_v1_5_SHA_1 = uVarBranch6.branch("1");
        id_TA_RSA_v1_5_SHA_256 = uVarBranch6.branch("2");
        id_TA_RSA_PSS_SHA_1 = uVarBranch6.branch(o5.a.GPS_MEASUREMENT_3D);
        id_TA_RSA_PSS_SHA_256 = uVarBranch6.branch("4");
        id_TA_RSA_v1_5_SHA_512 = uVarBranch6.branch("5");
        id_TA_RSA_PSS_SHA_512 = uVarBranch6.branch("6");
        u uVarBranch7 = uVarBranch5.branch("2");
        id_TA_ECDSA = uVarBranch7;
        id_TA_ECDSA_SHA_1 = uVarBranch7.branch("1");
        id_TA_ECDSA_SHA_224 = uVarBranch7.branch("2");
        id_TA_ECDSA_SHA_256 = uVarBranch7.branch(o5.a.GPS_MEASUREMENT_3D);
        id_TA_ECDSA_SHA_384 = uVarBranch7.branch("4");
        id_TA_ECDSA_SHA_512 = uVarBranch7.branch("5");
        id_EAC_ePassport = uVar.branch("3.1.2.1");
    }
}
