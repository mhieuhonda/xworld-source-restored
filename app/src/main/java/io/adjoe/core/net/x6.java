package io.adjoe.core.net;

import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes6.dex */
public abstract class x6 {
    public static void a(w5 w5Var, HttpsURLConnection httpsURLConnection) {
        if (TextUtils.isEmpty(w5Var.f26663c)) {
            return;
        }
        DataOutputStream dataOutputStream = null;
        try {
            httpsURLConnection.setDoOutput(true);
            dataOutputStream = "gzip".equals(w5Var.f26664d.get("content-encoding")) ? new DataOutputStream(new GZIPOutputStream(httpsURLConnection.getOutputStream())) : new DataOutputStream(httpsURLConnection.getOutputStream());
            dataOutputStream.writeBytes(w5Var.f26663c);
            dataOutputStream.flush();
            a(dataOutputStream);
        } catch (Throwable th2) {
            a(dataOutputStream);
            throw th2;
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
        } catch (IOException e10) {
            Log.e("AdjoeNetwork", "Unable to close the stream", e10);
        }
    }
}
