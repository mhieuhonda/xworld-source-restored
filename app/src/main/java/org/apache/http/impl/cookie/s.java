package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import java.util.Date;
import java.util.regex.Pattern;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class s extends a implements bf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f34819a = Pattern.compile("^\\-?[0-9]+$");

    @Override // bf.b
    public String getAttributeName() {
        return bf.a.MAX_AGE_ATTR;
    }

    @Override // org.apache.http.impl.cookie.a, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        jf.a.notNull(lVar, HttpHeaders.COOKIE);
        if (!jf.h.isBlank(str) && f34819a.matcher(str).matches()) {
            try {
                int i10 = Integer.parseInt(str);
                lVar.setExpiryDate(i10 >= 0 ? new Date(System.currentTimeMillis() + (((long) i10) * 1000)) : new Date(Long.MIN_VALUE));
            } catch (NumberFormatException unused) {
            }
        }
    }
}
