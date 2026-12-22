package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class b extends c {
    public b(String str, String str2) {
        super(str, str2);
    }

    public String getLocaleString(Locale locale) {
        return getEntry(null, locale, null);
    }

    public b(String str, String str2, String str3) throws UnsupportedEncodingException, NullPointerException {
        super(str, str2, str3);
    }

    public b(String str, String str2, String str3, Object[] objArr) throws UnsupportedEncodingException, NullPointerException {
        super(str, str2, str3, objArr);
    }
}
