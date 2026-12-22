package pro.xworld.app.webview.cacheload;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.common.net.HttpHeaders;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes8.dex */
public class h implements i {
    public static final String KEY_CACHE = "WebResourceInterceptor-Key-Cache";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f43028a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f43030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f43031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f43032e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f43033f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f43034g = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExtensionCacheConfig f43029b = new ExtensionCacheConfig();

    public h(Context context) {
        this.f43028a = context;
        c();
        d();
    }

    public final Map a() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.f43032e)) {
            map.put(HttpHeaders.ORIGIN, this.f43032e);
        }
        if (!TextUtils.isEmpty(this.f43033f)) {
            map.put(HttpHeaders.REFERER, this.f43033f);
        }
        if (!TextUtils.isEmpty(this.f43034g)) {
            try {
                map.put("User-Agent", URLEncoder.encode(this.f43034g, "UTF-8"));
                return map;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return map;
    }

    public final boolean b(String str) {
        if (this.f43029b == null || TextUtils.isEmpty(str) || !str.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
            return false;
        }
        String fileExtensionFromUrl = xn.b.getFileExtensionFromUrl(str);
        if (TextUtils.isEmpty(fileExtensionFromUrl) || this.f43029b.isMedia(fileExtensionFromUrl)) {
            return false;
        }
        return this.f43029b.canCache(fileExtensionFromUrl);
    }

    public final void c() {
        this.f43030c = b.getInstance().init(this.f43028a).setDir("xworld_h5");
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void clearCache() {
        c cVar = this.f43031d;
        if (cVar != null) {
            cVar.clear();
        }
        b bVar = this.f43030c;
        if (bVar != null) {
            bVar.clear();
        }
    }

    public final void d() {
        this.f43031d = c.getInstance().init(this.f43028a, this.f43029b).setDir("XWorldCacheWeb").initHttpClient();
    }

    public final WebResourceResponse e(String str, Map map) {
        Response resByUrl;
        ResponseBody responseBodyBody;
        InputStream resByUrl2;
        if (!b(str)) {
            return null;
        }
        b bVar = this.f43030c;
        if (bVar != null && (resByUrl2 = bVar.getResByUrl(str)) != null) {
            String mimeTypeFromUrl = xn.b.getMimeTypeFromUrl(str);
            String.format("from assets: %s, mimeType: %s", str, mimeTypeFromUrl);
            return new WebResourceResponse(mimeTypeFromUrl, "utf-8", resByUrl2);
        }
        c cVar = this.f43031d;
        if (cVar == null || (resByUrl = cVar.getResByUrl(str, (Map<String, String>) map)) == null || (responseBodyBody = resByUrl.body()) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(xn.b.getMimeTypeFromUrl(str), "utf-8", responseBodyBody.byteStream());
        String strMessage = resByUrl.message();
        if (TextUtils.isEmpty(strMessage)) {
            strMessage = "OK";
        }
        try {
            webResourceResponse.setStatusCodeAndReasonPhrase(resByUrl.code(), strMessage);
            webResourceResponse.setResponseHeaders(xn.c.multimapToSingle(resByUrl.headers().toMultimap()));
            return webResourceResponse;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean f(String str) {
        return !URLUtil.isValidUrl(str);
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public WebResourceResponse interceptRequest(WebResourceRequest webResourceRequest) {
        return e(webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void loadUrl(WebView webView, String str) {
        if (f(str)) {
            return;
        }
        JSHookAop.loadUrl(webView, str);
        webView.loadUrl(str);
        String url = webView.getUrl();
        this.f43033f = url;
        this.f43032e = xn.c.getOriginUrl(url);
        this.f43034g = webView.getSettings().getUserAgentString();
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public WebResourceResponse interceptRequest(String str) {
        return e(str, a());
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void loadUrl(String str, String str2) {
        if (f(str)) {
            return;
        }
        this.f43033f = str;
        this.f43032e = xn.c.getOriginUrl(str);
        this.f43034g = str2;
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void loadUrl(String str, Map<String, String> map, String str2) {
        if (f(str)) {
            return;
        }
        this.f43033f = str;
        this.f43032e = xn.c.getOriginUrl(str);
        this.f43034g = str2;
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void loadUrl(WebView webView, String str, Map<String, String> map) {
        if (f(str)) {
            return;
        }
        JSHookAop.loadUrl(webView, str, map);
        webView.loadUrl(str, map);
        String url = webView.getUrl();
        this.f43033f = url;
        this.f43032e = xn.c.getOriginUrl(url);
        this.f43034g = webView.getSettings().getUserAgentString();
    }
}
