package org.apache.http;

/* JADX INFO: loaded from: classes7.dex */
public interface n {
    void addHeader(String str, String str2);

    void addHeader(d dVar);

    boolean containsHeader(String str);

    d[] getAllHeaders();

    d getFirstHeader(String str);

    d[] getHeaders(String str);

    d getLastHeader(String str);

    @Deprecated
    ff.d getParams();

    ProtocolVersion getProtocolVersion();

    g headerIterator();

    g headerIterator(String str);

    void removeHeader(d dVar);

    void removeHeaders(String str);

    void setHeader(String str, String str2);

    void setHeader(d dVar);

    void setHeaders(d[] dVarArr);

    @Deprecated
    void setParams(ff.d dVar);
}
