package com.alphawallet.app.web3j;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import lm.h2;
import org.web3j.abi.datatypes.b;

/* JADX INFO: loaded from: classes3.dex */
public class StructuredData {

    public static class EIP712Domain {

        @SerializedName("chainId")
        private h2 chainId;

        @SerializedName("name")
        private String name;

        @SerializedName("salt")
        private String salt;

        @SerializedName("verifyingContract")
        private b verifyingContract;

        @SerializedName("version")
        private String version;

        public h2 getChainId() {
            return this.chainId;
        }

        public String getName() {
            return this.name;
        }

        public String getSalt() {
            return this.salt;
        }

        public b getVerifyingContract() {
            return this.verifyingContract;
        }

        public String getVersion() {
            return this.version;
        }
    }

    public static class EIP712Message {

        @SerializedName(bf.a.DOMAIN_ATTR)
        private EIP712Domain domain;

        @SerializedName("message")
        private Object message;

        @SerializedName("primaryType")
        private String primaryType;

        @SerializedName("types")
        private HashMap<String, List<Entry>> types;

        public EIP712Domain getDomain() {
            return this.domain;
        }

        public Object getMessage() {
            return this.message;
        }

        public String getPrimaryType() {
            return this.primaryType;
        }

        public HashMap<String, List<Entry>> getTypes() {
            return this.types;
        }

        public String toString() {
            return "EIP712Message{primaryType='" + this.primaryType + "', message='" + this.message + '\'' + kotlinx.serialization.json.internal.b.END_OBJ;
        }
    }

    public static class Entry {

        @SerializedName("name")
        private String name;

        @SerializedName("type")
        private String type;

        public Entry(String str, String str2) {
            this.name = str;
            this.type = str2;
        }

        public String getName() {
            return this.name;
        }

        public String getType() {
            return this.type;
        }
    }
}
