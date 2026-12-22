package org.apache.http.message;

import org.apache.http.ProtocolVersion;
import org.apache.http.params.BasicHttpParams;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements org.apache.http.n {
    protected HeaderGroup headergroup;

    @Deprecated
    protected ff.d params;

    @Deprecated
    public a(ff.d dVar) {
        this.headergroup = new HeaderGroup();
        this.params = dVar;
    }

    @Override // org.apache.http.n
    public void addHeader(org.apache.http.d dVar) {
        this.headergroup.addHeader(dVar);
    }

    @Override // org.apache.http.n
    public boolean containsHeader(String str) {
        return this.headergroup.containsHeader(str);
    }

    @Override // org.apache.http.n
    public org.apache.http.d[] getAllHeaders() {
        return this.headergroup.getAllHeaders();
    }

    @Override // org.apache.http.n
    public org.apache.http.d getFirstHeader(String str) {
        return this.headergroup.getFirstHeader(str);
    }

    @Override // org.apache.http.n
    public org.apache.http.d[] getHeaders(String str) {
        return this.headergroup.getHeaders(str);
    }

    @Override // org.apache.http.n
    public org.apache.http.d getLastHeader(String str) {
        return this.headergroup.getLastHeader(str);
    }

    @Override // org.apache.http.n
    @Deprecated
    public ff.d getParams() {
        if (this.params == null) {
            this.params = new BasicHttpParams();
        }
        return this.params;
    }

    @Override // org.apache.http.n
    public abstract /* synthetic */ ProtocolVersion getProtocolVersion();

    @Override // org.apache.http.n
    public org.apache.http.g headerIterator() {
        return this.headergroup.iterator();
    }

    @Override // org.apache.http.n
    public void removeHeader(org.apache.http.d dVar) {
        this.headergroup.removeHeader(dVar);
    }

    @Override // org.apache.http.n
    public void removeHeaders(String str) {
        if (str == null) {
            return;
        }
        org.apache.http.g it = this.headergroup.iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase(it.nextHeader().getName())) {
                it.remove();
            }
        }
    }

    @Override // org.apache.http.n
    public void setHeader(org.apache.http.d dVar) {
        this.headergroup.updateHeader(dVar);
    }

    @Override // org.apache.http.n
    public void setHeaders(org.apache.http.d[] dVarArr) {
        this.headergroup.setHeaders(dVarArr);
    }

    @Override // org.apache.http.n
    @Deprecated
    public void setParams(ff.d dVar) {
        this.params = (ff.d) jf.a.notNull(dVar, "HTTP parameters");
    }

    @Override // org.apache.http.n
    public void addHeader(String str, String str2) {
        jf.a.notNull(str, "Header name");
        this.headergroup.addHeader(new BasicHeader(str, str2));
    }

    @Override // org.apache.http.n
    public org.apache.http.g headerIterator(String str) {
        return this.headergroup.iterator(str);
    }

    @Override // org.apache.http.n
    public void setHeader(String str, String str2) {
        jf.a.notNull(str, "Header name");
        this.headergroup.updateHeader(new BasicHeader(str, str2));
    }

    public a() {
        this(null);
    }
}
