package org.apache.http.protocol;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface k {
    void addRequestInterceptor(org.apache.http.p pVar);

    void addRequestInterceptor(org.apache.http.p pVar, int i10);

    void clearRequestInterceptors();

    org.apache.http.p getRequestInterceptor(int i10);

    int getRequestInterceptorCount();

    void removeRequestInterceptorByClass(Class<? extends org.apache.http.p> cls);

    void setInterceptors(List<?> list);
}
