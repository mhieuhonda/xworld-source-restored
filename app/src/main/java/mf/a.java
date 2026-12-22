package mf;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final u GOST_id;
    public static final u gostR28147_gcfb;
    public static final u gostR3410_2001;
    public static final u gostR3410_2001DH;
    public static final u gostR3410_2001_CryptoPro_A;
    public static final u gostR3410_2001_CryptoPro_B;
    public static final u gostR3410_2001_CryptoPro_C;
    public static final u gostR3410_2001_CryptoPro_ESDH;
    public static final u gostR3410_2001_CryptoPro_XchA;
    public static final u gostR3410_2001_CryptoPro_XchB;
    public static final u gostR3410_94;
    public static final u gostR3410_94_CryptoPro_A;
    public static final u gostR3410_94_CryptoPro_B;
    public static final u gostR3410_94_CryptoPro_C;
    public static final u gostR3410_94_CryptoPro_D;
    public static final u gostR3410_94_CryptoPro_XchA;
    public static final u gostR3410_94_CryptoPro_XchB;
    public static final u gostR3410_94_CryptoPro_XchC;
    public static final u gostR3411;
    public static final u gostR3411Hmac;
    public static final u gostR3411_94_CryptoProParamSet;
    public static final u gostR3411_94_with_gostR3410_2001;
    public static final u gostR3411_94_with_gostR3410_94;
    public static final u id_Gost28147_89_CryptoPro_A_ParamSet;
    public static final u id_Gost28147_89_CryptoPro_B_ParamSet;
    public static final u id_Gost28147_89_CryptoPro_C_ParamSet;
    public static final u id_Gost28147_89_CryptoPro_D_ParamSet;
    public static final u id_Gost28147_89_CryptoPro_KeyWrap;
    public static final u id_Gost28147_89_CryptoPro_TestParamSet;
    public static final u id_Gost28147_89_None_KeyWrap;

    static {
        u uVar = new u("1.2.643.2.2");
        GOST_id = uVar;
        gostR3411 = uVar.branch(DbParams.GZIP_DATA_ENCRYPT);
        gostR3411Hmac = uVar.branch("10");
        id_Gost28147_89_None_KeyWrap = uVar.branch("13.0");
        id_Gost28147_89_CryptoPro_KeyWrap = uVar.branch("13.1");
        gostR28147_gcfb = uVar.branch("21");
        id_Gost28147_89_CryptoPro_TestParamSet = uVar.branch("31.0");
        id_Gost28147_89_CryptoPro_A_ParamSet = uVar.branch("31.1");
        id_Gost28147_89_CryptoPro_B_ParamSet = uVar.branch("31.2");
        id_Gost28147_89_CryptoPro_C_ParamSet = uVar.branch("31.3");
        id_Gost28147_89_CryptoPro_D_ParamSet = uVar.branch("31.4");
        gostR3410_94 = uVar.branch("20");
        gostR3410_2001 = uVar.branch("19");
        gostR3411_94_with_gostR3410_94 = uVar.branch("4");
        gostR3411_94_with_gostR3410_2001 = uVar.branch(o5.a.GPS_MEASUREMENT_3D);
        gostR3411_94_CryptoProParamSet = uVar.branch("30.1");
        gostR3410_94_CryptoPro_A = uVar.branch("32.2");
        gostR3410_94_CryptoPro_B = uVar.branch("32.3");
        gostR3410_94_CryptoPro_C = uVar.branch("32.4");
        gostR3410_94_CryptoPro_D = uVar.branch("32.5");
        gostR3410_94_CryptoPro_XchA = uVar.branch("33.1");
        gostR3410_94_CryptoPro_XchB = uVar.branch("33.2");
        gostR3410_94_CryptoPro_XchC = uVar.branch("33.3");
        gostR3410_2001_CryptoPro_A = uVar.branch("35.1");
        gostR3410_2001_CryptoPro_B = uVar.branch("35.2");
        gostR3410_2001_CryptoPro_C = uVar.branch("35.3");
        gostR3410_2001_CryptoPro_XchA = uVar.branch("36.0");
        gostR3410_2001_CryptoPro_XchB = uVar.branch("36.1");
        gostR3410_2001_CryptoPro_ESDH = uVar.branch("96");
        gostR3410_2001DH = uVar.branch("98");
    }
}
