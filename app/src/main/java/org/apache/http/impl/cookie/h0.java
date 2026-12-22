package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class h0 extends a0 {

    public class a extends g {
        @Override // org.apache.http.impl.cookie.g, bf.b, bf.d
        public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
            if (match(cVar, eVar)) {
                return;
            }
            throw new CookieRestrictionViolationException("Illegal 'path' attribute \"" + cVar.getPath() + "\". Path of origin: \"" + eVar.getPath() + "\"");
        }
    }

    public h0() {
        this((String[]) null, false);
    }

    public static bf.e c(bf.e eVar) {
        String host = eVar.getHost();
        for (int i10 = 0; i10 < host.length(); i10++) {
            char cCharAt = host.charAt(i10);
            if (cCharAt == '.' || cCharAt == ':') {
                return eVar;
            }
        }
        return new bf.e(host + ".local", eVar.getPort(), eVar.getPath(), eVar.isSecure());
    }

    public final List d(org.apache.http.e[] eVarArr, bf.e eVar) throws MalformedCookieException {
        ArrayList arrayList = new ArrayList(eVarArr.length);
        for (org.apache.http.e eVar2 : eVarArr) {
            String name = eVar2.getName();
            String value = eVar2.getValue();
            if (name == null || name.isEmpty()) {
                throw new MalformedCookieException("Cookie name may not be empty");
            }
            BasicClientCookie2 basicClientCookie2 = new BasicClientCookie2(name, value);
            basicClientCookie2.setPath(m.getDefaultPath(eVar));
            basicClientCookie2.setDomain(m.getDefaultDomain(eVar));
            basicClientCookie2.setPorts(new int[]{eVar.getPort()});
            org.apache.http.t[] parameters = eVar2.getParameters();
            HashMap map = new HashMap(parameters.length);
            for (int length = parameters.length - 1; length >= 0; length--) {
                org.apache.http.t tVar = parameters[length];
                map.put(tVar.getName().toLowerCase(Locale.ROOT), tVar);
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                org.apache.http.t tVar2 = (org.apache.http.t) ((Map.Entry) it.next()).getValue();
                String lowerCase = tVar2.getName().toLowerCase(Locale.ROOT);
                basicClientCookie2.setAttribute(lowerCase, tVar2.getValue());
                bf.d dVarFindAttribHandler = findAttribHandler(lowerCase);
                if (dVarFindAttribHandler != null) {
                    dVarFindAttribHandler.parse(basicClientCookie2, tVar2.getValue());
                }
            }
            arrayList.add(basicClientCookie2);
        }
        return arrayList;
    }

    @Override // org.apache.http.impl.cookie.a0
    public void formatCookieAsVer(CharArrayBuffer charArrayBuffer, bf.c cVar, int i10) {
        String attribute;
        int[] ports;
        super.formatCookieAsVer(charArrayBuffer, cVar, i10);
        if (!(cVar instanceof bf.a) || (attribute = ((bf.a) cVar).getAttribute("port")) == null) {
            return;
        }
        charArrayBuffer.append("; $Port");
        charArrayBuffer.append("=\"");
        if (!attribute.trim().isEmpty() && (ports = cVar.getPorts()) != null) {
            int length = ports.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (i11 > 0) {
                    charArrayBuffer.append(",");
                }
                charArrayBuffer.append(Integer.toString(ports[i11]));
            }
        }
        charArrayBuffer.append("\"");
    }

    @Override // org.apache.http.impl.cookie.a0, org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public int getVersion() {
        return 1;
    }

    @Override // org.apache.http.impl.cookie.a0, org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public org.apache.http.d getVersionHeader() {
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(40);
        charArrayBuffer.append("Cookie2");
        charArrayBuffer.append(": ");
        charArrayBuffer.append("$Version=");
        charArrayBuffer.append(Integer.toString(getVersion()));
        return new BufferedHeader(charArrayBuffer);
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public boolean match(bf.c cVar, bf.e eVar) {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        return super.match(cVar, c(eVar));
    }

    @Override // org.apache.http.impl.cookie.a0, org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public List<bf.c> parse(org.apache.http.d dVar, bf.e eVar) throws MalformedCookieException {
        jf.a.notNull(dVar, "Header");
        jf.a.notNull(eVar, "Cookie origin");
        if (dVar.getName().equalsIgnoreCase(HttpHeaders.SET_COOKIE2)) {
            return d(dVar.getElements(), c(eVar));
        }
        throw new MalformedCookieException("Unrecognized cookie header '" + dVar.toString() + "'");
    }

    @Override // org.apache.http.impl.cookie.a0
    public String toString() {
        return "rfc2965";
    }

    @Override // org.apache.http.impl.cookie.a0, org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        super.validate(cVar, c(eVar));
    }

    public h0(String[] strArr, boolean z10) {
        super(z10, new j0(), new a(), new f0(), new g0(), new f(), new h(), new c(), new e(strArr != null ? (String[]) strArr.clone() : a0.f34793c), new d0(), new e0());
    }

    public h0(boolean z10, bf.b... bVarArr) {
        super(z10, bVarArr);
    }

    @Override // org.apache.http.impl.cookie.m
    public List<bf.c> parse(org.apache.http.e[] eVarArr, bf.e eVar) throws MalformedCookieException {
        return d(eVarArr, c(eVar));
    }
}
