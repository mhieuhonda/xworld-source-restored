package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.impl.cookie.BrowserCompatSpecFactory;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class k extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f34800b = {te.b.PATTERN_RFC1123, te.b.PATTERN_RFC1036, te.b.PATTERN_ASCTIME, "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z"};

    public k(String[] strArr, BrowserCompatSpecFactory.SecurityLevel securityLevel) {
        super(new l(), new d(), securityLevel == BrowserCompatSpecFactory.SecurityLevel.SECURITYLEVEL_IE_MEDIUM ? new a() : new g(), new f(), new h(), new c(), new e(strArr != null ? (String[]) strArr.clone() : f34800b));
    }

    public static boolean a(String str) {
        return str != null && str.startsWith("\"") && str.endsWith("\"");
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
            String name = cVar.getName();
            String value = cVar.getValue();
            if (cVar.getVersion() <= 0 || a(value)) {
                charArrayBuffer.append(name);
                charArrayBuffer.append("=");
                if (value != null) {
                    charArrayBuffer.append(value);
                }
            } else {
                org.apache.http.message.e.INSTANCE.formatHeaderElement(charArrayBuffer, (org.apache.http.e) new org.apache.http.message.b(name, value), false);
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
        org.apache.http.e[] elements = dVar.getElements();
        boolean z10 = false;
        boolean z11 = false;
        for (org.apache.http.e eVar2 : elements) {
            if (eVar2.getParameterByName("version") != null) {
                z11 = true;
            }
            if (eVar2.getParameterByName(bf.a.EXPIRES_ATTR) != null) {
                z10 = true;
            }
        }
        if (!z10 && z11) {
            return parse(elements, eVar);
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
        org.apache.http.e header = uVar.parseHeader(charArrayBuffer, qVar);
        String name = header.getName();
        String value2 = header.getValue();
        if (name == null || name.isEmpty()) {
            throw new MalformedCookieException("Cookie name may not be empty");
        }
        BasicClientCookie basicClientCookie = new BasicClientCookie(name, value2);
        basicClientCookie.setPath(m.getDefaultPath(eVar));
        basicClientCookie.setDomain(m.getDefaultDomain(eVar));
        org.apache.http.t[] parameters = header.getParameters();
        for (int length = parameters.length - 1; length >= 0; length--) {
            org.apache.http.t tVar = parameters[length];
            String lowerCase = tVar.getName().toLowerCase(Locale.ROOT);
            basicClientCookie.setAttribute(lowerCase, tVar.getValue());
            bf.d dVarFindAttribHandler = findAttribHandler(lowerCase);
            if (dVarFindAttribHandler != null) {
                dVarFindAttribHandler.parse(basicClientCookie, tVar.getValue());
            }
        }
        if (z10) {
            basicClientCookie.setVersion(0);
        }
        return Collections.singletonList(basicClientCookie);
    }

    public String toString() {
        return "compatibility";
    }

    public k(String[] strArr) {
        this(strArr, BrowserCompatSpecFactory.SecurityLevel.SECURITYLEVEL_DEFAULT);
    }

    public k() {
        this(null, BrowserCompatSpecFactory.SecurityLevel.SECURITYLEVEL_DEFAULT);
    }

    public class a extends g {
        @Override // org.apache.http.impl.cookie.g, bf.b, bf.d
        public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        }
    }
}
