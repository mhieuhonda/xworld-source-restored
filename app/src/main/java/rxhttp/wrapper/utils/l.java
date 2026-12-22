package rxhttp.wrapper.utils;

import com.google.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.Charsets;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import pro.xworld.app.net.bean.rich.RichContent;
import rxhttp.wrapper.exception.ProxyException;

/* JADX INFO: loaded from: classes8.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f45375a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f45376b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f45377c = -1;

    public static boolean a(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || str.equalsIgnoreCase(org.apache.http.protocol.e.IDENTITY_CODING) || str.equalsIgnoreCase("gzip")) ? false : true;
    }

    public static String b(List list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                sb2.append("; ");
            }
            Cookie cookie = (Cookie) list.get(i10);
            sb2.append(cookie.name());
            sb2.append('=');
            sb2.append(cookie.value());
        }
        return sb2.toString();
    }

    public static String c(String str, int i10) {
        if (i10 < 0) {
            return str;
        }
        try {
            JSONTokener jSONTokener = new JSONTokener(str);
            if (str.startsWith("[")) {
                JSONArray jSONArray = new JSONArray(jSONTokener);
                if (!jSONTokener.more()) {
                    return new JSONStringer(i10).write(jSONArray).toString();
                }
            } else {
                if (!str.startsWith("{")) {
                    return str;
                }
                JSONObject jSONObject = new JSONObject(jSONTokener);
                if (!jSONTokener.more()) {
                    return new JSONStringer(i10).write(jSONObject).toString();
                }
            }
            return str;
        } catch (Throwable unused) {
            return str;
        }
    }

    public static Charset d(RequestBody requestBody) {
        MediaType contentType = requestBody.getContentType();
        return contentType != null ? contentType.charset(Charsets.UTF_8) : Charsets.UTF_8;
    }

    public static Charset e(ResponseBody responseBody) {
        MediaType mediaTypeContentType = responseBody.contentType();
        return mediaTypeContentType != null ? mediaTypeContentType.charset(Charsets.UTF_8) : Charsets.UTF_8;
    }

    public static String f(HttpUrl httpUrl) {
        String strHost;
        if (httpUrl.host().contains(":")) {
            strHost = "[" + httpUrl.host() + "]";
        } else {
            strHost = httpUrl.host();
        }
        return strHost + ":" + httpUrl.port();
    }

    public static boolean g(fe.d dVar) {
        try {
            fe.d dVar2 = new fe.d();
            dVar.copyTo(dVar2, 0L, dVar.size() < 64 ? dVar.size() : 64L);
            for (int i10 = 0; i10 < 16; i10++) {
                if (dVar2.exhausted()) {
                    return true;
                }
                int utf8CodePoint = dVar2.readUtf8CodePoint();
                if (Character.isISOControl(utf8CodePoint) && !Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static String h(MultipartBody multipartBody) {
        long jContentLength;
        byte[] bArr = {58, 32};
        byte[] bArr2 = {Ascii.CR, 10};
        byte[] bArr3 = {45, 45};
        fe.d dVar = new fe.d();
        for (MultipartBody.Part part : multipartBody.parts()) {
            Headers headers = part.headers();
            RequestBody requestBodyBody = part.body();
            dVar.write(bArr3).writeUtf8(multipartBody.boundary()).write(bArr2);
            if (headers != null) {
                int size = headers.size();
                for (int i10 = 0; i10 < size; i10++) {
                    dVar.writeUtf8(headers.name(i10)).write(bArr).writeUtf8(headers.value(i10)).write(bArr2);
                }
            }
            MediaType contentType = requestBodyBody.getContentType();
            if (contentType != null) {
                dVar.writeUtf8("Content-Type: ").writeUtf8(contentType.toString()).write(bArr2);
            }
            try {
                jContentLength = requestBodyBody.contentLength();
            } catch (IOException e10) {
                e10.printStackTrace();
                jContentLength = -1;
            }
            dVar.writeUtf8("Content-Length: ").writeDecimalLong(jContentLength).write(bArr2);
            if (requestBodyBody instanceof MultipartBody) {
                dVar.write(bArr2).writeUtf8(h((MultipartBody) requestBodyBody));
            } else if (requestBodyBody instanceof ko.d) {
                dVar.writeUtf8("(binary " + jContentLength + "-byte file body omitted)");
            } else if (requestBodyBody instanceof ko.i) {
                dVar.writeUtf8("(binary " + jContentLength + "-byte uri body omitted)");
            } else if (n() && requestBodyBody.isDuplex()) {
                dVar.writeUtf8("(binary " + jContentLength + "-byte duplex body omitted)");
            } else if (n() && requestBodyBody.isOneShot()) {
                dVar.writeUtf8("(binary " + jContentLength + "-byte one-shot body omitted)");
            } else if (jContentLength > 1024) {
                dVar.writeUtf8("(binary " + jContentLength + "-byte body omitted)");
            } else {
                try {
                    requestBodyBody.writeTo(dVar);
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            if (jContentLength > 0) {
                dVar.write(bArr2);
            }
            dVar.write(bArr2);
        }
        dVar.write(bArr3).writeUtf8(multipartBody.boundary()).write(bArr3);
        return dVar.readString(d(multipartBody));
    }

    public static boolean i(ResponseBody responseBody) {
        MediaType mediaTypeContentType = responseBody.contentType();
        if (mediaTypeContentType != null) {
            String strType = mediaTypeContentType.type();
            String strSubtype = mediaTypeContentType.subtype();
            if (strType.equalsIgnoreCase("text") || strSubtype.equalsIgnoreCase("json") || strSubtype.equalsIgnoreCase("xml")) {
                return true;
            }
            if (strType.equalsIgnoreCase(RichContent.RICH_TYPE_IMAGE) || strType.equalsIgnoreCase("audio") || strType.equalsIgnoreCase("video") || strSubtype.equalsIgnoreCase("zip")) {
                return false;
            }
        }
        return (mediaTypeContentType == null || mediaTypeContentType.charset() == null || responseBody.contentLength() >= 1048576) ? false : true;
    }

    public static boolean isDebug() {
        return f45375a;
    }

    public static boolean isSegmentPrint() {
        return f45376b;
    }

    public static boolean j(Response response) {
        return o() ? HttpHeaders.promisesBody(response) : HttpHeaders.hasBody(response);
    }

    public static String k(Headers headers) {
        StringBuilder sb2 = new StringBuilder();
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(headers.name(i10));
            sb2.append(": ");
            sb2.append(headers.value(i10));
            sb2.append(he.f.LINE_SEPARATOR_UNIX);
        }
        return sb2.toString();
    }

    public static String l(RequestBody requestBody) throws IOException {
        long jContentLength;
        if (requestBody instanceof no.a) {
            requestBody = ((no.a) requestBody).getRequestBody();
        }
        if (requestBody instanceof MultipartBody) {
            return h((MultipartBody) requestBody);
        }
        try {
            jContentLength = requestBody.contentLength();
        } catch (IOException e10) {
            e10.printStackTrace();
            jContentLength = -1;
        }
        if (requestBody instanceof ko.d) {
            return "(binary " + jContentLength + "-byte file body omitted)";
        }
        if (requestBody instanceof ko.i) {
            return "(binary " + jContentLength + "-byte uri body omitted)";
        }
        if (n() && requestBody.isDuplex()) {
            return "(binary " + jContentLength + "-byte duplex body omitted)";
        }
        if (n() && requestBody.isOneShot()) {
            return "(binary " + jContentLength + "-byte one-shot body omitted)";
        }
        fe.d dVar = new fe.d();
        requestBody.writeTo(dVar);
        if (g(dVar)) {
            return dVar.readString(d(requestBody));
        }
        return "(binary " + requestBody.contentLength() + "-byte body omitted)";
    }

    public static void log(String str, Throwable th2) {
        if (f45375a) {
            rxhttp.b.get().loge("RxHttp", str, th2);
        }
    }

    public static void logRxJavaError(Throwable th2) {
        if (f45375a) {
            String name = th2.getClass().getName();
            if (name.equals("io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException") || name.equals("io.reactivex.exceptions.OnErrorNotImplementedException")) {
                return;
            }
            rxhttp.b.get().loge("RxHttp-RxJava", th2);
        }
    }

    public static String m(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        boolean zNeedDecodeResult = fo.d.needDecodeResult(response);
        fe.f fVarSource = responseBodyBody.source();
        fVarSource.request(LongCompanionObject.MAX_VALUE);
        fe.d dVarBuffer = fVarSource.buffer();
        if (g(dVarBuffer)) {
            String string = dVarBuffer.m4842clone().readString(e(responseBodyBody));
            return zNeedDecodeResult ? rxhttp.c.onResultDecoder(string) : string;
        }
        return "(binary " + dVarBuffer.size() + "-byte body omitted)";
    }

    public static boolean n() {
        return fo.d.okHttpVersionCompare("3.14.0") >= 0;
    }

    public static boolean o() {
        return fo.d.okHttpVersionCompare("4.0.0") >= 0;
    }

    public static void setDebug(boolean z10, boolean z11, int i10) {
        f45375a = z10;
        f45376b = z11;
        f45377c = i10;
    }

    public static void log(Throwable th2) {
        if (f45375a) {
            rxhttp.b.get().loge("RxHttp", th2);
        }
    }

    public static void log(String str) {
        if (isDebug()) {
            rxhttp.b.get().loge("RxHttp", str);
        }
    }

    public static void log(@NotNull Request request, CookieJar cookieJar) {
        if (f45375a) {
            try {
                Request.Builder builderNewBuilder = request.newBuilder();
                StringBuilder sb2 = new StringBuilder("<------ ");
                sb2.append("rxhttp/3.3.3");
                sb2.append(" ");
                sb2.append(fo.d.getOkHttpUserAgent());
                sb2.append(" request start ------>\n");
                sb2.append(request.method());
                sb2.append(" ");
                sb2.append(request.url());
                RequestBody requestBodyBody = request.body();
                if (requestBodyBody != null) {
                    MediaType contentType = requestBodyBody.getContentType();
                    if (contentType != null) {
                        builderNewBuilder.header("Content-Type", contentType.toString());
                    }
                    long jContentLength = requestBodyBody.contentLength();
                    if (jContentLength == -1) {
                        builderNewBuilder.header("Transfer-Encoding", org.apache.http.protocol.e.CHUNK_CODING);
                        builderNewBuilder.removeHeader("Content-Length");
                    } else {
                        builderNewBuilder.header("Content-Length", String.valueOf(jContentLength));
                        builderNewBuilder.removeHeader("Transfer-Encoding");
                    }
                }
                if (request.header("Host") == null) {
                    builderNewBuilder.header("Host", f(request.url()));
                }
                if (request.header("Connection") == null) {
                    builderNewBuilder.header("Connection", "Keep-Alive");
                }
                if (request.header(com.google.common.net.HttpHeaders.ACCEPT_ENCODING) == null && request.header(com.google.common.net.HttpHeaders.RANGE) == null) {
                    builderNewBuilder.header(com.google.common.net.HttpHeaders.ACCEPT_ENCODING, "gzip");
                }
                List<Cookie> listLoadForRequest = cookieJar.loadForRequest(request.url());
                if (!listLoadForRequest.isEmpty()) {
                    builderNewBuilder.header(com.google.common.net.HttpHeaders.COOKIE, b(listLoadForRequest));
                }
                if (request.header("User-Agent") == null) {
                    builderNewBuilder.header("User-Agent", fo.d.getOkHttpUserAgent());
                }
                sb2.append(he.f.LINE_SEPARATOR_UNIX);
                sb2.append(k(builderNewBuilder.build().headers()));
                if (requestBodyBody != null) {
                    sb2.append(he.f.LINE_SEPARATOR_UNIX);
                    if (a(request.headers())) {
                        sb2.append("(binary ");
                        sb2.append(requestBodyBody.contentLength());
                        sb2.append("-byte encoded body omitted)");
                    } else {
                        sb2.append(c(l(requestBodyBody), f45377c));
                    }
                }
                rxhttp.b.get().logd("RxHttp", sb2.toString());
            } catch (Throwable th2) {
                rxhttp.b.get().loge("RxHttp", new ProxyException("Request start log printing failed", th2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d9 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:5:0x000d, B:9:0x0024, B:12:0x0030, B:21:0x0080, B:23:0x00d9, B:25:0x00ee, B:16:0x004d, B:18:0x0053, B:19:0x006c), top: B:29:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void log(@org.jetbrains.annotations.NotNull okhttp3.Response r13, @org.jetbrains.annotations.NotNull rxhttp.wrapper.utils.k r14) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.wrapper.utils.l.log(okhttp3.Response, rxhttp.wrapper.utils.k):void");
    }
}
