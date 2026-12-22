package go;

import com.google.common.net.HttpHeaders;
import j$.util.Objects;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public static boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static Set b(Headers headers) {
        Set treeSet = Collections.EMPTY_SET;
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (HttpHeaders.VARY.equalsIgnoreCase(headers.name(i10))) {
                String strValue = headers.value(i10);
                if (treeSet.isEmpty()) {
                    treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strValue.split(",")) {
                    treeSet.add(str.trim());
                }
            }
        }
        return treeSet;
    }

    public static Set c(Response response) {
        return b(response.headers());
    }

    public static Headers d(Headers headers, Headers headers2) {
        Set setB = b(headers2);
        if (setB.isEmpty()) {
            return new Headers.Builder().build();
        }
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strName = headers.name(i10);
            if (setB.contains(strName)) {
                builder.add(strName, headers.value(i10));
            }
        }
        return builder.build();
    }

    public static Headers e(Response response) {
        return d(response.networkResponse().request().headers(), response.headers());
    }

    public static boolean f(Response response, Headers headers, Request request) {
        for (String str : c(response)) {
            if (!a(headers.values(str), request.headers(str))) {
                return false;
            }
        }
        return true;
    }
}
