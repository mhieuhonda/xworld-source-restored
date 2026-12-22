package org.apache.http.protocol;

import java.util.List;
import org.apache.http.s;

/* JADX INFO: loaded from: classes7.dex */
public interface l {
    void addResponseInterceptor(s sVar);

    void addResponseInterceptor(s sVar, int i10);

    void clearResponseInterceptors();

    s getResponseInterceptor(int i10);

    int getResponseInterceptorCount();

    void removeResponseInterceptorByClass(Class<? extends s> cls);

    void setInterceptors(List<?> list);
}
