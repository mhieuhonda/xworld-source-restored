package com.tapjoy;

/* JADX INFO: loaded from: classes6.dex */
public interface TJActionRequest {
    void cancelled();

    void completed();

    String getRequestId();

    String getToken();
}
