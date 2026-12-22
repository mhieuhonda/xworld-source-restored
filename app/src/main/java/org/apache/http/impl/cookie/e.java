package org.apache.http.impl.cookie;

import com.google.common.net.HttpHeaders;
import java.util.Date;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: loaded from: classes7.dex */
public class e extends a implements bf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f34797a;

    public e(String[] strArr) {
        jf.a.notNull(strArr, "Array of date patterns");
        this.f34797a = (String[]) strArr.clone();
    }

    @Override // bf.b
    public String getAttributeName() {
        return bf.a.EXPIRES_ATTR;
    }

    @Override // org.apache.http.impl.cookie.a, bf.d
    public void parse(bf.l lVar, String str) throws MalformedCookieException {
        jf.a.notNull(lVar, HttpHeaders.COOKIE);
        if (str == null) {
            throw new MalformedCookieException("Missing value for 'expires' attribute");
        }
        Date date = te.b.parseDate(str, this.f34797a);
        if (date != null) {
            lVar.setExpiryDate(date);
            return;
        }
        throw new MalformedCookieException("Invalid 'expires' attribute: " + str);
    }
}
