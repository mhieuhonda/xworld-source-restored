package org.web3j.crypto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f37298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f37300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f37301d;

    @JsonCreator
    public i(@JsonProperty("types") HashMap<String, List<j>> map, @JsonProperty("primaryType") String str, @JsonProperty("message") Object obj, @JsonProperty(bf.a.DOMAIN_ATTR) h hVar) {
        this.f37298a = map;
        this.f37299b = str;
        this.f37300c = obj;
        this.f37301d = hVar;
    }

    public h getDomain() {
        return this.f37301d;
    }

    public Object getMessage() {
        return this.f37300c;
    }

    public String getPrimaryType() {
        return this.f37299b;
    }

    public HashMap<String, List<j>> getTypes() {
        return this.f37298a;
    }

    public String toString() {
        return "EIP712Message{primaryType='" + this.f37299b + "', message='" + this.f37300c + '\'' + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
