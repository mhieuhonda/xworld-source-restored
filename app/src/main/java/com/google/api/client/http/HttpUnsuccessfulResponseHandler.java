package com.google.api.client.http;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface HttpUnsuccessfulResponseHandler {
    boolean handleResponse(HttpRequest httpRequest, HttpResponse httpResponse, boolean z10) throws IOException;
}
