package eo;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static URL f24593a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24594a = 3000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f24595b;

        public a(Map map) {
            this.f24595b = null;
            this.f24595b = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                this.f24595b.add(new Pair(entry.getKey(), entry.getValue()));
            }
        }

        public String a() throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) c.f24593a.openConnection();
            httpURLConnection.setReadTimeout(this.f24594a);
            httpURLConnection.setConnectTimeout(this.f24594a + 5000);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            ArrayList arrayList = new ArrayList(this.f24595b.size());
            for (Pair pair : this.f24595b) {
                Object obj = pair.first;
                if (obj != null && pair.second != null) {
                    arrayList.add(String.format("%s=%s", URLEncoder.encode((String) obj, "UTF-8"), URLEncoder.encode((String) pair.second, "UTF-8")));
                }
            }
            String strJoin = TextUtils.join("&", arrayList);
            if (strJoin.length() > 0) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                bufferedWriter.write(strJoin);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
            }
            return c.d(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        }
    }

    static {
        try {
            f24593a = new URL(ru.ok.android.sdk.d.API_URL);
        } catch (MalformedURLException e10) {
            Log.e(ru.ok.android.sdk.d.LOG_TAG, e10.getLocalizedMessage());
        }
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static String d(InputStream inputStream, int i10) {
        int i11;
        StringBuilder sb2 = new StringBuilder(Math.max(i10, 128));
        char[] cArr = new char[4096];
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
        do {
            try {
                i11 = inputStreamReader.read(cArr, 0, 4096);
                if (i11 > 0) {
                    sb2.append(cArr, 0, i11);
                }
            } catch (Throwable th2) {
                c(inputStreamReader);
                throw th2;
            }
        } while (i11 >= 0);
        c(inputStreamReader);
        return sb2.toString();
    }

    public static final String encode(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            Log.e(ru.ok.android.sdk.d.LOG_TAG, e10.getLocalizedMessage());
            return null;
        }
    }

    public static final String executeRequest(Map<String, String> map) throws IOException {
        if (map != null && map.containsKey("method") && map.containsKey(ru.ok.android.sdk.d.PARAM_APP_KEY)) {
            return new a(map).a();
        }
        return null;
    }

    public static final Bundle getUrlParameters(String str) {
        Bundle bundle = new Bundle();
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit.length > 1) {
            for (String str2 : strArrSplit[1].split("[&#]")) {
                String[] strArrSplit2 = str2.split("=");
                bundle.putString(URLDecoder.decode(strArrSplit2[0]), strArrSplit2.length > 1 ? URLDecoder.decode(strArrSplit2[1]) : null);
            }
        }
        return bundle;
    }
}
