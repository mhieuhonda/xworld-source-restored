package com.google.auth.oauth2;

/* JADX INFO: loaded from: classes4.dex */
class AwsSecurityCredentials {
    private final String accessKeyId;
    private final String secretAccessKey;
    private final String token;

    public AwsSecurityCredentials(String str, String str2, String str3) {
        this.accessKeyId = str;
        this.secretAccessKey = str2;
        this.token = str3;
    }

    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    public String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    public String getToken() {
        return this.token;
    }
}
