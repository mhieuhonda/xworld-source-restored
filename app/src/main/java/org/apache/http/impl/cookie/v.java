package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class v extends m {
    protected static final String EXPIRES_PATTERN = "EEE, dd-MMM-yy HH:mm:ss z";

    public v(String[] strArr) {
        super(new g(), new t(), new h(), new c(), new e(strArr != null ? (String[]) strArr.clone() : new String[]{EXPIRES_PATTERN}));
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public List<org.apache.http.d> formatCookies(List<bf.c> list) {
        jf.a.notEmpty(list, "List of cookies");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(list.size() * 20);
        charArrayBuffer.append(HttpHeaders.COOKIE);
        charArrayBuffer.append(": ");
        for (int i10 = 0; i10 < list.size(); i10++) {
            bf.c cVar = list.get(i10);
            if (i10 > 0) {
                charArrayBuffer.append("; ");
            }
            charArrayBuffer.append(cVar.getName());
            String value = cVar.getValue();
            if (value != null) {
                charArrayBuffer.append("=");
                charArrayBuffer.append(value);
            }
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new BufferedHeader(charArrayBuffer));
        return arrayList;
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public int getVersion() {
        return 0;
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public org.apache.http.d getVersionHeader() {
        return null;
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public List<bf.c> parse(org.apache.http.d dVar, bf.e eVar) throws MalformedCookieException {
        CharArrayBuffer charArrayBuffer;
        org.apache.http.message.q qVar;
        jf.a.notNull(dVar, "Header");
        jf.a.notNull(eVar, "Cookie origin");
        if (!dVar.getName().equalsIgnoreCase(HttpHeaders.SET_COOKIE)) {
            throw new MalformedCookieException("Unrecognized cookie header '" + dVar.toString() + "'");
        }
        u uVar = u.DEFAULT;
        if (dVar instanceof org.apache.http.c) {
            org.apache.http.c cVar = (org.apache.http.c) dVar;
            charArrayBuffer = cVar.getBuffer();
            qVar = new org.apache.http.message.q(cVar.getValuePos(), charArrayBuffer.length());
        } else {
            String value = dVar.getValue();
            if (value == null) {
                throw new MalformedCookieException("Header value is null");
            }
            charArrayBuffer = new CharArrayBuffer(value.length());
            charArrayBuffer.append(value);
            qVar = new org.apache.http.message.q(0, charArrayBuffer.length());
        }
        return parse(new org.apache.http.e[]{uVar.parseHeader(charArrayBuffer, qVar)}, eVar);
    }

    public String toString() {
        return "netscape";
    }

    public v(bf.b... bVarArr) {
        super(bVarArr);
    }

    public v() {
        this((String[]) null);
    }
}
