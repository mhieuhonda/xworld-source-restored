package org.spongycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class a extends d {
    public static final String DETAIL_ENTRY = "details";
    public static final String SUMMARY_ENTRY = "summary";

    public a(String str, String str2) throws NullPointerException {
        super(str, str2);
    }

    public String getDetail(Locale locale, TimeZone timeZone) throws MissingEntryException {
        return getEntry("details", locale, timeZone);
    }

    public String getSummary(Locale locale, TimeZone timeZone) throws MissingEntryException {
        return getEntry("summary", locale, timeZone);
    }

    public a(String str, String str2, String str3) throws UnsupportedEncodingException, NullPointerException {
        super(str, str2, str3);
    }

    public String getDetail(Locale locale) throws MissingEntryException {
        return getEntry("details", locale, TimeZone.getDefault());
    }

    public String getSummary(Locale locale) throws MissingEntryException {
        return getEntry("summary", locale, TimeZone.getDefault());
    }

    public a(String str, String str2, Object[] objArr) throws NullPointerException {
        super(str, str2, objArr);
    }

    public a(String str, String str2, String str3, Object[] objArr) throws UnsupportedEncodingException, NullPointerException {
        super(str, str2, str3, objArr);
    }
}
