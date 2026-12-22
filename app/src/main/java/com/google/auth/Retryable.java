package com.google.auth;

/* JADX INFO: loaded from: classes4.dex */
public interface Retryable {
    int getRetryCount();

    boolean isRetryable();
}
