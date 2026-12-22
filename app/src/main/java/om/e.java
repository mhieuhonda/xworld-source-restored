package om;

import java.math.BigInteger;
import um.j;

/* JADX INFO: loaded from: classes7.dex */
public class e {
    public static final BigInteger DEFAULT_GAS = BigInteger.valueOf(9000);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f34380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f34381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f34382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f34383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f34384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BigInteger f34385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f34386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BigInteger f34387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BigInteger f34388j;

    public e(String str, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, String str2, BigInteger bigInteger4, String str3) {
        this(str, bigInteger, bigInteger2, bigInteger3, str2, bigInteger4, str3, null, null, null);
    }

    public static String a(BigInteger bigInteger) {
        if (bigInteger != null) {
            return j.encodeQuantity(bigInteger);
        }
        return null;
    }

    public static e createContractTransaction(String str, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, String str2) {
        return new e(str, bigInteger, bigInteger2, bigInteger3, null, bigInteger4, str2);
    }

    public static e createEthCallTransaction(String str, String str2, String str3) {
        return new e(str, null, null, null, str2, null, str3);
    }

    public static e createEtherTransaction(String str, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, String str2, BigInteger bigInteger4) {
        return new e(str, bigInteger, bigInteger2, bigInteger3, str2, bigInteger4, null);
    }

    public static e createFunctionCallTransaction(String str, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, String str2, BigInteger bigInteger4, String str3) {
        return new e(str, bigInteger, bigInteger2, bigInteger3, str2, bigInteger4, str3);
    }

    public Long getChainId() {
        return this.f34386h;
    }

    public String getData() {
        return this.f34384f;
    }

    public String getFrom() {
        return this.f34379a;
    }

    public String getGas() {
        return a(this.f34381c);
    }

    public String getGasPrice() {
        return a(this.f34382d);
    }

    public BigInteger getMaxFeePerGas() {
        return this.f34388j;
    }

    public BigInteger getMaxPriorityFeePerGas() {
        return this.f34387i;
    }

    public String getNonce() {
        return a(this.f34385g);
    }

    public String getTo() {
        return this.f34380b;
    }

    public String getValue() {
        return a(this.f34383e);
    }

    public e(String str, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, String str2, BigInteger bigInteger4, String str3, Long l10, BigInteger bigInteger5, BigInteger bigInteger6) {
        this.f34386h = l10;
        this.f34379a = str;
        this.f34380b = str2;
        this.f34381c = bigInteger3;
        this.f34382d = bigInteger2;
        this.f34383e = bigInteger4;
        if (str3 != null) {
            this.f34384f = j.prependHexPrefix(str3);
        }
        this.f34385g = bigInteger;
        this.f34387i = bigInteger5;
        this.f34388j = bigInteger6;
    }

    public static e createContractTransaction(String str, BigInteger bigInteger, BigInteger bigInteger2, String str2) {
        return createContractTransaction(str, bigInteger, bigInteger2, null, null, str2);
    }

    public static e createFunctionCallTransaction(String str, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, String str2, String str3) {
        return new e(str, bigInteger, bigInteger2, bigInteger3, str2, null, str3);
    }
}
