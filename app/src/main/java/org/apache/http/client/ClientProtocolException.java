package org.apache.http.client;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class ClientProtocolException extends IOException {
    private static final long serialVersionUID = -5596590843227115865L;

    public ClientProtocolException() {
    }

    public ClientProtocolException(String str) {
        super(str);
    }

    public ClientProtocolException(Throwable th2) {
        initCause(th2);
    }

    public ClientProtocolException(String str, Throwable th2) {
        super(str);
        initCause(th2);
    }
}
