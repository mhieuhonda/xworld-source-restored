package org.apache.http.message;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class HeaderGroup implements Cloneable, Serializable {
    private static final org.apache.http.d[] EMPTY = new org.apache.http.d[0];
    private static final long serialVersionUID = 2608834160639271617L;
    private final List<org.apache.http.d> headers = new ArrayList(16);

    public void addHeader(org.apache.http.d dVar) {
        if (dVar == null) {
            return;
        }
        this.headers.add(dVar);
    }

    public void clear() {
        this.headers.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean containsHeader(String str) {
        for (int i10 = 0; i10 < this.headers.size(); i10++) {
            if (this.headers.get(i10).getName().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public HeaderGroup copy() {
        HeaderGroup headerGroup = new HeaderGroup();
        headerGroup.headers.addAll(this.headers);
        return headerGroup;
    }

    public org.apache.http.d[] getAllHeaders() {
        List<org.apache.http.d> list = this.headers;
        return (org.apache.http.d[]) list.toArray(new org.apache.http.d[list.size()]);
    }

    public org.apache.http.d getCondensedHeader(String str) {
        org.apache.http.d[] headers = getHeaders(str);
        if (headers.length == 0) {
            return null;
        }
        if (headers.length == 1) {
            return headers[0];
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(128);
        charArrayBuffer.append(headers[0].getValue());
        for (int i10 = 1; i10 < headers.length; i10++) {
            charArrayBuffer.append(", ");
            charArrayBuffer.append(headers[i10].getValue());
        }
        return new BasicHeader(str.toLowerCase(Locale.ROOT), charArrayBuffer.toString());
    }

    public org.apache.http.d getFirstHeader(String str) {
        for (int i10 = 0; i10 < this.headers.size(); i10++) {
            org.apache.http.d dVar = this.headers.get(i10);
            if (dVar.getName().equalsIgnoreCase(str)) {
                return dVar;
            }
        }
        return null;
    }

    public org.apache.http.d[] getHeaders(String str) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < this.headers.size(); i10++) {
            org.apache.http.d dVar = this.headers.get(i10);
            if (dVar.getName().equalsIgnoreCase(str)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(dVar);
            }
        }
        return arrayList != null ? (org.apache.http.d[]) arrayList.toArray(new org.apache.http.d[arrayList.size()]) : EMPTY;
    }

    public org.apache.http.d getLastHeader(String str) {
        for (int size = this.headers.size() - 1; size >= 0; size--) {
            org.apache.http.d dVar = this.headers.get(size);
            if (dVar.getName().equalsIgnoreCase(str)) {
                return dVar;
            }
        }
        return null;
    }

    public org.apache.http.g iterator() {
        return new k(this.headers, null);
    }

    public void removeHeader(org.apache.http.d dVar) {
        if (dVar == null) {
            return;
        }
        this.headers.remove(dVar);
    }

    public void setHeaders(org.apache.http.d[] dVarArr) {
        clear();
        if (dVarArr == null) {
            return;
        }
        Collections.addAll(this.headers, dVarArr);
    }

    public String toString() {
        return this.headers.toString();
    }

    public void updateHeader(org.apache.http.d dVar) {
        if (dVar == null) {
            return;
        }
        for (int i10 = 0; i10 < this.headers.size(); i10++) {
            if (this.headers.get(i10).getName().equalsIgnoreCase(dVar.getName())) {
                this.headers.set(i10, dVar);
                return;
            }
        }
        this.headers.add(dVar);
    }

    public org.apache.http.g iterator(String str) {
        return new k(this.headers, str);
    }
}
