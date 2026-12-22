package org.spongycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class e extends c {
    public static final String TEXT_ENTRY = "text";

    public e(String str, String str2) throws NullPointerException {
        super(str, str2);
    }

    public String getText(Locale locale, TimeZone timeZone) throws MissingEntryException {
        return getEntry("text", locale, timeZone);
    }

    public e(String str, String str2, String str3) throws UnsupportedEncodingException, NullPointerException {
        super(str, str2, str3);
    }

    public String getText(Locale locale) throws MissingEntryException {
        return getEntry("text", locale, TimeZone.getDefault());
    }

    public e(String str, String str2, Object[] objArr) throws NullPointerException {
        super(str, str2, objArr);
    }

    public e(String str, String str2, String str3, Object[] objArr) throws UnsupportedEncodingException, NullPointerException {
        super(str, str2, str3, objArr);
    }
}
