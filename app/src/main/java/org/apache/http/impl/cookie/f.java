package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import java.util.Date;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a implements bf.b {
    @Override // bf.b
    public String getAttributeName() {
        return bf.a.MAX_AGE_ATTR;
    }

    @Override // org.apache.http.impl.cookie.a, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        jf.a.notNull(lVar, HttpHeaders.COOKIE);
        if (str == null) {
            throw new MalformedCookieException("Missing value for 'max-age' attribute");
        }
        try {
            int i10 = Integer.parseInt(str);
            if (i10 >= 0) {
                lVar.setExpiryDate(new Date(System.currentTimeMillis() + (((long) i10) * 1000)));
                return;
            }
            throw new MalformedCookieException("Negative 'max-age' attribute: " + str);
        } catch (NumberFormatException unused) {
            throw new MalformedCookieException("Invalid 'max-age' attribute: " + str);
        }
    }
}
