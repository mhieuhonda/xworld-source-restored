package j$.time.format;

import j$.time.chrono.Chronology;
import j$.util.concurrent.ConcurrentHashMap;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f28870a = new ConcurrentHashMap(16, 0.75f, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f28871b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f28872c = new z();

    public String c(j$.time.temporal.p pVar, long j10, TextStyle textStyle, Locale locale) {
        Object objA = a(pVar, locale);
        if (objA instanceof y) {
            return ((y) objA).a(j10, textStyle);
        }
        return null;
    }

    public String b(Chronology chronology, j$.time.temporal.p pVar, long j10, TextStyle textStyle, Locale locale) {
        if (chronology == j$.time.chrono.p.f28741d || !(pVar instanceof j$.time.temporal.a)) {
            return c(pVar, j10, textStyle, locale);
        }
        return null;
    }

    public Iterator e(j$.time.temporal.p pVar, TextStyle textStyle, Locale locale) {
        List list;
        Object objA = a(pVar, locale);
        if (!(objA instanceof y) || (list = (List) ((HashMap) ((y) objA).f28869b).get(textStyle)) == null) {
            return null;
        }
        return list.iterator();
    }

    public Iterator d(Chronology chronology, j$.time.temporal.p pVar, TextStyle textStyle, Locale locale) {
        if (chronology == j$.time.chrono.p.f28741d || !(pVar instanceof j$.time.temporal.a)) {
            return e(pVar, textStyle, locale);
        }
        return null;
    }

    public static Object a(j$.time.temporal.p pVar, Locale locale) {
        Object yVar;
        long j10;
        String strSubstring;
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(pVar, locale);
        ConcurrentHashMap concurrentHashMap = f28870a;
        V v10 = concurrentHashMap.get(simpleImmutableEntry);
        if (v10 != 0) {
            return v10;
        }
        HashMap map = new HashMap();
        if (pVar == j$.time.temporal.a.ERA) {
            DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            String[] eras = dateFormatSymbols.getEras();
            for (int i10 = 0; i10 < eras.length; i10++) {
                if (!eras[i10].isEmpty()) {
                    long j11 = i10;
                    map2.put(Long.valueOf(j11), eras[i10]);
                    Long lValueOf = Long.valueOf(j11);
                    String str = eras[i10];
                    map3.put(lValueOf, str.substring(0, Character.charCount(str.codePointAt(0))));
                }
            }
            if (!map2.isEmpty()) {
                map.put(TextStyle.FULL, map2);
                map.put(TextStyle.SHORT, map2);
                map.put(TextStyle.NARROW, map3);
            }
            yVar = new y(map);
        } else {
            long j12 = 1;
            if (pVar == j$.time.temporal.a.MONTH_OF_YEAR) {
                int length = DateFormatSymbols.getInstance(locale).getMonths().length;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (long j13 = 1; j13 <= length; j13++) {
                    String strX = j$.com.android.tools.r8.a.x(j13, "LLLL", locale);
                    linkedHashMap.put(Long.valueOf(j13), strX);
                    linkedHashMap2.put(Long.valueOf(j13), strX.substring(0, Character.charCount(strX.codePointAt(0))));
                    linkedHashMap3.put(Long.valueOf(j13), j$.com.android.tools.r8.a.x(j13, "LLL", locale));
                }
                if (length > 0) {
                    map.put(TextStyle.FULL_STANDALONE, linkedHashMap);
                    map.put(TextStyle.NARROW_STANDALONE, linkedHashMap2);
                    map.put(TextStyle.SHORT_STANDALONE, linkedHashMap3);
                    map.put(TextStyle.FULL, linkedHashMap);
                    map.put(TextStyle.NARROW, linkedHashMap2);
                    map.put(TextStyle.SHORT, linkedHashMap3);
                }
                yVar = new y(map);
            } else if (pVar == j$.time.temporal.a.DAY_OF_WEEK) {
                int length2 = DateFormatSymbols.getInstance(locale).getWeekdays().length;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                boolean z10 = locale == Locale.SIMPLIFIED_CHINESE || locale == Locale.TRADITIONAL_CHINESE;
                long j14 = 1;
                while (j14 <= length2) {
                    String strW = j$.com.android.tools.r8.a.w(j14, "cccc", locale);
                    linkedHashMap4.put(Long.valueOf(j14), strW);
                    Long lValueOf2 = Long.valueOf(j14);
                    if (!z10) {
                        j10 = j12;
                        strSubstring = strW.substring(0, Character.charCount(strW.codePointAt(0)));
                    } else {
                        j10 = j12;
                        strSubstring = new StringBuilder().appendCodePoint(strW.codePointBefore(strW.length())).toString();
                    }
                    linkedHashMap5.put(lValueOf2, strSubstring);
                    linkedHashMap6.put(Long.valueOf(j14), j$.com.android.tools.r8.a.w(j14, "ccc", locale));
                    j14 += j10;
                    j12 = j10;
                }
                if (length2 > 0) {
                    map.put(TextStyle.FULL_STANDALONE, linkedHashMap4);
                    map.put(TextStyle.NARROW_STANDALONE, linkedHashMap5);
                    map.put(TextStyle.SHORT_STANDALONE, linkedHashMap6);
                    map.put(TextStyle.FULL, linkedHashMap4);
                    map.put(TextStyle.NARROW, linkedHashMap5);
                    map.put(TextStyle.SHORT, linkedHashMap6);
                }
                yVar = new y(map);
            } else if (pVar == j$.time.temporal.a.AMPM_OF_DAY) {
                DateFormatSymbols dateFormatSymbols2 = DateFormatSymbols.getInstance(locale);
                HashMap map4 = new HashMap();
                HashMap map5 = new HashMap();
                String[] amPmStrings = dateFormatSymbols2.getAmPmStrings();
                for (int i11 = 0; i11 < amPmStrings.length; i11++) {
                    if (!amPmStrings[i11].isEmpty()) {
                        long j15 = i11;
                        map4.put(Long.valueOf(j15), amPmStrings[i11]);
                        Long lValueOf3 = Long.valueOf(j15);
                        String str2 = amPmStrings[i11];
                        map5.put(lValueOf3, str2.substring(0, Character.charCount(str2.codePointAt(0))));
                    }
                }
                if (!map4.isEmpty()) {
                    map.put(TextStyle.FULL, map4);
                    map.put(TextStyle.SHORT, map4);
                    map.put(TextStyle.NARROW, map5);
                }
                yVar = new y(map);
            } else {
                yVar = "";
            }
        }
        concurrentHashMap.putIfAbsent(simpleImmutableEntry, yVar);
        return concurrentHashMap.get(simpleImmutableEntry);
    }
}
