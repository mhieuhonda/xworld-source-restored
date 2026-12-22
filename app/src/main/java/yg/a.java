package yg;

import java.util.Map;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final String ACCEPTABLE_EC_CURVES = "acceptableEcCurves";
    public static final String ADDITIONAL_EC_PARAMETERS = "additionalEcParameters";
    public static final String DH_DEFAULT_PARAMS = "DhDefaultParams";
    public static final String EC_IMPLICITLY_CA = "ecImplicitlyCa";
    public static final String THREAD_LOCAL_DH_DEFAULT_PARAMS = "threadLocalDhDefaultParams";
    public static final String THREAD_LOCAL_EC_IMPLICITLY_CA = "threadLocalEcImplicitlyCa";

    void addAlgorithm(String str, String str2);

    void addAlgorithm(String str, String str2, Map<String, String> map);

    void addAlgorithm(String str, u uVar, String str2);

    void addAlgorithm(String str, u uVar, String str2, Map<String, String> map);

    void addAttributes(String str, Map<String, String> map);

    void addKeyInfoConverter(u uVar, zg.b bVar);

    zg.b getKeyInfoConverter(u uVar);

    boolean hasAlgorithm(String str, String str2);

    void setParameter(String str, Object obj);
}
