package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class k0 implements bf.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BitSet f34801d = org.apache.http.message.r.INIT_BITSET(61, 59);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BitSet f34802e = org.apache.http.message.r.INIT_BITSET(59);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BitSet f34803f = org.apache.http.message.r.INIT_BITSET(32, 34, 44, 59, 92);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bf.d[] f34804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.apache.http.message.r f34806c;

    public k0(bf.b... bVarArr) {
        this.f34804a = (bf.d[]) bVarArr.clone();
        this.f34805b = new ConcurrentHashMap(bVarArr.length);
        for (bf.b bVar : bVarArr) {
            this.f34805b.put(bVar.getAttributeName().toLowerCase(Locale.ROOT), bVar);
        }
        this.f34806c = org.apache.http.message.r.INSTANCE;
    }

    public static String c(bf.e eVar) {
        return eVar.getHost();
    }

    public static String d(bf.e eVar) {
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

    public boolean a(CharSequence charSequence, BitSet bitSet) {
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (bitSet.get(charSequence.charAt(i10))) {
                return true;
            }
        }
        return false;
    }

    public boolean b(CharSequence charSequence) {
        return a(charSequence, f34803f);
    }

    @Override // bf.g
    public List<org.apache.http.d> formatCookies(List<bf.c> list) {
        jf.a.notEmpty(list, "List of cookies");
        if (list.size() > 1) {
            ArrayList arrayList = new ArrayList(list);
            Collections.sort(arrayList, bf.f.INSTANCE);
            list = arrayList;
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(list.size() * 20);
        charArrayBuffer.append(HttpHeaders.COOKIE);
        charArrayBuffer.append(": ");
        for (int i10 = 0; i10 < list.size(); i10++) {
            bf.c cVar = list.get(i10);
            if (i10 > 0) {
                charArrayBuffer.append(';');
                charArrayBuffer.append(org.apache.http.message.r.SP);
            }
            charArrayBuffer.append(cVar.getName());
            String value = cVar.getValue();
            if (value != null) {
                charArrayBuffer.append('=');
                if (b(value)) {
                    charArrayBuffer.append('\"');
                    for (int i11 = 0; i11 < value.length(); i11++) {
                        char cCharAt = value.charAt(i11);
                        if (cCharAt == '\"' || cCharAt == '\\') {
                            charArrayBuffer.append('\\');
                        }
                        charArrayBuffer.append(cCharAt);
                    }
                    charArrayBuffer.append('\"');
                } else {
                    charArrayBuffer.append(value);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(new BufferedHeader(charArrayBuffer));
        return arrayList2;
    }

    @Override // bf.g
    public final int getVersion() {
        return 0;
    }

    @Override // bf.g
    public final org.apache.http.d getVersionHeader() {
        return null;
    }

    @Override // bf.g
    public final boolean match(bf.c cVar, bf.e eVar) {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        for (bf.d dVar : this.f34804a) {
            if (!dVar.match(cVar, eVar)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f8  */
    @Override // bf.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<bf.c> parse(org.apache.http.d r7, bf.e r8) throws org.apache.http.cookie.MalformedCookieException {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.cookie.k0.parse(org.apache.http.d, bf.e):java.util.List");
    }

    @Override // bf.g
    public final void validate(bf.c cVar, bf.e eVar) throws MalformedCookieException {
        jf.a.notNull(cVar, HttpHeaders.COOKIE);
        jf.a.notNull(eVar, "Cookie origin");
        for (bf.d dVar : this.f34804a) {
            dVar.validate(cVar, eVar);
        }
    }
}
