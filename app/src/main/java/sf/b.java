package sf;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    public static final u brainpoolP160r1;
    public static final u brainpoolP160t1;
    public static final u brainpoolP192r1;
    public static final u brainpoolP192t1;
    public static final u brainpoolP224r1;
    public static final u brainpoolP224t1;
    public static final u brainpoolP256r1;
    public static final u brainpoolP256t1;
    public static final u brainpoolP320r1;
    public static final u brainpoolP320t1;
    public static final u brainpoolP384r1;
    public static final u brainpoolP384t1;
    public static final u brainpoolP512r1;
    public static final u brainpoolP512t1;
    public static final u ecSign;
    public static final u ecSignWithRipemd160;
    public static final u ecSignWithSha1;
    public static final u ecc_brainpool;
    public static final u ellipticCurve;
    public static final u ripemd128;
    public static final u ripemd160;
    public static final u ripemd256;
    public static final u rsaSignatureWithripemd128;
    public static final u rsaSignatureWithripemd160;
    public static final u rsaSignatureWithripemd256;
    public static final u teleTrusTAlgorithm;
    public static final u teleTrusTRSAsignatureAlgorithm;
    public static final u versionOne;

    static {
        u uVar = new u("1.3.36.3");
        teleTrusTAlgorithm = uVar;
        ripemd160 = uVar.branch("2.1");
        ripemd128 = uVar.branch("2.2");
        ripemd256 = uVar.branch("2.3");
        u uVarBranch = uVar.branch("3.1");
        teleTrusTRSAsignatureAlgorithm = uVarBranch;
        rsaSignatureWithripemd160 = uVarBranch.branch("2");
        rsaSignatureWithripemd128 = uVarBranch.branch(o5.a.GPS_MEASUREMENT_3D);
        rsaSignatureWithripemd256 = uVarBranch.branch("4");
        u uVarBranch2 = uVar.branch("3.2");
        ecSign = uVarBranch2;
        ecSignWithSha1 = uVarBranch2.branch("1");
        ecSignWithRipemd160 = uVarBranch2.branch("2");
        u uVarBranch3 = uVar.branch("3.2.8");
        ecc_brainpool = uVarBranch3;
        u uVarBranch4 = uVarBranch3.branch("1");
        ellipticCurve = uVarBranch4;
        u uVarBranch5 = uVarBranch4.branch("1");
        versionOne = uVarBranch5;
        brainpoolP160r1 = uVarBranch5.branch("1");
        brainpoolP160t1 = uVarBranch5.branch("2");
        brainpoolP192r1 = uVarBranch5.branch(o5.a.GPS_MEASUREMENT_3D);
        brainpoolP192t1 = uVarBranch5.branch("4");
        brainpoolP224r1 = uVarBranch5.branch("5");
        brainpoolP224t1 = uVarBranch5.branch("6");
        brainpoolP256r1 = uVarBranch5.branch("7");
        brainpoolP256t1 = uVarBranch5.branch("8");
        brainpoolP320r1 = uVarBranch5.branch(DbParams.GZIP_DATA_ENCRYPT);
        brainpoolP320t1 = uVarBranch5.branch("10");
        brainpoolP384r1 = uVarBranch5.branch("11");
        brainpoolP384t1 = uVarBranch5.branch("12");
        brainpoolP512r1 = uVarBranch5.branch(DbParams.GZIP_TRANSPORT_ENCRYPT);
        brainpoolP512t1 = uVarBranch5.branch("14");
    }
}
