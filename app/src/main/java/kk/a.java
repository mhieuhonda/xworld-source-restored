package kk;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final n GOST_id;
    public static final n gostR28147_gcfb;
    public static final n gostR3410_2001;
    public static final n gostR3410_2001DH;
    public static final n gostR3410_2001_CryptoPro_A;
    public static final n gostR3410_2001_CryptoPro_B;
    public static final n gostR3410_2001_CryptoPro_C;
    public static final n gostR3410_2001_CryptoPro_ESDH;
    public static final n gostR3410_2001_CryptoPro_XchA;
    public static final n gostR3410_2001_CryptoPro_XchB;
    public static final n gostR3410_94;
    public static final n gostR3410_94_CryptoPro_A;
    public static final n gostR3410_94_CryptoPro_B;
    public static final n gostR3410_94_CryptoPro_C;
    public static final n gostR3410_94_CryptoPro_D;
    public static final n gostR3410_94_CryptoPro_XchA;
    public static final n gostR3410_94_CryptoPro_XchB;
    public static final n gostR3410_94_CryptoPro_XchC;
    public static final n gostR3411;
    public static final n gostR3411Hmac;
    public static final n gostR3411_94_CryptoProParamSet;
    public static final n gostR3411_94_with_gostR3410_2001;
    public static final n gostR3411_94_with_gostR3410_94;
    public static final n gost_ElSgDH3410_1;
    public static final n gost_ElSgDH3410_default;
    public static final n id_Gost28147_89_CryptoPro_A_ParamSet;
    public static final n id_Gost28147_89_CryptoPro_B_ParamSet;
    public static final n id_Gost28147_89_CryptoPro_C_ParamSet;
    public static final n id_Gost28147_89_CryptoPro_D_ParamSet;
    public static final n id_Gost28147_89_CryptoPro_KeyWrap;
    public static final n id_Gost28147_89_CryptoPro_TestParamSet;
    public static final n id_Gost28147_89_None_KeyWrap;

    static {
        n nVar = new n("1.2.643.2.2");
        GOST_id = nVar;
        gostR3411 = nVar.branch(DbParams.GZIP_DATA_ENCRYPT);
        gostR3411Hmac = nVar.branch("10");
        id_Gost28147_89_None_KeyWrap = nVar.branch("13.0");
        id_Gost28147_89_CryptoPro_KeyWrap = nVar.branch("13.1");
        gostR28147_gcfb = nVar.branch("21");
        id_Gost28147_89_CryptoPro_TestParamSet = nVar.branch("31.0");
        id_Gost28147_89_CryptoPro_A_ParamSet = nVar.branch("31.1");
        id_Gost28147_89_CryptoPro_B_ParamSet = nVar.branch("31.2");
        id_Gost28147_89_CryptoPro_C_ParamSet = nVar.branch("31.3");
        id_Gost28147_89_CryptoPro_D_ParamSet = nVar.branch("31.4");
        gostR3410_94 = nVar.branch("20");
        gostR3410_2001 = nVar.branch("19");
        gostR3411_94_with_gostR3410_94 = nVar.branch("4");
        gostR3411_94_with_gostR3410_2001 = nVar.branch(o5.a.GPS_MEASUREMENT_3D);
        gostR3411_94_CryptoProParamSet = nVar.branch("30.1");
        gostR3410_94_CryptoPro_A = nVar.branch("32.2");
        gostR3410_94_CryptoPro_B = nVar.branch("32.3");
        gostR3410_94_CryptoPro_C = nVar.branch("32.4");
        gostR3410_94_CryptoPro_D = nVar.branch("32.5");
        gostR3410_94_CryptoPro_XchA = nVar.branch("33.1");
        gostR3410_94_CryptoPro_XchB = nVar.branch("33.2");
        gostR3410_94_CryptoPro_XchC = nVar.branch("33.3");
        gostR3410_2001_CryptoPro_A = nVar.branch("35.1");
        gostR3410_2001_CryptoPro_B = nVar.branch("35.2");
        gostR3410_2001_CryptoPro_C = nVar.branch("35.3");
        gostR3410_2001_CryptoPro_XchA = nVar.branch("36.0");
        gostR3410_2001_CryptoPro_XchB = nVar.branch("36.1");
        gost_ElSgDH3410_default = nVar.branch("36.0");
        gost_ElSgDH3410_1 = nVar.branch("36.1");
        gostR3410_2001_CryptoPro_ESDH = nVar.branch("96");
        gostR3410_2001DH = nVar.branch("98");
    }
}
