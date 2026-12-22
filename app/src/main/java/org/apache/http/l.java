package org.apache.http;

/* JADX INFO: loaded from: classes7.dex */
public interface l extends o {
    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void addHeader(String str, String str2);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void addHeader(d dVar);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ boolean containsHeader(String str);

    boolean expectContinue();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ d[] getAllHeaders();

    k getEntity();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ d getFirstHeader(String str);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ d[] getHeaders(String str);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ d getLastHeader(String str);

    @Override // org.apache.http.o, org.apache.http.n
    @Deprecated
    /* synthetic */ ff.d getParams();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ ProtocolVersion getProtocolVersion();

    @Override // org.apache.http.o
    /* synthetic */ v getRequestLine();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ g headerIterator();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ g headerIterator(String str);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void removeHeader(d dVar);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void removeHeaders(String str);

    void setEntity(k kVar);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void setHeader(String str, String str2);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void setHeader(d dVar);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void setHeaders(d[] dVarArr);

    @Override // org.apache.http.o, org.apache.http.n
    @Deprecated
    /* synthetic */ void setParams(ff.d dVar);
}
