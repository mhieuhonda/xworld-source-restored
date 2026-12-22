package vk;

import com.vk.id.b;
import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final n id_tc26;
    public static final n id_tc26_agreement;
    public static final n id_tc26_agreement_gost_3410_12_256;
    public static final n id_tc26_agreement_gost_3410_12_512;
    public static final n id_tc26_gost_28147_param_Z;
    public static final n id_tc26_gost_3410_12_256;
    public static final n id_tc26_gost_3410_12_256_paramSetA;
    public static final n id_tc26_gost_3410_12_512;
    public static final n id_tc26_gost_3410_12_512_paramSetA;
    public static final n id_tc26_gost_3410_12_512_paramSetB;
    public static final n id_tc26_gost_3410_12_512_paramSetC;
    public static final n id_tc26_gost_3411_12_256;
    public static final n id_tc26_gost_3411_12_512;
    public static final n id_tc26_hmac_gost_3411_12_256;
    public static final n id_tc26_hmac_gost_3411_12_512;
    public static final n id_tc26_signwithdigest_gost_3410_12_256;
    public static final n id_tc26_signwithdigest_gost_3410_12_512;
    public static final n rosstandart;

    static {
        n nVar = new n("1.2.643.7");
        rosstandart = nVar;
        n nVarBranch = nVar.branch("1");
        id_tc26 = nVarBranch;
        id_tc26_gost_3411_12_256 = nVarBranch.branch("1.2.2");
        id_tc26_gost_3411_12_512 = nVarBranch.branch("1.2.3");
        id_tc26_hmac_gost_3411_12_256 = nVarBranch.branch("1.4.1");
        id_tc26_hmac_gost_3411_12_512 = nVarBranch.branch("1.4.2");
        id_tc26_gost_3410_12_256 = nVarBranch.branch("1.1.1");
        id_tc26_gost_3410_12_512 = nVarBranch.branch("1.1.2");
        id_tc26_signwithdigest_gost_3410_12_256 = nVarBranch.branch(b.VKID_VERSION_NAME);
        id_tc26_signwithdigest_gost_3410_12_512 = nVarBranch.branch("1.3.3");
        n nVarBranch2 = nVarBranch.branch("1.6");
        id_tc26_agreement = nVarBranch2;
        id_tc26_agreement_gost_3410_12_256 = nVarBranch2.branch("1");
        id_tc26_agreement_gost_3410_12_512 = nVarBranch2.branch("2");
        id_tc26_gost_3410_12_256_paramSetA = nVarBranch.branch("2.1.1.1");
        id_tc26_gost_3410_12_512_paramSetA = nVarBranch.branch("2.1.2.1");
        id_tc26_gost_3410_12_512_paramSetB = nVarBranch.branch("2.1.2.2");
        id_tc26_gost_3410_12_512_paramSetC = nVarBranch.branch("2.1.2.3");
        id_tc26_gost_28147_param_Z = nVarBranch.branch("2.5.1.1");
    }
}
