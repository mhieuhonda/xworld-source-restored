package com.fasterxml.jackson.databind.util;

import j$.util.DesugarTimeZone;
import j$.util.Objects;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    protected static final int DEF_8601_LEN = 29;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f18238a = DesugarTimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i10, char c10) {
        return i10 < str.length() && str.charAt(i10) == c10;
    }

    public static int b(String str, int i10) {
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < '0' || cCharAt > '9') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static int c(String str, int i10, int i11) {
        int i12;
        int i13;
        if (i10 < 0 || i11 > str.length() || i10 > i11) {
            throw new NumberFormatException(str);
        }
        if (i10 < i11) {
            i13 = i10 + 1;
            int iDigit = Character.digit(str.charAt(i10), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
            }
            i12 = -iDigit;
        } else {
            i12 = 0;
            i13 = i10;
        }
        while (i13 < i11) {
            int i14 = i13 + 1;
            int iDigit2 = Character.digit(str.charAt(i13), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
            }
            i12 = (i12 * 10) - iDigit2;
            i13 = i14;
        }
        return -i12;
    }

    public static String format(Date date) {
        return format(date, false, f18238a);
    }

    public static Date parse(String str, ParsePosition parsePosition) throws ParseException {
        int i10;
        int i11;
        int i12;
        int iC;
        int length;
        TimeZone timeZone;
        char cCharAt;
        Objects.requireNonNull(str);
        try {
            int index = parsePosition.getIndex();
            int i13 = index + 4;
            int iC2 = c(str, index, i13);
            if (a(str, i13, '-')) {
                i13 = index + 5;
            }
            int i14 = i13 + 2;
            int iC3 = c(str, i13, i14);
            if (a(str, i14, '-')) {
                i14 = i13 + 3;
            }
            int i15 = i14 + 2;
            int iC4 = c(str, i14, i15);
            boolean zA = a(str, i15, 'T');
            if (!zA && str.length() <= i15) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iC2, iC3 - 1, iC4);
                parsePosition.setIndex(i15);
                return gregorianCalendar.getTime();
            }
            if (zA) {
                int i16 = i14 + 5;
                int iC5 = c(str, i14 + 3, i16);
                if (a(str, i16, kotlinx.serialization.json.internal.b.COLON)) {
                    i16 = i14 + 6;
                }
                int i17 = i16 + 2;
                int iC6 = c(str, i16, i17);
                if (a(str, i17, kotlinx.serialization.json.internal.b.COLON)) {
                    i17 = i16 + 3;
                }
                if (str.length() <= i17 || (cCharAt = str.charAt(i17)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
                    i15 = i17;
                    i10 = iC5;
                    i12 = 0;
                    iC = 0;
                } else {
                    int i18 = i17 + 2;
                    iC = c(str, i17, i18);
                    if (iC > 59 && iC < 63) {
                        iC = 59;
                    }
                    if (a(str, i18, he.e.EXTENSION_SEPARATOR)) {
                        int i19 = i17 + 3;
                        int iB = b(str, i17 + 4);
                        int iMin = Math.min(iB, i17 + 6);
                        int iC7 = c(str, i19, iMin);
                        int i20 = iMin - i19;
                        if (i20 == 1) {
                            iC7 *= 100;
                        } else if (i20 == 2) {
                            iC7 *= 10;
                        }
                        i10 = iC5;
                        i15 = iB;
                        i11 = iC6;
                        i12 = iC7;
                    } else {
                        i10 = iC5;
                        i15 = i18;
                        i12 = 0;
                    }
                }
                i11 = iC6;
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
                iC = 0;
            }
            if (str.length() <= i15) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            char cCharAt2 = str.charAt(i15);
            if (cCharAt2 == 'Z') {
                timeZone = f18238a;
                length = i15 + 1;
            } else {
                if (cCharAt2 != '+' && cCharAt2 != '-') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                }
                String strSubstring = str.substring(i15);
                length = i15 + strSubstring.length();
                if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                    timeZone = f18238a;
                } else {
                    String str2 = "GMT" + strSubstring;
                    TimeZone timeZone2 = DesugarTimeZone.getTimeZone(str2);
                    String id2 = timeZone2.getID();
                    if (!id2.equals(str2) && !id2.replace(":", "").equals(str2)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone2.getID());
                    }
                    timeZone = timeZone2;
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, iC2);
            gregorianCalendar2.set(2, iC3 - 1);
            gregorianCalendar2.set(5, iC4);
            gregorianCalendar2.set(11, i10);
            gregorianCalendar2.set(12, i11);
            gregorianCalendar2.set(13, iC);
            gregorianCalendar2.set(14, i12);
            parsePosition.setIndex(length);
            return gregorianCalendar2.getTime();
        } catch (Exception e10) {
            String str3 = '\"' + str + '\"';
            String message = e10.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e10.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date " + str3 + ": " + message, parsePosition.getIndex());
            parseException.initCause(e10);
            throw parseException;
        }
    }

    public static String format(Date date, boolean z10) {
        return format(date, z10, f18238a);
    }

    @Deprecated
    public static String format(Date date, boolean z10, TimeZone timeZone) {
        return format(date, z10, timeZone, Locale.US);
    }

    public static String format(Date date, boolean z10, TimeZone timeZone, Locale locale) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, locale);
        gregorianCalendar.setTime(date);
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append(String.format("%04d-%02d-%02dT%02d:%02d:%02d", Integer.valueOf(gregorianCalendar.get(1)), Integer.valueOf(gregorianCalendar.get(2) + 1), Integer.valueOf(gregorianCalendar.get(5)), Integer.valueOf(gregorianCalendar.get(11)), Integer.valueOf(gregorianCalendar.get(12)), Integer.valueOf(gregorianCalendar.get(13))));
        if (z10) {
            sb2.append(String.format(".%03d", Integer.valueOf(gregorianCalendar.get(14))));
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i10 = offset / 60000;
            sb2.append(String.format("%c%02d:%02d", Character.valueOf(offset < 0 ? '-' : '+'), Integer.valueOf(Math.abs(i10 / 60)), Integer.valueOf(Math.abs(i10 % 60))));
        } else {
            sb2.append('Z');
        }
        return sb2.toString();
    }
}
