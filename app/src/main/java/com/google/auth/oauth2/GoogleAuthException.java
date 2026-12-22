package com.google.auth.oauth2;

import com.google.api.client.http.HttpResponseException;
import com.google.auth.Retryable;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class GoogleAuthException extends IOException implements Retryable {
    private final boolean isRetryable;
    private final int retryCount;

    public GoogleAuthException(boolean z10, int i10, String str, Throwable th2) {
        super(str, th2);
        this.isRetryable = z10;
        this.retryCount = i10;
    }

    public static GoogleAuthException createWithTokenEndpointIOException(IOException iOException, String str) {
        return str == null ? new GoogleAuthException(true, 3, iOException) : new GoogleAuthException(true, 3, str, iOException);
    }

    public static GoogleAuthException createWithTokenEndpointResponseException(HttpResponseException httpResponseException, String str) {
        boolean zContains = OAuth2Utils.TOKEN_ENDPOINT_RETRYABLE_STATUS_CODES.contains(Integer.valueOf(httpResponseException.getStatusCode()));
        return str == null ? new GoogleAuthException(zContains, 3, httpResponseException) : new GoogleAuthException(zContains, 3, str, httpResponseException);
    }

    @Override // com.google.auth.Retryable
    public int getRetryCount() {
        return this.retryCount;
    }

    @Override // com.google.auth.Retryable
    public boolean isRetryable() {
        return this.isRetryable;
    }

    public static GoogleAuthException createWithTokenEndpointIOException(IOException iOException) {
        return createWithTokenEndpointIOException(iOException, null);
    }

    public GoogleAuthException(boolean z10, int i10, Throwable th2) {
        super(th2);
        this.isRetryable = z10;
        this.retryCount = i10;
    }

    public static GoogleAuthException createWithTokenEndpointResponseException(HttpResponseException httpResponseException) {
        return createWithTokenEndpointResponseException(httpResponseException, null);
    }

    public GoogleAuthException(boolean z10, Throwable th2) {
        super(th2);
        this.isRetryable = z10;
        this.retryCount = 0;
    }

    public GoogleAuthException(Throwable th2) {
        this(false, th2);
    }

    public GoogleAuthException() {
        this.isRetryable = false;
        this.retryCount = 0;
    }
}
