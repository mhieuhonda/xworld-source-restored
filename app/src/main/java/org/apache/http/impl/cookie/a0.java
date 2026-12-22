package org.apache.http.impl.cookie;

import com.alphawallet.app.C;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.http.cookie.CookiePathComparator;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class a0 extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f34793c = {te.b.PATTERN_RFC1123, te.b.PATTERN_RFC1036, te.b.PATTERN_ASCTIME};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34794b;

    public class a extends g {
        @Override // org.apache.http.impl.cookie.g, bf.b, bf.d
        public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
            if (match(cVar, eVar)) {
                return;
            }
            throw new CookieRestrictionViolationException("Illegal 'path' attribute \"" + cVar.getPath() + "\". Path of origin: \"" + eVar.getPath() + "\"");
        }
    }

    public a0(String[] strArr, boolean z10) {
        super(new c0(), new a(), new z(), new f(), new h(), new c(), new e(strArr != null ? (String[]) strArr.clone() : f34793c));
        this.f34794b = z10;
    }

    public final List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bf.c cVar = (bf.c) it.next();
            int version = cVar.getVersion();
            CharArrayBuffer charArrayBuffer = new CharArrayBuffer(40);
            charArrayBuffer.append("Cookie: ");
            charArrayBuffer.append("$Version=");
            charArrayBuffer.append(Integer.toString(version));
            charArrayBuffer.append("; ");
            formatCookieAsVer(charArrayBuffer, cVar, version);
            arrayList.add(new BufferedHeader(charArrayBuffer));
        }
        return arrayList;
    }

    public final List b(List list) {
        Iterator it = list.iterator();
        int version = Integer.MAX_VALUE;
        while (it.hasNext()) {
            bf.c cVar = (bf.c) it.next();
            if (cVar.getVersion() < version) {
                version = cVar.getVersion();
            }
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(list.size() * 40);
        charArrayBuffer.append(HttpHeaders.COOKIE);
        charArrayBuffer.append(": ");
        charArrayBuffer.append("$Version=");
        charArrayBuffer.append(Integer.toString(version));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            bf.c cVar2 = (bf.c) it2.next();
            charArrayBuffer.append("; ");
            formatCookieAsVer(charArrayBuffer, cVar2, version);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new BufferedHeader(charArrayBuffer));
        return arrayList;
    }

    public void formatCookieAsVer(CharArrayBuffer charArrayBuffer, bf.c cVar, int i10) {
        formatParamAsVer(charArrayBuffer, cVar.getName(), cVar.getValue(), i10);
        if (cVar.getPath() != null && (cVar instanceof bf.a) && ((bf.a) cVar).containsAttribute(bf.a.PATH_ATTR)) {
            charArrayBuffer.append("; ");
            formatParamAsVer(charArrayBuffer, "$Path", cVar.getPath(), i10);
        }
        if (cVar.getDomain() != null && (cVar instanceof bf.a) && ((bf.a) cVar).containsAttribute(bf.a.DOMAIN_ATTR)) {
            charArrayBuffer.append("; ");
            formatParamAsVer(charArrayBuffer, "$Domain", cVar.getDomain(), i10);
        }
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public List<org.apache.http.d> formatCookies(List<bf.c> list) {
        jf.a.notEmpty(list, "List of cookies");
        if (list.size() > 1) {
            ArrayList arrayList = new ArrayList(list);
            Collections.sort(arrayList, CookiePathComparator.INSTANCE);
            list = arrayList;
        }
        return this.f34794b ? b(list) : a(list);
    }

    public void formatParamAsVer(CharArrayBuffer charArrayBuffer, String str, String str2, int i10) {
        charArrayBuffer.append(str);
        charArrayBuffer.append("=");
        if (str2 != null) {
            if (i10 <= 0) {
                charArrayBuffer.append(str2);
                return;
            }
            charArrayBuffer.append('\"');
            charArrayBuffer.append(str2);
            charArrayBuffer.append('\"');
        }
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public int getVersion() {
        return 1;
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public org.apache.http.d getVersionHeader() {
        return null;
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public List<bf.c> parse(org.apache.http.d dVar, bf.e eVar) throws MalformedCookieException {
        jf.a.notNull(dVar, "Header");
        jf.a.notNull(eVar, "Cookie origin");
        if (dVar.getName().equalsIgnoreCase(HttpHeaders.SET_COOKIE)) {
            return parse(dVar.getElements(), eVar);
        }
        throw new MalformedCookieException("Unrecognized cookie header '" + dVar.toString() + "'");
    }

    public String toString() {
        return "rfc2109";
    }

    @Override // org.apache.http.impl.cookie.m, org.apache.http.impl.cookie.b, bf.g
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        String name = cVar.getName();
        if (name.indexOf(32) != -1) {
            throw new CookieRestrictionViolationException("Cookie name may not contain blanks");
        }
        if (name.startsWith(C.USD_SYMBOL)) {
            throw new CookieRestrictionViolationException("Cookie name may not start with $");
        }
        super.validate(cVar, eVar);
    }

    public a0() {
        this((String[]) null, false);
    }

    public a0(boolean z10, bf.b... bVarArr) {
        super(bVarArr);
        this.f34794b = z10;
    }
}
