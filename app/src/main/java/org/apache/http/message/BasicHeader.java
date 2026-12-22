package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.ParseException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHeader implements org.apache.http.d, Cloneable, Serializable {
    private static final org.apache.http.e[] EMPTY_HEADER_ELEMENTS = new org.apache.http.e[0];
    private static final long serialVersionUID = -5427236326487562174L;
    private final String name;
    private final String value;

    public BasicHeader(String str, String str2) {
        this.name = (String) jf.a.notNull(str, "Name");
        this.value = str2;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.d
    public org.apache.http.e[] getElements() throws ParseException {
        return getValue() != null ? f.parseElements(getValue(), (n) null) : EMPTY_HEADER_ELEMENTS;
    }

    @Override // org.apache.http.d, org.apache.http.t
    public String getName() {
        return this.name;
    }

    @Override // org.apache.http.d, org.apache.http.t
    public String getValue() {
        return this.value;
    }

    public String toString() {
        return i.INSTANCE.formatHeader((CharArrayBuffer) null, this).toString();
    }
}
