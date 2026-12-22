package ig;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final u algorithm;
    public static final u bsi_de;
    public static final u ecdsa_plain_RIPEMD160;
    public static final u ecdsa_plain_SHA1;
    public static final u ecdsa_plain_SHA224;
    public static final u ecdsa_plain_SHA256;
    public static final u ecdsa_plain_SHA384;
    public static final u ecdsa_plain_SHA3_224;
    public static final u ecdsa_plain_SHA3_256;
    public static final u ecdsa_plain_SHA3_384;
    public static final u ecdsa_plain_SHA3_512;
    public static final u ecdsa_plain_SHA512;
    public static final u ecdsa_plain_signatures;
    public static final u ecka_eg;
    public static final u ecka_eg_SessionKDF;
    public static final u ecka_eg_SessionKDF_3DES;
    public static final u ecka_eg_SessionKDF_AES128;
    public static final u ecka_eg_SessionKDF_AES192;
    public static final u ecka_eg_SessionKDF_AES256;
    public static final u ecka_eg_X963kdf;
    public static final u ecka_eg_X963kdf_RIPEMD160;
    public static final u ecka_eg_X963kdf_SHA1;
    public static final u ecka_eg_X963kdf_SHA224;
    public static final u ecka_eg_X963kdf_SHA256;
    public static final u ecka_eg_X963kdf_SHA384;
    public static final u ecka_eg_X963kdf_SHA512;
    public static final u id_ecc;

    static {
        u uVar = new u("0.4.0.127.0.7");
        bsi_de = uVar;
        u uVarBranch = uVar.branch("1.1");
        id_ecc = uVarBranch;
        u uVarBranch2 = uVarBranch.branch("4.1");
        ecdsa_plain_signatures = uVarBranch2;
        ecdsa_plain_SHA1 = uVarBranch2.branch("1");
        ecdsa_plain_SHA224 = uVarBranch2.branch("2");
        ecdsa_plain_SHA256 = uVarBranch2.branch(o5.a.GPS_MEASUREMENT_3D);
        ecdsa_plain_SHA384 = uVarBranch2.branch("4");
        ecdsa_plain_SHA512 = uVarBranch2.branch("5");
        ecdsa_plain_RIPEMD160 = uVarBranch2.branch("6");
        ecdsa_plain_SHA3_224 = uVarBranch2.branch("8");
        ecdsa_plain_SHA3_256 = uVarBranch2.branch(DbParams.GZIP_DATA_ENCRYPT);
        ecdsa_plain_SHA3_384 = uVarBranch2.branch("10");
        ecdsa_plain_SHA3_512 = uVarBranch2.branch("11");
        algorithm = uVar.branch("1");
        u uVarBranch3 = uVarBranch.branch("5.1");
        ecka_eg = uVarBranch3;
        u uVarBranch4 = uVarBranch3.branch("1");
        ecka_eg_X963kdf = uVarBranch4;
        ecka_eg_X963kdf_SHA1 = uVarBranch4.branch("1");
        ecka_eg_X963kdf_SHA224 = uVarBranch4.branch("2");
        ecka_eg_X963kdf_SHA256 = uVarBranch4.branch(o5.a.GPS_MEASUREMENT_3D);
        ecka_eg_X963kdf_SHA384 = uVarBranch4.branch("4");
        ecka_eg_X963kdf_SHA512 = uVarBranch4.branch("5");
        ecka_eg_X963kdf_RIPEMD160 = uVarBranch4.branch("6");
        u uVarBranch5 = uVarBranch3.branch("2");
        ecka_eg_SessionKDF = uVarBranch5;
        ecka_eg_SessionKDF_3DES = uVarBranch5.branch("1");
        ecka_eg_SessionKDF_AES128 = uVarBranch5.branch("2");
        ecka_eg_SessionKDF_AES192 = uVarBranch5.branch(o5.a.GPS_MEASUREMENT_3D);
        ecka_eg_SessionKDF_AES256 = uVarBranch5.branch("4");
    }
}
