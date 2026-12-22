package pm;

import java.math.BigInteger;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f37691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f37693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f37694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f37695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f37696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f37697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f37698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f37699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f37700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f37701l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f37702m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f37703n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f37704o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f37705p;

    public c1() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        if (getTransactionHash() == null ? c1Var.getTransactionHash() != null : !getTransactionHash().equals(c1Var.getTransactionHash())) {
            return false;
        }
        String str = this.f37691b;
        if (str == null ? c1Var.f37691b != null : !str.equals(c1Var.f37691b)) {
            return false;
        }
        if (getBlockHash() == null ? c1Var.getBlockHash() != null : !getBlockHash().equals(c1Var.getBlockHash())) {
            return false;
        }
        String str2 = this.f37693d;
        if (str2 == null ? c1Var.f37693d != null : !str2.equals(c1Var.f37693d)) {
            return false;
        }
        String str3 = this.f37694e;
        if (str3 == null ? c1Var.f37694e != null : !str3.equals(c1Var.f37694e)) {
            return false;
        }
        String str4 = this.f37695f;
        if (str4 == null ? c1Var.f37695f != null : !str4.equals(c1Var.f37695f)) {
            return false;
        }
        if (getContractAddress() == null ? c1Var.getContractAddress() != null : !getContractAddress().equals(c1Var.getContractAddress())) {
            return false;
        }
        if (getRoot() == null ? c1Var.getRoot() != null : !getRoot().equals(c1Var.getRoot())) {
            return false;
        }
        if (getStatus() == null ? c1Var.getStatus() != null : !getStatus().equals(c1Var.getStatus())) {
            return false;
        }
        if (getFrom() == null ? c1Var.getFrom() != null : !getFrom().equals(c1Var.getFrom())) {
            return false;
        }
        if (getTo() == null ? c1Var.getTo() != null : !getTo().equals(c1Var.getTo())) {
            return false;
        }
        if (getLogs() == null ? c1Var.getLogs() != null : !getLogs().equals(c1Var.getLogs())) {
            return false;
        }
        if (getLogsBloom() == null ? c1Var.getLogsBloom() != null : !getLogsBloom().equals(c1Var.getLogsBloom())) {
            return false;
        }
        if (getType() == null ? c1Var.getType() != null : !getType().equals(c1Var.getType())) {
            return false;
        }
        if (getEffectiveGasPrice() == null ? c1Var.getEffectiveGasPrice() == null : getEffectiveGasPrice().equals(c1Var.getEffectiveGasPrice())) {
            return getRevertReason() != null ? getRevertReason().equals(c1Var.getRevertReason()) : c1Var.getRevertReason() == null;
        }
        return false;
    }

    public String getBlockHash() {
        return this.f37692c;
    }

    public BigInteger getBlockNumber() {
        return um.j.decodeQuantity(this.f37693d);
    }

    public String getBlockNumberRaw() {
        return this.f37693d;
    }

    public String getContractAddress() {
        return this.f37696g;
    }

    public BigInteger getCumulativeGasUsed() {
        return um.j.decodeQuantity(this.f37694e);
    }

    public String getCumulativeGasUsedRaw() {
        return this.f37694e;
    }

    public String getEffectiveGasPrice() {
        return this.f37705p;
    }

    public String getFrom() {
        return this.f37699j;
    }

    public BigInteger getGasUsed() {
        return um.j.decodeQuantity(this.f37695f);
    }

    public String getGasUsedRaw() {
        return this.f37695f;
    }

    public List<o0> getLogs() {
        return this.f37701l;
    }

    public String getLogsBloom() {
        return this.f37702m;
    }

    public String getRevertReason() {
        return this.f37703n;
    }

    public String getRoot() {
        return this.f37697h;
    }

    public String getStatus() {
        return this.f37698i;
    }

    public String getTo() {
        return this.f37700k;
    }

    public String getTransactionHash() {
        return this.f37690a;
    }

    public BigInteger getTransactionIndex() {
        return um.j.decodeQuantity(this.f37691b);
    }

    public String getTransactionIndexRaw() {
        return this.f37691b;
    }

    public String getType() {
        return this.f37704o;
    }

    public int hashCode() {
        int iHashCode = (getTransactionHash() != null ? getTransactionHash().hashCode() : 0) * 31;
        String str = this.f37691b;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (getBlockHash() != null ? getBlockHash().hashCode() : 0)) * 31;
        String str2 = this.f37693d;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f37694e;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f37695f;
        return ((((((((((((((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (getContractAddress() != null ? getContractAddress().hashCode() : 0)) * 31) + (getRoot() != null ? getRoot().hashCode() : 0)) * 31) + (getStatus() != null ? getStatus().hashCode() : 0)) * 31) + (getFrom() != null ? getFrom().hashCode() : 0)) * 31) + (getTo() != null ? getTo().hashCode() : 0)) * 31) + (getLogs() != null ? getLogs().hashCode() : 0)) * 31) + (getLogsBloom() != null ? getLogsBloom().hashCode() : 0)) * 31) + (getRevertReason() != null ? getRevertReason().hashCode() : 0)) * 31) + (getType() != null ? getType().hashCode() : 0)) * 31) + (getEffectiveGasPrice() != null ? getEffectiveGasPrice().hashCode() : 0);
    }

    public boolean isStatusOK() {
        if (getStatus() == null) {
            return true;
        }
        return BigInteger.ONE.equals(um.j.decodeQuantity(getStatus()));
    }

    public void setBlockHash(String str) {
        this.f37692c = str;
    }

    public void setBlockNumber(String str) {
        this.f37693d = str;
    }

    public void setContractAddress(String str) {
        this.f37696g = str;
    }

    public void setCumulativeGasUsed(String str) {
        this.f37694e = str;
    }

    public void setEffectiveGasPrice(String str) {
        this.f37705p = str;
    }

    public void setFrom(String str) {
        this.f37699j = str;
    }

    public void setGasUsed(String str) {
        this.f37695f = str;
    }

    public void setLogs(List<o0> list) {
        this.f37701l = list;
    }

    public void setLogsBloom(String str) {
        this.f37702m = str;
    }

    public void setRevertReason(String str) {
        this.f37703n = str;
    }

    public void setRoot(String str) {
        this.f37697h = str;
    }

    public void setStatus(String str) {
        this.f37698i = str;
    }

    public void setTo(String str) {
        this.f37700k = str;
    }

    public void setTransactionHash(String str) {
        this.f37690a = str;
    }

    public void setTransactionIndex(String str) {
        this.f37691b = str;
    }

    public void setType(String str) {
        this.f37704o = str;
    }

    public String toString() {
        return "TransactionReceipt{transactionHash='" + this.f37690a + "', transactionIndex='" + this.f37691b + "', blockHash='" + this.f37692c + "', blockNumber='" + this.f37693d + "', cumulativeGasUsed='" + this.f37694e + "', gasUsed='" + this.f37695f + "', contractAddress='" + this.f37696g + "', root='" + this.f37697h + "', status='" + this.f37698i + "', from='" + this.f37699j + "', to='" + this.f37700k + "', logs=" + this.f37701l + ", logsBloom='" + this.f37702m + "', revertReason='" + this.f37703n + "', type='" + this.f37704o + "', effectiveGasPrice='" + this.f37705p + '\'' + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public c1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<o0> list, String str12, String str13, String str14, String str15) {
        this.f37690a = str;
        this.f37691b = str2;
        this.f37692c = str3;
        this.f37693d = str4;
        this.f37694e = str5;
        this.f37695f = str6;
        this.f37696g = str7;
        this.f37697h = str8;
        this.f37698i = str9;
        this.f37699j = str10;
        this.f37700k = str11;
        this.f37701l = list;
        this.f37702m = str12;
        this.f37703n = str13;
        this.f37704o = str14;
        this.f37705p = str15;
    }
}
