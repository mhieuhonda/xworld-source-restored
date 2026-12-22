package org.apache.http.client;

import jf.h;

/* JADX INFO: loaded from: classes7.dex */
public class HttpResponseException extends ClientProtocolException {
    private static final long serialVersionUID = -7186627969477257933L;
    private final String reasonPhrase;
    private final int statusCode;

    public HttpResponseException(int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("status code: %d");
        sb2.append(h.isBlank(str) ? "" : ", reason phrase: %s");
        super(String.format(sb2.toString(), Integer.valueOf(i10), str));
        this.statusCode = i10;
        this.reasonPhrase = str;
    }

    public String getReasonPhrase() {
        return this.reasonPhrase;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
