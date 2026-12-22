package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.t;

/* JADX INFO: loaded from: classes7.dex */
public class BasicNameValuePair implements t, Cloneable, Serializable {
    private static final long serialVersionUID = -6437800749411518984L;
    private final String name;
    private final String value;

    public BasicNameValuePair(String str, String str2) {
        this.name = (String) jf.a.notNull(str, "Name");
        this.value = str2;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            BasicNameValuePair basicNameValuePair = (BasicNameValuePair) obj;
            if (this.name.equals(basicNameValuePair.name) && jf.f.equals(this.value, basicNameValuePair.value)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.http.t
    public String getName() {
        return this.name;
    }

    @Override // org.apache.http.t
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return jf.f.hashCode(jf.f.hashCode(17, this.name), this.value);
    }

    public String toString() {
        if (this.value == null) {
            return this.name;
        }
        StringBuilder sb2 = new StringBuilder(this.name.length() + 1 + this.value.length());
        sb2.append(this.name);
        sb2.append("=");
        sb2.append(this.value);
        return sb2.toString();
    }
}
