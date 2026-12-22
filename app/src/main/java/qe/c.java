package qe;

import java.io.Closeable;
import java.util.Locale;
import org.apache.http.ProtocolVersion;
import org.apache.http.w;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends org.apache.http.q, Closeable {
    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ void addHeader(String str, String str2);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ void addHeader(org.apache.http.d dVar);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ boolean containsHeader(String str);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ org.apache.http.d[] getAllHeaders();

    @Override // org.apache.http.q
    /* synthetic */ org.apache.http.k getEntity();

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ org.apache.http.d getFirstHeader(String str);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ org.apache.http.d[] getHeaders(String str);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ org.apache.http.d getLastHeader(String str);

    @Override // org.apache.http.q
    /* synthetic */ Locale getLocale();

    @Override // org.apache.http.q, org.apache.http.n
    @Deprecated
    /* synthetic */ ff.d getParams();

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ ProtocolVersion getProtocolVersion();

    @Override // org.apache.http.q
    /* synthetic */ w getStatusLine();

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ org.apache.http.g headerIterator();

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ org.apache.http.g headerIterator(String str);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ void removeHeader(org.apache.http.d dVar);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ void removeHeaders(String str);

    @Override // org.apache.http.q
    /* synthetic */ void setEntity(org.apache.http.k kVar);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ void setHeader(String str, String str2);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ void setHeader(org.apache.http.d dVar);

    @Override // org.apache.http.q, org.apache.http.n
    /* synthetic */ void setHeaders(org.apache.http.d[] dVarArr);

    @Override // org.apache.http.q
    /* synthetic */ void setLocale(Locale locale);

    @Override // org.apache.http.q, org.apache.http.n
    @Deprecated
    /* synthetic */ void setParams(ff.d dVar);

    @Override // org.apache.http.q
    /* synthetic */ void setReasonPhrase(String str) throws IllegalStateException;

    @Override // org.apache.http.q
    /* synthetic */ void setStatusCode(int i10) throws IllegalStateException;

    @Override // org.apache.http.q
    /* synthetic */ void setStatusLine(ProtocolVersion protocolVersion, int i10);

    @Override // org.apache.http.q
    /* synthetic */ void setStatusLine(ProtocolVersion protocolVersion, int i10, String str);

    @Override // org.apache.http.q
    /* synthetic */ void setStatusLine(w wVar);
}
