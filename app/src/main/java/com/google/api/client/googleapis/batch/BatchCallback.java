package com.google.api.client.googleapis.batch;

import com.google.api.client.http.HttpHeaders;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface BatchCallback<T, E> {
    void onFailure(E e10, HttpHeaders httpHeaders) throws IOException;

    void onSuccess(T t10, HttpHeaders httpHeaders) throws IOException;
}
