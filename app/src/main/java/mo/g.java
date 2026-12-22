package mo;

import com.google.common.net.HttpHeaders;
import java.util.Map;
import okhttp3.Headers;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class g {
    public static q a(h hVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            hVar.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        return (q) hVar;
    }

    public static q b(h hVar, Headers headers) {
        hVar.getHeadersBuilder().addAll(headers);
        return (q) hVar;
    }

    public static q c(h hVar, String str) {
        hVar.getHeadersBuilder().add(str);
        return (q) hVar;
    }

    public static q d(h hVar, String str, String str2) {
        hVar.getHeadersBuilder().add(str, str2);
        return (q) hVar;
    }

    public static q e(h hVar, String str, String str2) {
        hVar.getHeadersBuilder().addUnsafeNonAscii(str, str2);
        return (q) hVar;
    }

    public static String f(h hVar, String str) {
        return hVar.getHeadersBuilder().get(str);
    }

    public static q g(h hVar, String str) {
        hVar.getHeadersBuilder().removeAll(str);
        return (q) hVar;
    }

    public static q h(h hVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            hVar.setHeader((String) entry.getKey(), (String) entry.getValue());
        }
        return (q) hVar;
    }

    public static q i(h hVar, String str, String str2) {
        hVar.getHeadersBuilder().set(str, str2);
        return (q) hVar;
    }

    public static q j(h hVar, String str, String str2) {
        Headers.Builder headersBuilder = hVar.getHeadersBuilder();
        headersBuilder.removeAll(str);
        headersBuilder.addUnsafeNonAscii(str, str2);
        return (q) hVar;
    }

    public static q k(h hVar, long j10) {
        return hVar.setRangeHeader(j10, -1L);
    }

    public static q l(h hVar, long j10, long j11) {
        if (j11 < j10) {
            j11 = -1;
        }
        String str = "bytes=" + j10 + "-";
        if (j11 >= 0) {
            str = str + j11;
        }
        return hVar.addHeader(HttpHeaders.RANGE, str);
    }
}
