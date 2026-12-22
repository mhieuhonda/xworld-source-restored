package qe;

import java.net.URI;
import org.apache.http.ProtocolVersion;
import org.apache.http.v;

/* JADX INFO: loaded from: classes7.dex */
public interface q extends org.apache.http.o {
    void abort() throws UnsupportedOperationException;

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void addHeader(String str, String str2);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void addHeader(org.apache.http.d dVar);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ boolean containsHeader(String str);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ org.apache.http.d[] getAllHeaders();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ org.apache.http.d getFirstHeader(String str);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ org.apache.http.d[] getHeaders(String str);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ org.apache.http.d getLastHeader(String str);

    String getMethod();

    @Override // org.apache.http.o, org.apache.http.n
    @Deprecated
    /* synthetic */ ff.d getParams();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ ProtocolVersion getProtocolVersion();

    @Override // org.apache.http.o
    /* synthetic */ v getRequestLine();

    URI getURI();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ org.apache.http.g headerIterator();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ org.apache.http.g headerIterator(String str);

    boolean isAborted();

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void removeHeader(org.apache.http.d dVar);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void removeHeaders(String str);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void setHeader(String str, String str2);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void setHeader(org.apache.http.d dVar);

    @Override // org.apache.http.o, org.apache.http.n
    /* synthetic */ void setHeaders(org.apache.http.d[] dVarArr);

    @Override // org.apache.http.o, org.apache.http.n
    @Deprecated
    /* synthetic */ void setParams(ff.d dVar);
}
