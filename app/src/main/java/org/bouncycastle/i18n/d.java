package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class d extends e {
    public static final String TITLE_ENTRY = "title";

    public d(String str, String str2) throws NullPointerException {
        super(str, str2);
    }

    public String getTitle(Locale locale) throws MissingEntryException {
        return getEntry("title", locale, TimeZone.getDefault());
    }

    public d(String str, String str2, String str3) throws UnsupportedEncodingException, NullPointerException {
        super(str, str2, str3);
    }

    public String getTitle(Locale locale, TimeZone timeZone) throws MissingEntryException {
        return getEntry("title", locale, timeZone);
    }

    public d(String str, String str2, String str3, Object[] objArr) throws UnsupportedEncodingException, NullPointerException {
        super(str, str2, str3, objArr);
    }

    public d(String str, String str2, Object[] objArr) throws NullPointerException {
        super(str, str2, objArr);
    }
}
