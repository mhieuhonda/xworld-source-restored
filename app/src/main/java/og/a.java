package og;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final u id_isismtt;
    public static final u id_isismtt_at;
    public static final u id_isismtt_at_PKReference;
    public static final u id_isismtt_at_additionalInformation;
    public static final u id_isismtt_at_admission;
    public static final u id_isismtt_at_certHash;
    public static final u id_isismtt_at_certInDirSince;
    public static final u id_isismtt_at_dateOfCertGen;
    public static final u id_isismtt_at_declarationOfMajority;
    public static final u id_isismtt_at_iCCSN;
    public static final u id_isismtt_at_liabilityLimitationFlag;
    public static final u id_isismtt_at_monetaryLimit;
    public static final u id_isismtt_at_nameAtBirth;
    public static final u id_isismtt_at_namingAuthorities;
    public static final u id_isismtt_at_procuration;
    public static final u id_isismtt_at_requestedCertificate;
    public static final u id_isismtt_at_restriction;
    public static final u id_isismtt_at_retrieveIfAllowed;
    public static final u id_isismtt_cp;
    public static final u id_isismtt_cp_accredited;

    static {
        u uVar = new u("1.3.36.8");
        id_isismtt = uVar;
        u uVarBranch = uVar.branch("1");
        id_isismtt_cp = uVarBranch;
        id_isismtt_cp_accredited = uVarBranch.branch("1");
        u uVarBranch2 = uVar.branch(o5.a.GPS_MEASUREMENT_3D);
        id_isismtt_at = uVarBranch2;
        id_isismtt_at_dateOfCertGen = uVarBranch2.branch("1");
        id_isismtt_at_procuration = uVarBranch2.branch("2");
        id_isismtt_at_admission = uVarBranch2.branch(o5.a.GPS_MEASUREMENT_3D);
        id_isismtt_at_monetaryLimit = uVarBranch2.branch("4");
        id_isismtt_at_declarationOfMajority = uVarBranch2.branch("5");
        id_isismtt_at_iCCSN = uVarBranch2.branch("6");
        id_isismtt_at_PKReference = uVarBranch2.branch("7");
        id_isismtt_at_restriction = uVarBranch2.branch("8");
        id_isismtt_at_retrieveIfAllowed = uVarBranch2.branch(DbParams.GZIP_DATA_ENCRYPT);
        id_isismtt_at_requestedCertificate = uVarBranch2.branch("10");
        id_isismtt_at_namingAuthorities = uVarBranch2.branch("11");
        id_isismtt_at_certInDirSince = uVarBranch2.branch("12");
        id_isismtt_at_certHash = uVarBranch2.branch(DbParams.GZIP_TRANSPORT_ENCRYPT);
        id_isismtt_at_nameAtBirth = uVarBranch2.branch("14");
        id_isismtt_at_additionalInformation = uVarBranch2.branch("15");
        id_isismtt_at_liabilityLimitationFlag = new u("0.2.262.1.10.12.0");
    }
}
