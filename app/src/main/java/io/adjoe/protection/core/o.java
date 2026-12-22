package io.adjoe.protection.core;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes6.dex */
final class o {
    public static void a(k kVar, HttpURLConnection httpURLConnection) throws IOException {
        if (TextUtils.isEmpty(kVar.f27465c)) {
            return;
        }
        DataOutputStream dataOutputStream = null;
        try {
            httpURLConnection.setDoOutput(true);
            dataOutputStream = "gzip".equals(kVar.f27466d.get("content-encoding")) ? new DataOutputStream(new GZIPOutputStream(httpURLConnection.getOutputStream())) : new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.writeBytes(kVar.f27465c);
            dataOutputStream.flush();
            a(dataOutputStream);
        } catch (Throwable th2) {
            a(dataOutputStream);
            throw th2;
        }
    }

    public static void b(@NonNull k kVar, HttpURLConnection httpURLConnection) {
        for (Map.Entry<String, String> entry : kVar.f27466d.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public static String a(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return "";
        }
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb2 = new StringBuilder();
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        sb2.append(line);
                    } else {
                        String string = sb2.toString();
                        a(bufferedReader2);
                        a((Closeable) inputStream);
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    a(bufferedReader);
                    a((Closeable) inputStream);
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }
}
