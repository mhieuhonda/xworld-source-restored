package io.adjoe.protection.core;

import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    public class a implements f<r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f27458a;

        public a(g gVar) {
            this.f27458a = gVar;
        }

        @Override // io.adjoe.protection.core.f
        public final void a(r rVar) {
            r rVar2 = rVar;
            g gVar = this.f27458a;
            if (gVar != null) {
                gVar.a(rVar2);
            }
        }

        @Override // io.adjoe.protection.core.f
        public final void onFailure(Exception exc) {
            g gVar = this.f27458a;
            if (gVar != null) {
                gVar.onError(exc);
            }
        }
    }

    public static void a(final k kVar, g gVar) {
        try {
            b.a().a(new Callable() { // from class: io.adjoe.protection.core.b0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return d.b(kVar);
                }
            }, new a(gVar));
        } catch (Exception e10) {
            gVar.onError(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.adjoe.protection.core.r b(io.adjoe.protection.core.k r6) throws java.lang.Exception {
        /*
            r0 = 0
            java.net.URLConnection r1 = a(r6)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            boolean r2 = r1 instanceof javax.net.ssl.HttpsURLConnection     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            if (r2 == 0) goto L4e
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.lang.String r2 = r6.f27463a     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r1.setRequestMethod(r2)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            io.adjoe.protection.core.o.b(r6, r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            io.adjoe.protection.core.o.a(r6, r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r1.connect()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            int r6 = r1.getResponseCode()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2 = 200(0xc8, float:2.8E-43)
            if (r6 < r2) goto L34
            r2 = 300(0x12c, float:4.2E-43)
            if (r6 >= r2) goto L34
            io.adjoe.protection.core.r r2 = new io.adjoe.protection.core.r     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r3 = a(r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2.<init>(r6, r3, r0)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            goto L64
        L2f:
            r6 = move-exception
            r0 = r1
            goto L68
        L32:
            r6 = move-exception
            goto L56
        L34:
            io.adjoe.protection.core.r r2 = new io.adjoe.protection.core.r     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            io.adjoe.protection.core.l r3 = new io.adjoe.protection.core.l     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r4 = "Http Error"
            java.io.InputStream r5 = r1.getErrorStream()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            java.lang.String r5 = io.adjoe.protection.core.o.a(r5)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r3.<init>(r4, r5, r6)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r2.<init>(r6, r0, r3)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            goto L64
        L49:
            r6 = move-exception
            goto L68
        L4b:
            r6 = move-exception
            r1 = r0
            goto L56
        L4e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            java.lang.String r1 = "Only Https connection allowed or set allowHttp in the HttpRequest"
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            throw r6     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
        L56:
            io.adjoe.protection.core.r r2 = new io.adjoe.protection.core.r     // Catch: java.lang.Throwable -> L2f
            io.adjoe.protection.core.l r3 = new io.adjoe.protection.core.l     // Catch: java.lang.Throwable -> L2f
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L2f
            r6 = 702(0x2be, float:9.84E-43)
            r2.<init>(r6, r0, r3)     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L67
        L64:
            r1.disconnect()
        L67:
            return r2
        L68:
            if (r0 == 0) goto L6d
            r0.disconnect()
        L6d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.protection.core.d.b(io.adjoe.protection.core.k):io.adjoe.protection.core.r");
    }

    private static String a(HttpURLConnection httpURLConnection) throws IOException {
        if ("gzip".equals(httpURLConnection.getContentEncoding())) {
            return o.a((InputStream) new GZIPInputStream(httpURLConnection.getInputStream()));
        }
        return o.a(httpURLConnection.getInputStream());
    }

    private static URLConnection a(k kVar) throws l, IOException {
        if (kVar.f27464b.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(kVar.f27464b);
            Map<String, String> map = kVar.f27467e;
            if (map != null && !map.isEmpty()) {
                int i10 = 0;
                for (Map.Entry<String, String> entry : kVar.f27467e.entrySet()) {
                    if (i10 == 0) {
                        try {
                            sb2.append("?");
                        } catch (UnsupportedEncodingException unused) {
                        }
                    } else {
                        sb2.append("&");
                    }
                    sb2.append(String.format("%s=%s", entry.getKey(), URLEncoder.encode(entry.getValue(), "UTF-8")));
                    i10++;
                }
            }
            URLConnection uRLConnectionOpenConnection = new URL(sb2.toString()).openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(kVar.f27469g);
            uRLConnectionOpenConnection.setReadTimeout(kVar.f27468f);
            uRLConnectionOpenConnection.setDoInput(true);
            uRLConnectionOpenConnection.setUseCaches(true);
            return uRLConnectionOpenConnection;
        }
        throw new l("There is no HOST for the provided url: " + kVar.f27464b, 700);
    }
}
