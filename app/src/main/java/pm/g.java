package pm;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.ObjectReader;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class g extends org.web3j.protocol.core.m {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f37708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f37709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f37710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f37711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f37712e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f37713f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f37714g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f37715h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f37716i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f37717j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f37718k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f37719l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f37720m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f37721n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f37722o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f37723p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public String f37724q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f37725r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public String f37726s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public List f37727t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public List f37728u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public List f37729v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f37730w;

        public a() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (getNumberRaw() == null ? aVar.getNumberRaw() != null : !getNumberRaw().equals(aVar.getNumberRaw())) {
                return false;
            }
            if (getHash() == null ? aVar.getHash() != null : !getHash().equals(aVar.getHash())) {
                return false;
            }
            if (getParentHash() == null ? aVar.getParentHash() != null : !getParentHash().equals(aVar.getParentHash())) {
                return false;
            }
            if (getNonceRaw() == null ? aVar.getNonceRaw() != null : !getNonceRaw().equals(aVar.getNonceRaw())) {
                return false;
            }
            if (getSha3Uncles() == null ? aVar.getSha3Uncles() != null : !getSha3Uncles().equals(aVar.getSha3Uncles())) {
                return false;
            }
            if (getLogsBloom() == null ? aVar.getLogsBloom() != null : !getLogsBloom().equals(aVar.getLogsBloom())) {
                return false;
            }
            if (getTransactionsRoot() == null ? aVar.getTransactionsRoot() != null : !getTransactionsRoot().equals(aVar.getTransactionsRoot())) {
                return false;
            }
            if (getStateRoot() == null ? aVar.getStateRoot() != null : !getStateRoot().equals(aVar.getStateRoot())) {
                return false;
            }
            if (getReceiptsRoot() == null ? aVar.getReceiptsRoot() != null : !getReceiptsRoot().equals(aVar.getReceiptsRoot())) {
                return false;
            }
            if (getAuthor() == null ? aVar.getAuthor() != null : !getAuthor().equals(aVar.getAuthor())) {
                return false;
            }
            if (getMiner() == null ? aVar.getMiner() != null : !getMiner().equals(aVar.getMiner())) {
                return false;
            }
            if (getMixHash() == null ? aVar.getMixHash() != null : !getMixHash().equals(aVar.getMixHash())) {
                return false;
            }
            if (getDifficultyRaw() == null ? aVar.getDifficultyRaw() != null : !getDifficultyRaw().equals(aVar.getDifficultyRaw())) {
                return false;
            }
            if (getTotalDifficultyRaw() == null ? aVar.getTotalDifficultyRaw() != null : !getTotalDifficultyRaw().equals(aVar.getTotalDifficultyRaw())) {
                return false;
            }
            if (getExtraData() == null ? aVar.getExtraData() != null : !getExtraData().equals(aVar.getExtraData())) {
                return false;
            }
            if (getSizeRaw() == null ? aVar.getSizeRaw() != null : !getSizeRaw().equals(aVar.getSizeRaw())) {
                return false;
            }
            if (getGasLimitRaw() == null ? aVar.getGasLimitRaw() != null : !getGasLimitRaw().equals(aVar.getGasLimitRaw())) {
                return false;
            }
            if (getGasUsedRaw() == null ? aVar.getGasUsedRaw() != null : !getGasUsedRaw().equals(aVar.getGasUsedRaw())) {
                return false;
            }
            if (getTimestampRaw() == null ? aVar.getTimestampRaw() != null : !getTimestampRaw().equals(aVar.getTimestampRaw())) {
                return false;
            }
            if (getTransactions() == null ? aVar.getTransactions() != null : !getTransactions().equals(aVar.getTransactions())) {
                return false;
            }
            if (getUncles() == null ? aVar.getUncles() != null : !getUncles().equals(aVar.getUncles())) {
                return false;
            }
            if (getBaseFeePerGas() == null ? aVar.getBaseFeePerGas() == null : getBaseFeePerGas().equals(aVar.getBaseFeePerGas())) {
                return getSealFields() != null ? getSealFields().equals(aVar.getSealFields()) : aVar.getSealFields() == null;
            }
            return false;
        }

        public String getAuthor() {
            return this.f37717j;
        }

        public String getBaseFeePerGas() {
            return this.f37730w;
        }

        public BigInteger getDifficulty() {
            return um.j.decodeQuantity(this.f37720m);
        }

        public String getDifficultyRaw() {
            return this.f37720m;
        }

        public String getExtraData() {
            return this.f37722o;
        }

        public BigInteger getGasLimit() {
            return um.j.decodeQuantity(this.f37724q);
        }

        public String getGasLimitRaw() {
            return this.f37724q;
        }

        public BigInteger getGasUsed() {
            return um.j.decodeQuantity(this.f37725r);
        }

        public String getGasUsedRaw() {
            return this.f37725r;
        }

        public String getHash() {
            return this.f37709b;
        }

        public String getLogsBloom() {
            return this.f37713f;
        }

        public String getMiner() {
            return this.f37718k;
        }

        public String getMixHash() {
            return this.f37719l;
        }

        public BigInteger getNonce() {
            return um.j.decodeQuantity(this.f37711d);
        }

        public String getNonceRaw() {
            return this.f37711d;
        }

        public BigInteger getNumber() {
            return um.j.decodeQuantity(this.f37708a);
        }

        public String getNumberRaw() {
            return this.f37708a;
        }

        public String getParentHash() {
            return this.f37710c;
        }

        public String getReceiptsRoot() {
            return this.f37716i;
        }

        public List<String> getSealFields() {
            return this.f37729v;
        }

        public String getSha3Uncles() {
            return this.f37712e;
        }

        public BigInteger getSize() {
            String str = this.f37723p;
            return str != null ? um.j.decodeQuantity(str) : BigInteger.ZERO;
        }

        public String getSizeRaw() {
            return this.f37723p;
        }

        public String getStateRoot() {
            return this.f37715h;
        }

        public BigInteger getTimestamp() {
            return um.j.decodeQuantity(this.f37726s);
        }

        public String getTimestampRaw() {
            return this.f37726s;
        }

        public BigInteger getTotalDifficulty() {
            return um.j.decodeQuantity(this.f37721n);
        }

        public String getTotalDifficultyRaw() {
            return this.f37721n;
        }

        public List<f> getTransactions() {
            return this.f37727t;
        }

        public String getTransactionsRoot() {
            return this.f37714g;
        }

        public List<String> getUncles() {
            return this.f37728u;
        }

        public int hashCode() {
            return ((((((((((((((((((((((((((((((((((((((((((((getNumberRaw() != null ? getNumberRaw().hashCode() : 0) * 31) + (getHash() != null ? getHash().hashCode() : 0)) * 31) + (getParentHash() != null ? getParentHash().hashCode() : 0)) * 31) + (getNonceRaw() != null ? getNonceRaw().hashCode() : 0)) * 31) + (getSha3Uncles() != null ? getSha3Uncles().hashCode() : 0)) * 31) + (getLogsBloom() != null ? getLogsBloom().hashCode() : 0)) * 31) + (getTransactionsRoot() != null ? getTransactionsRoot().hashCode() : 0)) * 31) + (getStateRoot() != null ? getStateRoot().hashCode() : 0)) * 31) + (getReceiptsRoot() != null ? getReceiptsRoot().hashCode() : 0)) * 31) + (getAuthor() != null ? getAuthor().hashCode() : 0)) * 31) + (getMiner() != null ? getMiner().hashCode() : 0)) * 31) + (getMixHash() != null ? getMixHash().hashCode() : 0)) * 31) + (getDifficultyRaw() != null ? getDifficultyRaw().hashCode() : 0)) * 31) + (getTotalDifficultyRaw() != null ? getTotalDifficultyRaw().hashCode() : 0)) * 31) + (getExtraData() != null ? getExtraData().hashCode() : 0)) * 31) + (getSizeRaw() != null ? getSizeRaw().hashCode() : 0)) * 31) + (getGasLimitRaw() != null ? getGasLimitRaw().hashCode() : 0)) * 31) + (getGasUsedRaw() != null ? getGasUsedRaw().hashCode() : 0)) * 31) + (getTimestampRaw() != null ? getTimestampRaw().hashCode() : 0)) * 31) + (getTransactions() != null ? getTransactions().hashCode() : 0)) * 31) + (getUncles() != null ? getUncles().hashCode() : 0)) * 31) + (getSealFields() != null ? getSealFields().hashCode() : 0)) * 31) + (getBaseFeePerGas() != null ? getBaseFeePerGas().hashCode() : 0);
        }

        public void setAuthor(String str) {
            this.f37717j = str;
        }

        public void setBaseFeePerGas(String str) {
            this.f37730w = str;
        }

        public void setDifficulty(String str) {
            this.f37720m = str;
        }

        public void setExtraData(String str) {
            this.f37722o = str;
        }

        public void setGasLimit(String str) {
            this.f37724q = str;
        }

        public void setGasUsed(String str) {
            this.f37725r = str;
        }

        public void setHash(String str) {
            this.f37709b = str;
        }

        public void setLogsBloom(String str) {
            this.f37713f = str;
        }

        public void setMiner(String str) {
            this.f37718k = str;
        }

        public void setMixHash(String str) {
            this.f37719l = str;
        }

        public void setNonce(String str) {
            this.f37711d = str;
        }

        public void setNumber(String str) {
            this.f37708a = str;
        }

        public void setParentHash(String str) {
            this.f37710c = str;
        }

        public void setReceiptsRoot(String str) {
            this.f37716i = str;
        }

        public void setSealFields(List<String> list) {
            this.f37729v = list;
        }

        public void setSha3Uncles(String str) {
            this.f37712e = str;
        }

        public void setSize(String str) {
            this.f37723p = str;
        }

        public void setStateRoot(String str) {
            this.f37715h = str;
        }

        public void setTimestamp(String str) {
            this.f37726s = str;
        }

        public void setTotalDifficulty(String str) {
            this.f37721n = str;
        }

        @r7.c(using = c.class)
        public void setTransactions(List<f> list) {
            this.f37727t = list;
        }

        public void setTransactionsRoot(String str) {
            this.f37714g = str;
        }

        public void setUncles(List<String> list) {
            this.f37728u = list;
        }

        public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, List<f> list, List<String> list2, List<String> list3, String str20) {
            this.f37708a = str;
            this.f37709b = str2;
            this.f37710c = str3;
            this.f37711d = str4;
            this.f37712e = str5;
            this.f37713f = str6;
            this.f37714g = str7;
            this.f37715h = str8;
            this.f37716i = str9;
            this.f37717j = str10;
            this.f37718k = str11;
            this.f37719l = str12;
            this.f37720m = str13;
            this.f37721n = str14;
            this.f37722o = str15;
            this.f37723p = str16;
            this.f37724q = str17;
            this.f37725r = str18;
            this.f37726s = str19;
            this.f37727t = list;
            this.f37728u = list2;
            this.f37729v = list3;
            this.f37730w = str20;
        }
    }

    public static class b extends com.fasterxml.jackson.databind.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ObjectReader f37731a = org.web3j.protocol.a.getObjectReader();

        @Override // com.fasterxml.jackson.databind.d
        public a deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            if (jsonParser.getCurrentToken() != JsonToken.VALUE_NULL) {
                return (a) this.f37731a.readValue(jsonParser, a.class);
            }
            return null;
        }
    }

    public static class c extends com.fasterxml.jackson.databind.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ObjectReader f37732a = org.web3j.protocol.a.getObjectReader();

        @Override // com.fasterxml.jackson.databind.d
        public List<f> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
            ArrayList arrayList = new ArrayList();
            JsonToken jsonTokenNextToken = jsonParser.nextToken();
            if (jsonTokenNextToken == JsonToken.START_OBJECT) {
                Iterator values = this.f37732a.readValues(jsonParser, e.class);
                while (values.hasNext()) {
                    arrayList.add(values.next());
                }
            } else if (jsonTokenNextToken == JsonToken.VALUE_STRING) {
                jsonParser.getValueAsString();
                Iterator values2 = this.f37732a.readValues(jsonParser, d.class);
                while (values2.hasNext()) {
                    arrayList.add(values2.next());
                }
            }
            return arrayList;
        }
    }

    public static class d implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f37733a;

        public d() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            String str = this.f37733a;
            String str2 = ((d) obj).f37733a;
            return str != null ? str.equals(str2) : str2 == null;
        }

        public int hashCode() {
            String str = this.f37733a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public void setValue(String str) {
            this.f37733a = str;
        }

        public d(String str) {
            this.f37733a = str;
        }

        @Override // pm.g.f
        public String get() {
            return this.f37733a;
        }
    }

    public static class e extends b1 implements f {
        public e() {
        }

        public e(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i10, String str17, String str18, String str19, List<Object> list) {
            super(str, str2, str3, str4, str5, str6, str7, str8, str10, str9, str11, str12, str13, str14, str15, str16, i10, str17, str18, str19, list);
        }

        @Override // pm.g.f
        public b1 get() {
            return this;
        }
    }

    public interface f {
        Object get();
    }

    public a getBlock() {
        return (a) getResult();
    }

    @Override // org.web3j.protocol.core.m
    @r7.c(using = b.class)
    public void setResult(a aVar) {
        super.setResult((Object) aVar);
    }
}
