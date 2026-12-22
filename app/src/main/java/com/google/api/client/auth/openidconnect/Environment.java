package com.google.api.client.auth.openidconnect;

/* JADX INFO: loaded from: classes4.dex */
class Environment {
    public String getVariable(String str) {
        return System.getenv(str);
    }
}
