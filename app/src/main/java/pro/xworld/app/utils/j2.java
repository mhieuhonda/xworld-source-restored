package pro.xworld.app.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f41475a = new HashSet(Arrays.asList("com", "org", "net", "edu", "gov", "mil", "aero", "biz", "coop", TJAdUnitConstants.String.VIDEO_INFO, "museum", "name", "pro"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Pattern f41476b = Pattern.compile("(\\d{1,3}\\.){3}(\\d{1,3})");

    public static String a(URI uri) {
        String host = uri.getHost();
        if (f41476b.matcher(host).matches()) {
            return host;
        }
        String[] strArrSplit = host.split("\\.");
        if (strArrSplit.length < 2) {
            return v8.a.JWT_DELIMITER + host;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.insert(0, strArrSplit[strArrSplit.length - 1]);
        sb2.insert(0, v8.a.JWT_DELIMITER);
        for (int length = strArrSplit.length - 2; length >= 0; length--) {
            String str = strArrSplit[length];
            sb2.insert(0, str);
            sb2.insert(0, v8.a.JWT_DELIMITER);
            if (!f41475a.contains(str)) {
                return sb2.toString();
            }
        }
        return v8.a.JWT_DELIMITER + host;
    }

    public static boolean b(URL url, URL url2) {
        return (url.getHost() == null || url2.getHost() == null) ? url.getHost() == null && url2.getHost() == null : url.getHost().equalsIgnoreCase(url2.getHost());
    }

    public static boolean c(URL url, URL url2) {
        if (url.getProtocol() != url2.getProtocol() && (url.getProtocol() == null || !url.getProtocol().equalsIgnoreCase(url2.getProtocol()))) {
            return false;
        }
        String path = formatPath(url.getPath());
        String path2 = formatPath(url2.getPath());
        if (path == path2 || (path != null && path.equals(path2))) {
            return (url.getPort() != -1 ? url.getPort() : url.getDefaultPort()) == (url2.getPort() != -1 ? url2.getPort() : url2.getDefaultPort()) && b(url, url2);
        }
        return false;
    }

    public static boolean d(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || !str.equals(str2)) {
            return (str != null ? str.length() : 0) == 0 && (str2 != null ? str2.length() : 0) == 0;
        }
        return true;
    }

    public static String decodeUrl(String str) {
        try {
            return URLDecoder.decode(str);
        } catch (Exception unused) {
            return str;
        }
    }

    public static boolean equals(String str, String str2) {
        if (d(str, str2)) {
            return true;
        }
        if (str != null && str2 != null) {
            try {
                URL url = new URL(decodeUrl(str));
                URL url2 = new URL(decodeUrl(str2));
                if (d(url.getRef(), url2.getRef()) && d(url.getQuery(), url2.getQuery()) && c(url, url2)) {
                    return true;
                }
            } catch (MalformedURLException unused) {
            }
        }
        return false;
    }

    public static String formatPath(String str) {
        int iLastIndexOf;
        return (str != null && (iLastIndexOf = str.lastIndexOf("/")) >= 0 && iLastIndexOf == str.length() + (-1)) ? str.substring(0, str.lastIndexOf("/")) : str;
    }

    public static String getHostWithScheme(String str) {
        try {
            String host = new URL(str).getHost();
            if (host == null) {
                return null;
            }
            int iIndexOf = str.indexOf("/", str.indexOf(host) + host.length());
            return (iIndexOf < 0 || iIndexOf > str.length()) ? str : str.substring(0, iIndexOf);
        } catch (MalformedURLException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static String[] getLevelDomains(URL url) {
        String host = url.getHost();
        if (f41476b.matcher(host).matches()) {
            return new String[]{host};
        }
        String[] strArrSplit = host.split("\\.");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            if (i10 != 0 || !"www".equals(strArrSplit[i10])) {
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = i10; i11 < strArrSplit.length; i11++) {
                    sb2.append(v8.a.JWT_DELIMITER);
                    sb2.append(strArrSplit[i11]);
                }
                arrayList.add(sb2.toString());
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static float getQueryParameter(Uri uri, String str, float f10) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                return Float.parseFloat(queryParameter);
            }
        } catch (Exception unused) {
        }
        return f10;
    }

    public static String getSecondLevelDomain(String str) {
        if (str == null) {
            return null;
        }
        if (!str.startsWith(xd.n.SCHEME) && !str.startsWith("https://")) {
            return null;
        }
        try {
            return a(new URI(str));
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    public static String urlWithParam(String str, String str2, int i10) {
        return urlWithParam(str, str2, String.valueOf(i10));
    }

    public static String urlWithParams(String str, Map<String, Object> map) {
        if (map.size() == 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(2048);
        sb2.append(str);
        if (!str.contains("?")) {
            sb2.append("?");
        } else if (!str.endsWith("&")) {
            sb2.append("&");
        }
        boolean z10 = true;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!z10) {
                sb2.append("&");
            }
            try {
                sb2.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                sb2.append("=");
                sb2.append(URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue().toString(), "UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
            z10 = false;
        }
        return sb2.toString();
    }

    public static String urlWithoutParams(String str) {
        int iIndexOf;
        return (str != null && (iIndexOf = str.indexOf("?")) > 0) ? str.substring(0, iIndexOf) : str;
    }

    public static String urlWithParam(String str, String str2, float f10) {
        return urlWithParam(str, str2, String.valueOf(f10));
    }

    public static int getQueryParameter(Uri uri, String str, int i10) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                return Integer.parseInt(queryParameter);
            }
        } catch (Exception unused) {
        }
        return i10;
    }

    public static String urlWithParam(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(2048);
        sb2.append(str);
        if (!str.contains("?")) {
            sb2.append("?");
        } else {
            sb2.append("&");
        }
        try {
            sb2.append(URLEncoder.encode(str2, "UTF-8"));
            sb2.append("=");
            sb2.append(URLEncoder.encode(str3, "UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        return sb2.toString();
    }

    public static long getQueryParameter(Uri uri, String str, long j10) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                return Long.parseLong(queryParameter);
            }
        } catch (Exception unused) {
        }
        return j10;
    }

    public static String getQueryParameter(Uri uri, String str, String str2) {
        String queryParameter;
        try {
            queryParameter = uri.getQueryParameter(str);
        } catch (Exception unused) {
        }
        return queryParameter != null ? queryParameter : str2;
    }
}
