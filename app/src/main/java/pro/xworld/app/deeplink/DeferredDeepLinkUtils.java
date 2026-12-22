package pro.xworld.app.deeplink;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import pro.xworld.app.bean.ReportDeeplink;
import pro.xworld.app.utils.w1;

/* JADX INFO: loaded from: classes7.dex */
public class DeferredDeepLinkUtils {
    private static final String KEY_DEFER_DEEPLINK_COUNT = "key.defer_deeplink_count";
    private static final String KEY_DEFER_DEEPLINK_PREF = "key.defer_deeplink_event";
    private static final String KEY_DEFER_DEEPLINK_REPORTED_PREF = "key.defer_deeplink_reported";

    public static List<ReportDeeplink> getDeferDeeplinkEvents(Context context) {
        ReportDeeplink reportDeeplink;
        ArrayList arrayList = new ArrayList();
        if (w1.getInt(context, KEY_DEFER_DEEPLINK_COUNT, 0) > 0) {
            Iterator<Map.Entry<String, ?>> it = w1.getPreferences(context).getAll().entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (key.startsWith(KEY_DEFER_DEEPLINK_PREF) && (reportDeeplink = (ReportDeeplink) w1.getObject(context, key, ReportDeeplink.class)) != null) {
                    arrayList.add(reportDeeplink);
                }
            }
        }
        return arrayList;
    }

    public static boolean isDeferDeeplinkEventReported(Context context, ReportDeeplink reportDeeplink) {
        return w1.getBoolean(context, KEY_DEFER_DEEPLINK_REPORTED_PREF + reportDeeplink.source.name(), false);
    }

    public static void removeDeferDeeplinkEvent(Context context, ReportDeeplink reportDeeplink) {
        String str = reportDeeplink.appsflyerType;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        String str2 = KEY_DEFER_DEEPLINK_PREF + reportDeeplink.source.name() + str;
        if (w1.contains(context, str2)) {
            w1.remove(context, str2);
            w1.putInt(context, KEY_DEFER_DEEPLINK_COUNT, Math.max(w1.getInt(context, KEY_DEFER_DEEPLINK_COUNT, 0) - 1, 0));
        }
    }

    public static void saveDeferDeeplinkEvent(Context context, ReportDeeplink reportDeeplink) {
        String str = reportDeeplink.appsflyerType;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        String str2 = KEY_DEFER_DEEPLINK_PREF + reportDeeplink.source.name() + str;
        if (!w1.contains(context, str2)) {
            w1.putInt(context, KEY_DEFER_DEEPLINK_COUNT, w1.getInt(context, KEY_DEFER_DEEPLINK_COUNT, 0) + 1);
        }
        w1.setObject(context, str2, reportDeeplink);
    }

    public static void setDeferDeeplinkEventReported(Context context, ReportDeeplink reportDeeplink, boolean z10) {
        w1.putBoolean(context, KEY_DEFER_DEEPLINK_REPORTED_PREF + reportDeeplink.source.name(), z10);
    }

    public static void removeDeferDeeplinkEvent(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        String str3 = KEY_DEFER_DEEPLINK_PREF + str + str2;
        if (w1.contains(context, str3)) {
            w1.remove(context, str3);
            w1.putInt(context, KEY_DEFER_DEEPLINK_COUNT, Math.max(w1.getInt(context, KEY_DEFER_DEEPLINK_COUNT, 0) - 1, 0));
        }
    }
}
