package pm;

import java.math.BigInteger;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f37743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f37745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f37746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f37747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f37748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f37749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f37750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f37751j;

    public o0() {
    }

    public final BigInteger a(String str) {
        if (str != null) {
            return um.j.decodeQuantity(str);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (isRemoved() != o0Var.isRemoved()) {
            return false;
        }
        if (getLogIndexRaw() == null ? o0Var.getLogIndexRaw() != null : !getLogIndexRaw().equals(o0Var.getLogIndexRaw())) {
            return false;
        }
        if (getTransactionIndexRaw() == null ? o0Var.getTransactionIndexRaw() != null : !getTransactionIndexRaw().equals(o0Var.getTransactionIndexRaw())) {
            return false;
        }
        if (getTransactionHash() == null ? o0Var.getTransactionHash() != null : !getTransactionHash().equals(o0Var.getTransactionHash())) {
            return false;
        }
        if (getBlockHash() == null ? o0Var.getBlockHash() != null : !getBlockHash().equals(o0Var.getBlockHash())) {
            return false;
        }
        if (getBlockNumberRaw() == null ? o0Var.getBlockNumberRaw() != null : !getBlockNumberRaw().equals(o0Var.getBlockNumberRaw())) {
            return false;
        }
        if (getAddress() == null ? o0Var.getAddress() != null : !getAddress().equals(o0Var.getAddress())) {
            return false;
        }
        if (getData() == null ? o0Var.getData() != null : !getData().equals(o0Var.getData())) {
            return false;
        }
        if (getType() == null ? o0Var.getType() == null : getType().equals(o0Var.getType())) {
            return getTopics() != null ? getTopics().equals(o0Var.getTopics()) : o0Var.getTopics() == null;
        }
        return false;
    }

    public String getAddress() {
        return this.f37748g;
    }

    public String getBlockHash() {
        return this.f37746e;
    }

    public BigInteger getBlockNumber() {
        return a(this.f37747f);
    }

    public String getBlockNumberRaw() {
        return this.f37747f;
    }

    public String getData() {
        return this.f37749h;
    }

    public BigInteger getLogIndex() {
        return a(this.f37743b);
    }

    public String getLogIndexRaw() {
        return this.f37743b;
    }

    public List<String> getTopics() {
        return this.f37751j;
    }

    public String getTransactionHash() {
        return this.f37745d;
    }

    public BigInteger getTransactionIndex() {
        return a(this.f37744c);
    }

    public String getTransactionIndexRaw() {
        return this.f37744c;
    }

    public String getType() {
        return this.f37750i;
    }

    public int hashCode() {
        return ((((((((((((((((((isRemoved() ? 1 : 0) * 31) + (getLogIndexRaw() != null ? getLogIndexRaw().hashCode() : 0)) * 31) + (getTransactionIndexRaw() != null ? getTransactionIndexRaw().hashCode() : 0)) * 31) + (getTransactionHash() != null ? getTransactionHash().hashCode() : 0)) * 31) + (getBlockHash() != null ? getBlockHash().hashCode() : 0)) * 31) + (getBlockNumberRaw() != null ? getBlockNumberRaw().hashCode() : 0)) * 31) + (getAddress() != null ? getAddress().hashCode() : 0)) * 31) + (getData() != null ? getData().hashCode() : 0)) * 31) + (getType() != null ? getType().hashCode() : 0)) * 31) + (getTopics() != null ? getTopics().hashCode() : 0);
    }

    public boolean isRemoved() {
        return this.f37742a;
    }

    public void setAddress(String str) {
        this.f37748g = str;
    }

    public void setBlockHash(String str) {
        this.f37746e = str;
    }

    public void setBlockNumber(String str) {
        this.f37747f = str;
    }

    public void setData(String str) {
        this.f37749h = str;
    }

    public void setLogIndex(String str) {
        this.f37743b = str;
    }

    public void setRemoved(boolean z10) {
        this.f37742a = z10;
    }

    public void setTopics(List<String> list) {
        this.f37751j = list;
    }

    public void setTransactionHash(String str) {
        this.f37745d = str;
    }

    public void setTransactionIndex(String str) {
        this.f37744c = str;
    }

    public void setType(String str) {
        this.f37750i = str;
    }

    public String toString() {
        return "Log{removed=" + this.f37742a + ", logIndex='" + this.f37743b + "', transactionIndex='" + this.f37744c + "', transactionHash='" + this.f37745d + "', blockHash='" + this.f37746e + "', blockNumber='" + this.f37747f + "', address='" + this.f37748g + "', data='" + this.f37749h + "', type='" + this.f37750i + "', topics=" + this.f37751j + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public o0(boolean z10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<String> list) {
        this.f37742a = z10;
        this.f37743b = str;
        this.f37744c = str2;
        this.f37745d = str3;
        this.f37746e = str4;
        this.f37747f = str5;
        this.f37748g = str6;
        this.f37749h = str7;
        this.f37750i = str8;
        this.f37751j = list;
    }
}
