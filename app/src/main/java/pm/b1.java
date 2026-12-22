package pm;

import java.math.BigInteger;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f37670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f37672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f37673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f37674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f37675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f37676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f37677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f37678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f37679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f37680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f37681m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f37682n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f37683o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f37684p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f37685q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f37686r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f37687s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f37688t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f37689u;

    public b1() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        if (getV() != b1Var.getV()) {
            return false;
        }
        if (getHash() == null ? b1Var.getHash() != null : !getHash().equals(b1Var.getHash())) {
            return false;
        }
        if (getNonceRaw() == null ? b1Var.getNonceRaw() != null : !getNonceRaw().equals(b1Var.getNonceRaw())) {
            return false;
        }
        if (getBlockHash() == null ? b1Var.getBlockHash() != null : !getBlockHash().equals(b1Var.getBlockHash())) {
            return false;
        }
        if (getBlockNumberRaw() == null ? b1Var.getBlockNumberRaw() != null : !getBlockNumberRaw().equals(b1Var.getBlockNumberRaw())) {
            return false;
        }
        if (getTransactionIndexRaw() == null ? b1Var.getTransactionIndexRaw() != null : !getTransactionIndexRaw().equals(b1Var.getTransactionIndexRaw())) {
            return false;
        }
        if (getFrom() == null ? b1Var.getFrom() != null : !getFrom().equals(b1Var.getFrom())) {
            return false;
        }
        if (getTo() == null ? b1Var.getTo() != null : !getTo().equals(b1Var.getTo())) {
            return false;
        }
        if (getValueRaw() == null ? b1Var.getValueRaw() != null : !getValueRaw().equals(b1Var.getValueRaw())) {
            return false;
        }
        if (getGasPriceRaw() == null ? b1Var.getGasPriceRaw() != null : !getGasPriceRaw().equals(b1Var.getGasPriceRaw())) {
            return false;
        }
        if (getGasRaw() == null ? b1Var.getGasRaw() != null : !getGasRaw().equals(b1Var.getGasRaw())) {
            return false;
        }
        if (getInput() == null ? b1Var.getInput() != null : !getInput().equals(b1Var.getInput())) {
            return false;
        }
        if (getCreates() == null ? b1Var.getCreates() != null : !getCreates().equals(b1Var.getCreates())) {
            return false;
        }
        if (getPublicKey() == null ? b1Var.getPublicKey() != null : !getPublicKey().equals(b1Var.getPublicKey())) {
            return false;
        }
        if (getRaw() == null ? b1Var.getRaw() != null : !getRaw().equals(b1Var.getRaw())) {
            return false;
        }
        if (getR() == null ? b1Var.getR() != null : !getR().equals(b1Var.getR())) {
            return false;
        }
        if (getType() == null ? b1Var.getType() != null : !getType().equals(b1Var.getType())) {
            return false;
        }
        if (getMaxFeePerGas() == null ? b1Var.getMaxFeePerGas() != null : !getMaxFeePerGas().equals(b1Var.getMaxFeePerGas())) {
            return false;
        }
        if (getMaxPriorityFeePerGas() == null ? b1Var.getMaxPriorityFeePerGas() != null : !getMaxPriorityFeePerGas().equals(b1Var.getMaxPriorityFeePerGas())) {
            return false;
        }
        if (getAccessList() == null ? b1Var.getAccessList() == null : getAccessList().equals(b1Var.getAccessList())) {
            return getS() != null ? getS().equals(b1Var.getS()) : b1Var.getS() == null;
        }
        return false;
    }

    public List<Object> getAccessList() {
        return this.f37689u;
    }

    public String getBlockHash() {
        return this.f37671c;
    }

    public BigInteger getBlockNumber() {
        return um.j.decodeQuantity(this.f37672d);
    }

    public String getBlockNumberRaw() {
        return this.f37672d;
    }

    public Long getChainId() {
        long j10 = this.f37685q;
        if (j10 == 27 || j10 == 28) {
            return null;
        }
        return Long.valueOf((j10 - 35) / 2);
    }

    public String getCreates() {
        return this.f37680l;
    }

    public String getFrom() {
        return this.f37674f;
    }

    public BigInteger getGas() {
        return um.j.decodeQuantity(this.f37678j);
    }

    public BigInteger getGasPrice() {
        return um.j.decodeQuantity(this.f37677i);
    }

    public String getGasPriceRaw() {
        return this.f37677i;
    }

    public String getGasRaw() {
        return this.f37678j;
    }

    public String getHash() {
        return this.f37669a;
    }

    public String getInput() {
        return this.f37679k;
    }

    public String getMaxFeePerGas() {
        return this.f37687s;
    }

    public String getMaxPriorityFeePerGas() {
        return this.f37688t;
    }

    public BigInteger getNonce() {
        return um.j.decodeQuantity(this.f37670b);
    }

    public String getNonceRaw() {
        return this.f37670b;
    }

    public String getPublicKey() {
        return this.f37681m;
    }

    public String getR() {
        return this.f37683o;
    }

    public String getRaw() {
        return this.f37682n;
    }

    public String getS() {
        return this.f37684p;
    }

    public String getTo() {
        return this.f37675g;
    }

    public BigInteger getTransactionIndex() {
        return um.j.decodeQuantity(this.f37673e);
    }

    public String getTransactionIndexRaw() {
        return this.f37673e;
    }

    public String getType() {
        return this.f37686r;
    }

    public long getV() {
        return this.f37685q;
    }

    public BigInteger getValue() {
        return um.j.decodeQuantity(this.f37676h);
    }

    public String getValueRaw() {
        return this.f37676h;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((getHash() != null ? getHash().hashCode() : 0) * 31) + (getNonceRaw() != null ? getNonceRaw().hashCode() : 0)) * 31) + (getBlockHash() != null ? getBlockHash().hashCode() : 0)) * 31) + (getBlockNumberRaw() != null ? getBlockNumberRaw().hashCode() : 0)) * 31) + (getTransactionIndexRaw() != null ? getTransactionIndexRaw().hashCode() : 0)) * 31) + (getFrom() != null ? getFrom().hashCode() : 0)) * 31) + (getTo() != null ? getTo().hashCode() : 0)) * 31) + (getValueRaw() != null ? getValueRaw().hashCode() : 0)) * 31) + (getGasPriceRaw() != null ? getGasPriceRaw().hashCode() : 0)) * 31) + (getGasRaw() != null ? getGasRaw().hashCode() : 0)) * 31) + (getInput() != null ? getInput().hashCode() : 0)) * 31) + (getCreates() != null ? getCreates().hashCode() : 0)) * 31) + (getPublicKey() != null ? getPublicKey().hashCode() : 0)) * 31) + (getRaw() != null ? getRaw().hashCode() : 0)) * 31) + (getR() != null ? getR().hashCode() : 0)) * 31) + (getS() != null ? getS().hashCode() : 0)) * 31) + BigInteger.valueOf(getV()).hashCode()) * 31) + (getType() != null ? getType().hashCode() : 0)) * 31) + (getMaxFeePerGas() != null ? getMaxFeePerGas().hashCode() : 0)) * 31) + (getMaxPriorityFeePerGas() != null ? getMaxPriorityFeePerGas().hashCode() : 0)) * 31) + (getAccessList() != null ? getAccessList().hashCode() : 0);
    }

    public void setAccessList(List<Object> list) {
        this.f37689u = list;
    }

    public void setBlockHash(String str) {
        this.f37671c = str;
    }

    public void setBlockNumber(String str) {
        this.f37672d = str;
    }

    public void setCreates(String str) {
        this.f37680l = str;
    }

    public void setFrom(String str) {
        this.f37674f = str;
    }

    public void setGas(String str) {
        this.f37678j = str;
    }

    public void setGasPrice(String str) {
        this.f37677i = str;
    }

    public void setHash(String str) {
        this.f37669a = str;
    }

    public void setInput(String str) {
        this.f37679k = str;
    }

    public void setMaxFeePerGas(String str) {
        this.f37687s = str;
    }

    public void setMaxPriorityFeePerGas(String str) {
        this.f37688t = str;
    }

    public void setNonce(String str) {
        this.f37670b = str;
    }

    public void setPublicKey(String str) {
        this.f37681m = str;
    }

    public void setR(String str) {
        this.f37683o = str;
    }

    public void setRaw(String str) {
        this.f37682n = str;
    }

    public void setS(String str) {
        this.f37684p = str;
    }

    public void setTo(String str) {
        this.f37675g = str;
    }

    public void setTransactionIndex(String str) {
        this.f37673e = str;
    }

    public void setType(String str) {
        this.f37686r = str;
    }

    public void setV(Object obj) {
        if (obj instanceof String) {
            this.f37685q = um.j.toBigInt((String) obj).longValue();
        } else if (obj instanceof Integer) {
            this.f37685q = ((Integer) obj).longValue();
        } else {
            this.f37685q = ((Long) obj).longValue();
        }
    }

    public void setValue(String str) {
        this.f37676h = str;
    }

    public b1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, long j10, String str17, String str18, String str19, List list) {
        this.f37669a = str;
        this.f37670b = str2;
        this.f37671c = str3;
        this.f37672d = str4;
        this.f37673e = str5;
        this.f37674f = str6;
        this.f37675g = str7;
        this.f37676h = str8;
        this.f37677i = str10;
        this.f37678j = str9;
        this.f37679k = str11;
        this.f37680l = str12;
        this.f37681m = str13;
        this.f37682n = str14;
        this.f37683o = str15;
        this.f37684p = str16;
        this.f37685q = j10;
        this.f37686r = str17;
        this.f37687s = str18;
        this.f37688t = str19;
        this.f37689u = list;
    }
}
