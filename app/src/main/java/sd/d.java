package sd;

import android.os.Build;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import sd.a;
import yd.f;

/* JADX INFO: loaded from: classes7.dex */
public class d implements sd.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45613a = 7000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45614b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45615c = 7000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f45616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f45617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f45618f;

    public static class a implements a.InterfaceC0661a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HttpURLConnection f45619a;

        public a(HttpURLConnection httpURLConnection) {
            this.f45619a = httpURLConnection;
        }

        @Override // sd.a.InterfaceC0661a
        public int getCode() throws IOException {
            return this.f45619a.getResponseCode();
        }

        @Override // sd.a.InterfaceC0661a
        @NonNull
        public InputStream getContent() throws IOException {
            return this.f45619a.getInputStream();
        }

        @Override // sd.a.InterfaceC0661a
        public String getContentEncoding() {
            return this.f45619a.getContentEncoding();
        }

        @Override // sd.a.InterfaceC0661a
        public long getContentLength() {
            return Build.VERSION.SDK_INT >= 24 ? this.f45619a.getContentLengthLong() : getHeaderFieldLong("content-length", -1L);
        }

        @Override // sd.a.InterfaceC0661a
        public String getContentType() {
            return this.f45619a.getContentType();
        }

        @Override // sd.a.InterfaceC0661a
        public String getHeaderField(@NonNull String str) {
            return this.f45619a.getHeaderField(str);
        }

        @Override // sd.a.InterfaceC0661a
        public int getHeaderFieldInt(@NonNull String str, int i10) {
            return this.f45619a.getHeaderFieldInt(str, i10);
        }

        @Override // sd.a.InterfaceC0661a
        public long getHeaderFieldLong(@NonNull String str, long j10) {
            if (Build.VERSION.SDK_INT >= 24) {
                return this.f45619a.getHeaderFieldLong(str, j10);
            }
            try {
                return Long.parseLong(this.f45619a.getHeaderField(str));
            } catch (Exception unused) {
                return j10;
            }
        }

        @Override // sd.a.InterfaceC0661a
        public String getHeadersString() {
            Map<String, List<String>> headerFields = this.f45619a.getHeaderFields();
            if (headerFields == null || headerFields.size() == 0) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[");
            for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                if (sb2.length() != 1) {
                    sb2.append(", ");
                }
                sb2.append("{");
                sb2.append(entry.getKey());
                sb2.append(":");
                List<String> value = entry.getValue();
                if (value.size() == 0) {
                    sb2.append("");
                } else if (value.size() == 1) {
                    sb2.append(value.get(0));
                } else {
                    sb2.append(value.toString());
                }
                sb2.append("}");
            }
            sb2.append("]");
            return sb2.toString();
        }

        @Override // sd.a.InterfaceC0661a
        public String getMessage() throws IOException {
            return this.f45619a.getResponseMessage();
        }

        @Override // sd.a.InterfaceC0661a
        public boolean isContentChunked() {
            String headerField = this.f45619a.getHeaderField("Transfer-Encoding");
            if (headerField != null) {
                headerField = headerField.trim();
            }
            return org.apache.http.protocol.e.CHUNK_CODING.equalsIgnoreCase(headerField);
        }

        @Override // sd.a.InterfaceC0661a
        public void releaseConnection() {
            try {
                f.close(getContent());
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // sd.a
    @NonNull
    public /* bridge */ /* synthetic */ sd.a addExtraHeaders(Map map) {
        return addExtraHeaders((Map<String, String>) map);
    }

    @Override // sd.a
    public boolean canRetry(@NonNull Throwable th2) {
        return th2 instanceof SocketTimeoutException;
    }

    @Override // sd.a
    public Map<String, String> getAddExtraHeaders() {
        return this.f45618f;
    }

    @Override // sd.a
    public int getConnectTimeout() {
        return this.f45615c;
    }

    @Override // sd.a
    public Map<String, String> getExtraHeaders() {
        return this.f45617e;
    }

    @Override // sd.a
    public int getMaxRetryCount() {
        return this.f45614b;
    }

    @Override // sd.a
    public int getReadTimeout() {
        return this.f45613a;
    }

    @Override // sd.a
    @NonNull
    public a.InterfaceC0661a getResponse(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(this.f45615c);
        httpURLConnection.setReadTimeout(this.f45613a);
        httpURLConnection.setDoInput(true);
        String str2 = this.f45616d;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        Map map = this.f45618f;
        if (map != null && map.size() > 0) {
            for (Map.Entry entry : this.f45618f.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Map map2 = this.f45617e;
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry entry2 : this.f45617e.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        processRequest(str, httpURLConnection);
        httpURLConnection.connect();
        return new a(httpURLConnection);
    }

    @Override // sd.a
    public String getUserAgent() {
        return this.f45616d;
    }

    @Override // sd.a
    @NonNull
    public /* bridge */ /* synthetic */ sd.a setExtraHeaders(Map map) {
        return setExtraHeaders((Map<String, String>) map);
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "%s(maxRetryCount=%d,connectTimeout=%d,readTimeout=%d,userAgent=%s)", "HurlStack", Integer.valueOf(this.f45614b), Integer.valueOf(this.f45615c), Integer.valueOf(this.f45613a), this.f45616d);
    }

    @Override // sd.a
    @NonNull
    public d addExtraHeaders(Map<String, String> map) {
        this.f45618f = map;
        return this;
    }

    @Override // sd.a
    @NonNull
    public d setConnectTimeout(int i10) {
        this.f45615c = i10;
        return this;
    }

    @Override // sd.a
    @NonNull
    public d setExtraHeaders(Map<String, String> map) {
        this.f45617e = map;
        return this;
    }

    @Override // sd.a
    @NonNull
    public d setMaxRetryCount(int i10) {
        this.f45614b = i10;
        return this;
    }

    @Override // sd.a
    @NonNull
    public d setReadTimeout(int i10) {
        this.f45613a = i10;
        return this;
    }

    @Override // sd.a
    @NonNull
    public d setUserAgent(String str) {
        this.f45616d = str;
        return this;
    }

    public void processRequest(String str, HttpURLConnection httpURLConnection) {
    }
}
