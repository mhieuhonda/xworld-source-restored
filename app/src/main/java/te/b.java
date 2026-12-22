package te;

import androidx.credentials.o;
import j$.util.DesugarTimeZone;
import java.lang.ref.SoftReference;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static final TimeZone GMT;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Date f46052b;
    public static final String PATTERN_RFC1123 = "EEE, dd MMM yyyy HH:mm:ss zzz";
    public static final String PATTERN_RFC1036 = "EEE, dd-MMM-yy HH:mm:ss zzz";
    public static final String PATTERN_ASCTIME = "EEE MMM d HH:mm:ss yyyy";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f46051a = {PATTERN_RFC1123, PATTERN_RFC1036, PATTERN_ASCTIME};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ThreadLocal f46053a = new ThreadLocal();

        public static void clearThreadLocal() {
            f46053a.remove();
        }

        public static SimpleDateFormat formatFor(String str) {
            ThreadLocal threadLocal = f46053a;
            SoftReference softReference = (SoftReference) threadLocal.get();
            Map map = softReference == null ? null : (Map) softReference.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(new SoftReference(map));
            }
            SimpleDateFormat simpleDateFormat = (SimpleDateFormat) map.get(str);
            if (simpleDateFormat != null) {
                return simpleDateFormat;
            }
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str, Locale.US);
            simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            map.put(str, simpleDateFormat2);
            return simpleDateFormat2;
        }
    }

    static {
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        GMT = timeZone;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(timeZone);
        calendar.set(o.PRIORITY_DEFAULT, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        f46052b = calendar.getTime();
    }

    public static void clearThreadLocal() {
        a.clearThreadLocal();
    }

    public static String formatDate(Date date) {
        return formatDate(date, PATTERN_RFC1123);
    }

    public static Date parseDate(String str) {
        return parseDate(str, null, null);
    }

    public static String formatDate(Date date, String str) {
        jf.a.notNull(date, "Date");
        jf.a.notNull(str, "Pattern");
        return a.formatFor(str).format(date);
    }

    public static Date parseDate(String str, String[] strArr) {
        return parseDate(str, strArr, null);
    }

    public static Date parseDate(String str, String[] strArr, Date date) {
        jf.a.notNull(str, "Date value");
        if (strArr == null) {
            strArr = f46051a;
        }
        if (date == null) {
            date = f46052b;
        }
        if (str.length() > 1 && str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1);
        }
        for (String str2 : strArr) {
            SimpleDateFormat simpleDateFormat = a.formatFor(str2);
            simpleDateFormat.set2DigitYearStart(date);
            ParsePosition parsePosition = new ParsePosition(0);
            Date date2 = simpleDateFormat.parse(str, parsePosition);
            if (parsePosition.getIndex() != 0) {
                return date2;
            }
        }
        return null;
    }
}
