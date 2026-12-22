package com.sensorsdata.analytics.android.sdk.exceptions;

/* JADX INFO: loaded from: classes3.dex */
public class ResponseErrorException extends Exception {
    private int httpCode;

    public ResponseErrorException(String str, int i10) {
        super(str);
        this.httpCode = i10;
    }

    public int getHttpCode() {
        return this.httpCode;
    }

    public ResponseErrorException(Throwable th2, int i10) {
        super(th2);
        this.httpCode = i10;
    }
}
