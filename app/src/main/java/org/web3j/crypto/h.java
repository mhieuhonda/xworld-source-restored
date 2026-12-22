package org.web3j.crypto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigInteger;
import lm.h2;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h2 f37295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.web3j.abi.datatypes.b f37296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37297e;

    @JsonCreator
    public h(@JsonProperty("name") String str, @JsonProperty("version") String str2, @JsonProperty("chainId") String str3, @JsonProperty("verifyingContract") org.web3j.abi.datatypes.b bVar, @JsonProperty("salt") String str4) {
        this.f37293a = str;
        this.f37294b = str2;
        this.f37295c = str3 != null ? new h2(new BigInteger(str3)) : null;
        this.f37296d = bVar;
        this.f37297e = str4;
    }

    public h2 getChainId() {
        return this.f37295c;
    }

    public String getName() {
        return this.f37293a;
    }

    public String getSalt() {
        return this.f37297e;
    }

    public org.web3j.abi.datatypes.b getVerifyingContract() {
        return this.f37296d;
    }

    public String getVersion() {
        return this.f37294b;
    }
}
