package com.google.api.client.http.apache.v2;

import com.google.api.client.util.Preconditions;
import java.net.URI;
import qe.f;

/* JADX INFO: loaded from: classes4.dex */
final class HttpExtensionMethod extends f {
    private final String methodName;

    public HttpExtensionMethod(String str, String str2) {
        this.methodName = (String) Preconditions.checkNotNull(str);
        setURI(URI.create(str2));
    }

    @Override // qe.n, qe.q
    public String getMethod() {
        return this.methodName;
    }
}
