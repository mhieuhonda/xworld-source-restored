package xk;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    public static final n brainpoolP160r1;
    public static final n brainpoolP160t1;
    public static final n brainpoolP192r1;
    public static final n brainpoolP192t1;
    public static final n brainpoolP224r1;
    public static final n brainpoolP224t1;
    public static final n brainpoolP256r1;
    public static final n brainpoolP256t1;
    public static final n brainpoolP320r1;
    public static final n brainpoolP320t1;
    public static final n brainpoolP384r1;
    public static final n brainpoolP384t1;
    public static final n brainpoolP512r1;
    public static final n brainpoolP512t1;
    public static final n ecSign;
    public static final n ecSignWithRipemd160;
    public static final n ecSignWithSha1;
    public static final n ecc_brainpool;
    public static final n ellipticCurve;
    public static final n ripemd128;
    public static final n ripemd160;
    public static final n ripemd256;
    public static final n rsaSignatureWithripemd128;
    public static final n rsaSignatureWithripemd160;
    public static final n rsaSignatureWithripemd256;
    public static final n teleTrusTAlgorithm;
    public static final n teleTrusTRSAsignatureAlgorithm;
    public static final n versionOne;

    static {
        n nVar = new n("1.3.36.3");
        teleTrusTAlgorithm = nVar;
        ripemd160 = nVar.branch("2.1");
        ripemd128 = nVar.branch("2.2");
        ripemd256 = nVar.branch("2.3");
        n nVarBranch = nVar.branch("3.1");
        teleTrusTRSAsignatureAlgorithm = nVarBranch;
        rsaSignatureWithripemd160 = nVarBranch.branch("2");
        rsaSignatureWithripemd128 = nVarBranch.branch(o5.a.GPS_MEASUREMENT_3D);
        rsaSignatureWithripemd256 = nVarBranch.branch("4");
        n nVarBranch2 = nVar.branch("3.2");
        ecSign = nVarBranch2;
        ecSignWithSha1 = nVarBranch2.branch("1");
        ecSignWithRipemd160 = nVarBranch2.branch("2");
        n nVarBranch3 = nVar.branch("3.2.8");
        ecc_brainpool = nVarBranch3;
        n nVarBranch4 = nVarBranch3.branch("1");
        ellipticCurve = nVarBranch4;
        n nVarBranch5 = nVarBranch4.branch("1");
        versionOne = nVarBranch5;
        brainpoolP160r1 = nVarBranch5.branch("1");
        brainpoolP160t1 = nVarBranch5.branch("2");
        brainpoolP192r1 = nVarBranch5.branch(o5.a.GPS_MEASUREMENT_3D);
        brainpoolP192t1 = nVarBranch5.branch("4");
        brainpoolP224r1 = nVarBranch5.branch("5");
        brainpoolP224t1 = nVarBranch5.branch("6");
        brainpoolP256r1 = nVarBranch5.branch("7");
        brainpoolP256t1 = nVarBranch5.branch("8");
        brainpoolP320r1 = nVarBranch5.branch(DbParams.GZIP_DATA_ENCRYPT);
        brainpoolP320t1 = nVarBranch5.branch("10");
        brainpoolP384r1 = nVarBranch5.branch("11");
        brainpoolP384t1 = nVarBranch5.branch("12");
        brainpoolP512r1 = nVarBranch5.branch(DbParams.GZIP_TRANSPORT_ENCRYPT);
        brainpoolP512t1 = nVarBranch5.branch("14");
    }
}
