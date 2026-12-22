package org.web3j.crypto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes7.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37303b;

    @JsonCreator
    public j(@JsonProperty("name") String str, @JsonProperty("type") String str2) {
        this.f37302a = str;
        this.f37303b = str2;
    }

    public String getName() {
        return this.f37302a;
    }

    public String getType() {
        return this.f37303b;
    }
}
