package nk;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final n id_isismtt;
    public static final n id_isismtt_at;
    public static final n id_isismtt_at_PKReference;
    public static final n id_isismtt_at_additionalInformation;
    public static final n id_isismtt_at_admission;
    public static final n id_isismtt_at_certHash;
    public static final n id_isismtt_at_certInDirSince;
    public static final n id_isismtt_at_dateOfCertGen;
    public static final n id_isismtt_at_declarationOfMajority;
    public static final n id_isismtt_at_iCCSN;
    public static final n id_isismtt_at_liabilityLimitationFlag;
    public static final n id_isismtt_at_monetaryLimit;
    public static final n id_isismtt_at_nameAtBirth;
    public static final n id_isismtt_at_namingAuthorities;
    public static final n id_isismtt_at_procuration;
    public static final n id_isismtt_at_requestedCertificate;
    public static final n id_isismtt_at_restriction;
    public static final n id_isismtt_at_retrieveIfAllowed;
    public static final n id_isismtt_cp;
    public static final n id_isismtt_cp_accredited;

    static {
        n nVar = new n("1.3.36.8");
        id_isismtt = nVar;
        n nVarBranch = nVar.branch("1");
        id_isismtt_cp = nVarBranch;
        id_isismtt_cp_accredited = nVarBranch.branch("1");
        n nVarBranch2 = nVar.branch(o5.a.GPS_MEASUREMENT_3D);
        id_isismtt_at = nVarBranch2;
        id_isismtt_at_dateOfCertGen = nVarBranch2.branch("1");
        id_isismtt_at_procuration = nVarBranch2.branch("2");
        id_isismtt_at_admission = nVarBranch2.branch(o5.a.GPS_MEASUREMENT_3D);
        id_isismtt_at_monetaryLimit = nVarBranch2.branch("4");
        id_isismtt_at_declarationOfMajority = nVarBranch2.branch("5");
        id_isismtt_at_iCCSN = nVarBranch2.branch("6");
        id_isismtt_at_PKReference = nVarBranch2.branch("7");
        id_isismtt_at_restriction = nVarBranch2.branch("8");
        id_isismtt_at_retrieveIfAllowed = nVarBranch2.branch(DbParams.GZIP_DATA_ENCRYPT);
        id_isismtt_at_requestedCertificate = nVarBranch2.branch("10");
        id_isismtt_at_namingAuthorities = nVarBranch2.branch("11");
        id_isismtt_at_certInDirSince = nVarBranch2.branch("12");
        id_isismtt_at_certHash = nVarBranch2.branch(DbParams.GZIP_TRANSPORT_ENCRYPT);
        id_isismtt_at_nameAtBirth = nVarBranch2.branch("14");
        id_isismtt_at_additionalInformation = nVarBranch2.branch("15");
        id_isismtt_at_liabilityLimitationFlag = new n("0.2.262.1.10.12.0");
    }
}
