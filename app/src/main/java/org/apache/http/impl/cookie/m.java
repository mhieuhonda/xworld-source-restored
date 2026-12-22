package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class m extends b {
    public m() {
    }

    public static String getDefaultDomain(bf.e eVar) {
        return eVar.getHost();
    }

    public static String getDefaultPath(bf.e eVar) {
        String path = eVar.getPath();
        int iLastIndexOf = path.lastIndexOf(47);
        if (iLastIndexOf < 0) {
            return path;
        }
        if (iLastIndexOf == 0) {
            iLastIndexOf = 1;
        }
        return path.substring(0, iLastIndexOf);
    }

    @Override // org.apache.http.impl.cookie.b, bf.g
    public abstract /* synthetic */ List formatCookies(List list);

    @Override // org.apache.http.impl.cookie.b, bf.g
    public abstract /* synthetic */ int getVersion();

    @Override // org.apache.http.impl.cookie.b, bf.g
    public abstract /* synthetic */ org.apache.http.d getVersionHeader();

    @Override // org.apache.http.impl.cookie.b, bf.g
    public boolean match(bf.c cVar, bf.e eVar) {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        Iterator<bf.d> it = getAttribHandlers().iterator();
        while (it.hasNext()) {
            if (!it.next().match(cVar, eVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.http.impl.cookie.b, bf.g
    public abstract /* synthetic */ List parse(org.apache.http.d dVar, bf.e eVar) throws MalformedCookieException;

    public List<bf.c> parse(org.apache.http.e[] eVarArr, bf.e eVar) throws MalformedCookieException {
        ArrayList arrayList = new ArrayList(eVarArr.length);
        for (org.apache.http.e eVar2 : eVarArr) {
            String name = eVar2.getName();
            String value = eVar2.getValue();
            if (name != null && !name.isEmpty()) {
                BasicClientCookie basicClientCookie = new BasicClientCookie(name, value);
                basicClientCookie.setPath(getDefaultPath(eVar));
                basicClientCookie.setDomain(getDefaultDomain(eVar));
                org.apache.http.t[] parameters = eVar2.getParameters();
                for (int length = parameters.length - 1; length >= 0; length--) {
                    org.apache.http.t tVar = parameters[length];
                    String lowerCase = tVar.getName().toLowerCase(Locale.ROOT);
                    basicClientCookie.setAttribute(lowerCase, tVar.getValue());
                    bf.d dVarFindAttribHandler = findAttribHandler(lowerCase);
                    if (dVarFindAttribHandler != null) {
                        dVarFindAttribHandler.parse(basicClientCookie, tVar.getValue());
                    }
                }
                arrayList.add(basicClientCookie);
            }
        }
        return arrayList;
    }

    @Override // org.apache.http.impl.cookie.b, bf.g
    public void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        Iterator<bf.d> it = getAttribHandlers().iterator();
        while (it.hasNext()) {
            it.next().validate(cVar, eVar);
        }
    }

    public m(HashMap<String, bf.d> map) {
        super(map);
    }

    public m(bf.b... bVarArr) {
        super(bVarArr);
    }
}
