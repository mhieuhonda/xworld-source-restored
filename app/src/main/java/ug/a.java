package ug;

import com.vk.id.b;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final u id_tc26;
    public static final u id_tc26_agreement;
    public static final u id_tc26_agreement_gost_3410_12_256;
    public static final u id_tc26_agreement_gost_3410_12_512;
    public static final u id_tc26_gost_28147_param_Z;
    public static final u id_tc26_gost_3410_12_256;
    public static final u id_tc26_gost_3410_12_256_paramSet;
    public static final u id_tc26_gost_3410_12_256_paramSetA;
    public static final u id_tc26_gost_3410_12_256_paramSetB;
    public static final u id_tc26_gost_3410_12_256_paramSetC;
    public static final u id_tc26_gost_3410_12_256_paramSetD;
    public static final u id_tc26_gost_3410_12_512;
    public static final u id_tc26_gost_3410_12_512_paramSet;
    public static final u id_tc26_gost_3410_12_512_paramSetA;
    public static final u id_tc26_gost_3410_12_512_paramSetB;
    public static final u id_tc26_gost_3410_12_512_paramSetC;
    public static final u id_tc26_gost_3411_12_256;
    public static final u id_tc26_gost_3411_12_512;
    public static final u id_tc26_hmac_gost_3411_12_256;
    public static final u id_tc26_hmac_gost_3411_12_512;
    public static final u id_tc26_signwithdigest_gost_3410_12_256;
    public static final u id_tc26_signwithdigest_gost_3410_12_512;
    public static final u rosstandart;

    static {
        u uVar = new u("1.2.643.7");
        rosstandart = uVar;
        u uVarBranch = uVar.branch("1");
        id_tc26 = uVarBranch;
        id_tc26_gost_3411_12_256 = uVarBranch.branch("1.2.2");
        id_tc26_gost_3411_12_512 = uVarBranch.branch("1.2.3");
        id_tc26_hmac_gost_3411_12_256 = uVarBranch.branch("1.4.1");
        id_tc26_hmac_gost_3411_12_512 = uVarBranch.branch("1.4.2");
        id_tc26_gost_3410_12_256 = uVarBranch.branch("1.1.1");
        id_tc26_gost_3410_12_512 = uVarBranch.branch("1.1.2");
        id_tc26_signwithdigest_gost_3410_12_256 = uVarBranch.branch(b.VKID_VERSION_NAME);
        id_tc26_signwithdigest_gost_3410_12_512 = uVarBranch.branch("1.3.3");
        u uVarBranch2 = uVarBranch.branch("1.6");
        id_tc26_agreement = uVarBranch2;
        id_tc26_agreement_gost_3410_12_256 = uVarBranch2.branch("1");
        id_tc26_agreement_gost_3410_12_512 = uVarBranch2.branch("2");
        u uVarBranch3 = uVarBranch.branch("2.1.1");
        id_tc26_gost_3410_12_256_paramSet = uVarBranch3;
        id_tc26_gost_3410_12_256_paramSetA = uVarBranch3.branch("1");
        id_tc26_gost_3410_12_256_paramSetB = uVarBranch3.branch("2");
        id_tc26_gost_3410_12_256_paramSetC = uVarBranch3.branch(o5.a.GPS_MEASUREMENT_3D);
        id_tc26_gost_3410_12_256_paramSetD = uVarBranch3.branch("4");
        u uVarBranch4 = uVarBranch.branch("2.1.2");
        id_tc26_gost_3410_12_512_paramSet = uVarBranch4;
        id_tc26_gost_3410_12_512_paramSetA = uVarBranch4.branch("1");
        id_tc26_gost_3410_12_512_paramSetB = uVarBranch4.branch("2");
        id_tc26_gost_3410_12_512_paramSetC = uVarBranch4.branch(o5.a.GPS_MEASUREMENT_3D);
        id_tc26_gost_28147_param_Z = uVarBranch.branch("2.5.1.1");
    }
}
