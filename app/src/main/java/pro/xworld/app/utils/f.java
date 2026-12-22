package pro.xworld.app.utils;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import pro.xworld.app.net.bean.WebData;

/* JADX INFO: loaded from: classes8.dex */
public class f {
    public static boolean a(Context context, String str, String str2, String str3, boolean z10, boolean z11) {
        if (TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            Intent intentCreateLinkIntent = createLinkIntent(context, str3);
            if (intentCreateLinkIntent != null) {
                return x0.startActivity(context, intentCreateLinkIntent);
            }
            if (z10) {
                return updateApp(context, str3);
            }
            return false;
        }
        if (!z10 && !z11) {
            return false;
        }
        if (!z11) {
            return updateApp(context, str3);
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str3));
            if (TextUtils.isEmpty(str2)) {
                intent.setPackage(str);
            } else {
                intent.setComponent(new ComponentName(str, str2));
            }
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            if (m2.areActivityIntent(context, intent)) {
                context.startActivity(intent);
                return true;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return false;
    }

    public static String addUrlParam(String str, HashMap<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str);
        if (map != null && !map.isEmpty()) {
            if (!str.contains("?")) {
                sb2.append("?");
            }
            for (String str2 : map.keySet()) {
                try {
                    if (!str.contains(str2)) {
                        if (!sb2.toString().endsWith("?") && !sb2.toString().endsWith("&")) {
                            sb2.append("&");
                        }
                        sb2.append(str2);
                        sb2.append("=");
                        Object obj = map.get(str2);
                        sb2.append(URLEncoder.encode(obj == null ? "" : obj.toString(), "UTF-8"));
                    }
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                }
            }
        }
        return sb2.toString();
    }

    public static Intent createLinkIntent(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null && str.startsWith("intent://")) {
            try {
                Intent uri = Intent.parseUri(str, 1);
                uri.addCategory("android.intent.category.BROWSABLE");
                uri.setComponent(null);
                uri.setSelector(null);
                if (m2.areActivityIntent(context, uri)) {
                    return uri;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public static HashMap<String, Object> getUrlParameter(String str, boolean z10) {
        HashMap<String, Object> map = new HashMap<>();
        if (z10) {
            try {
                str = URLDecoder.decode(str, "utf-8");
            } catch (Exception e10) {
                e10.printStackTrace();
                return map;
            }
        }
        int iIndexOf = str.indexOf(63);
        if (iIndexOf != -1) {
            for (String str2 : str.substring(iIndexOf + 1).split("&")) {
                map.put(str2.substring(0, str2.indexOf("=")), str2.substring(str2.indexOf("=") + 1));
            }
        }
        return map;
    }

    public static void gotoGooglePlay(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("market://details?id=" + str));
            intent.setPackage("com.android.vending");
            if (m2.areActivityIntent(context, intent)) {
                context.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse("https://play.google.com/store/apps/details?id=" + str));
            if (m2.areActivityIntent(context, intent2)) {
                context.startActivity(intent2);
            }
        } catch (ActivityNotFoundException | NullPointerException unused) {
        }
    }

    public static boolean jumpToAppStore(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str2)) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str2));
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        boolean zStartActivity = x0.startActivity(context, intent);
        if (!zStartActivity) {
            System.out.println("jump to app store failed!");
        }
        return zStartActivity;
    }

    public static boolean openLinkOrWebView(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str) || context == null) {
            return false;
        }
        if (openRoutePage(context, str, str2, false)) {
            return true;
        }
        Intent intentCreateLinkIntent = createLinkIntent(context, str);
        if (intentCreateLinkIntent != null) {
            return x0.startActivity(context, intentCreateLinkIntent);
        }
        if (str.startsWith("/")) {
            str = ClickWebPageHandler.getWebUrl(str);
        } else if (str.startsWith(xd.n.SCHEME) || str.startsWith("https://")) {
            HashMap map = new HashMap();
            map.put("flag_multiple_tasks", 1);
            str = addUrlParam(str, map);
        }
        if (!str.startsWith(xd.n.SCHEME) && !str.startsWith("https://")) {
            return false;
        }
        ClickWebPageHandler.INSTANCE.showMultipleTaskWebView(context, str, str2);
        return true;
    }

    public static boolean openOutsideAppWithUri(Context context, Map<String, String> map, String str, boolean z10) {
        String str2;
        String value;
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                str2 = "";
                value = str2;
                break;
            }
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            if (!TextUtils.isEmpty(key) && pro.xworld.usagewindow.b0.isPackageInstalled(context, key)) {
                value = next.getValue();
                str2 = key;
                break;
            }
        }
        return a(context, str2, value, str, z10, !TextUtils.isEmpty(str2));
    }

    public static boolean openRoutePage(Context context, String str) {
        Intent intentCreateIntent = kn.i.getInstance().createIntent(context, str);
        if (intentCreateIntent == null) {
            return false;
        }
        context.startActivity(intentCreateIntent);
        return true;
    }

    public static boolean openWebPage(Context context, String str, WebData webData) {
        if ("webview".equalsIgnoreCase(str)) {
            ClickWebPageHandler.INSTANCE.showWebView(context, webData);
            return true;
        }
        if ("chrometab".equalsIgnoreCase(str)) {
            bn.c.getInstance(context).launchUrl(context, webData.getUrl(), true, webData.getMultipleTasks() == 1);
            return true;
        }
        if ("browser".equalsIgnoreCase(str)) {
            return showLink(context, webData.getUrl());
        }
        return false;
    }

    public static boolean showLink(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return false;
        }
        Intent intentCreateLinkIntent = createLinkIntent(context, str);
        if (intentCreateLinkIntent == null) {
            intentCreateLinkIntent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        }
        return x0.startActivity(context, intentCreateLinkIntent);
    }

    public static boolean showNotifyLink(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str) || context == null) {
            return false;
        }
        if (str.startsWith("https://web.xworld.pro/pool")) {
            str = "xworld://home?tab=game";
        }
        if (str.startsWith("https://web.xworld.pro/petV2")) {
            str = "xworld://home?tab=nft";
        }
        if (str.startsWith("xworld://")) {
            openRoutePage(context, str, str2, false);
            return true;
        }
        if (str.startsWith("/")) {
            ClickWebPageHandler.INSTANCE.showWebView(context, str, true);
            return true;
        }
        if (!URLUtil.isHttpUrl(str) && !URLUtil.isHttpsUrl(str)) {
            return showLink(context, str);
        }
        ClickWebPageHandler.INSTANCE.showMultipleTaskWebView(context, str, str2);
        return true;
    }

    public static void tryOpenInChromeTabs(Context context, String str) {
        try {
            bn.c.getInstance(context).launchUrl(context, str);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static boolean updateApp(Context context, String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            if (!m2.areActivityIntent(context, intent)) {
                return false;
            }
            context.startActivity(intent);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean openRoutePage(Context context, String str, String str2, boolean z10) {
        if (TextUtils.isEmpty(str) || context == null) {
            return false;
        }
        if (!str.startsWith("xblocal://product") && !str.startsWith("xworld://product")) {
            if (!str.startsWith("xblocal://collection") && !str.startsWith("xworld://collection")) {
                if (str.startsWith("xblocal://web")) {
                    ClickWebPageHandler.INSTANCE.checkRouteWebPage(context, str, z10);
                    return true;
                }
                return openRoutePage(context, str);
            }
            ClickWebPageHandler.INSTANCE.checkRouteCollectionPage(context, str, z10);
            return true;
        }
        ClickWebPageHandler.INSTANCE.checkRouteProductPage(context, str, str2, z10);
        return true;
    }

    public static boolean openOutsideAppWithUri(Context context, String str, String str2, String str3, boolean z10) {
        return a(context, str, str2, str3, z10, !TextUtils.isEmpty(str) ? pro.xworld.usagewindow.b0.isPackageInstalled(context, str) : false);
    }
}
