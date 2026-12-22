package f7;

import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes3.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpURLConnection f24677a;

    public a(@NonNull HttpURLConnection httpURLConnection) {
        this.f24677a = httpURLConnection;
    }

    public final String a(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }

    @Override // f7.c
    @NonNull
    public InputStream bodyByteStream() throws IOException {
        return this.f24677a.getInputStream();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f24677a.disconnect();
    }

    @Override // f7.c
    public String contentType() {
        return this.f24677a.getContentType();
    }

    @Override // f7.c
    public String error() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f24677a.getURL() + ". Failed with " + this.f24677a.getResponseCode() + he.f.LINE_SEPARATOR_UNIX + a(this.f24677a);
        } catch (IOException e10) {
            com.airbnb.lottie.utils.g.warning("get error failed ", e10);
            return e10.getMessage();
        }
    }

    @Override // f7.c
    public boolean isSuccessful() {
        try {
            return this.f24677a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }
}
