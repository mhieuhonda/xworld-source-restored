package pro.xworld.app.webview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import java.lang.ref.WeakReference;
import pro.xworld.app.utils.j2;
import pro.xworld.app.utils.m0;

/* JADX INFO: loaded from: classes8.dex */
public class p extends WebViewClient {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f43058h = "p";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f43059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f43060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f43062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f43063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f43064f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f43065g = false;

    public interface a {
        void onClose();
    }

    public p(Context context, a aVar) {
        this.f43059a = new WeakReference(context);
        this.f43060b = aVar;
    }

    public final boolean a(Context context, WebView webView, String str) {
        if (b(context, webView, str)) {
            return true;
        }
        if (URLUtil.isNetworkUrl(str)) {
            return false;
        }
        if (c(context, webView, str)) {
            return true;
        }
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return true;
        } catch (Exception e10) {
            Log.e("AppWebViewClient", "aycisowxd", e10);
            return false;
        }
    }

    public final boolean b(Context context, WebView webView, String str) {
        return pro.xworld.app.utils.f.openRoutePage(context, str, "inner_web", false);
    }

    public final boolean c(Context context, WebView webView, String str) {
        Intent uri;
        String stringExtra;
        if (!str.startsWith("intent://")) {
            return false;
        }
        try {
            uri = Intent.parseUri(str, 1);
            stringExtra = uri.getStringExtra("browser_fallback_url");
            uri.addCategory("android.intent.category.BROWSABLE");
            uri.setComponent(null);
            uri.setSelector(null);
        } catch (Exception e10) {
            Log.e(f43058h, "Can't resolve intent://", e10);
        }
        if (context.getPackageManager().queryIntentActivities(uri, 0).size() > 0) {
            if (context instanceof Activity) {
                ((Activity) context).startActivityIfNeeded(uri, -1);
            } else {
                context.startActivity(uri);
            }
            return true;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            if (URLUtil.isNetworkUrl(stringExtra)) {
                JSHookAop.loadUrl(webView, stringExtra);
                webView.loadUrl(stringExtra);
            } else {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(stringExtra));
                if (context instanceof Activity) {
                    ((Activity) context).startActivityIfNeeded(intent, -1);
                } else {
                    context.startActivity(intent);
                }
            }
            return true;
        }
        return false;
    }

    public void destroy() {
        this.f43059a.clear();
        this.f43060b = null;
    }

    public void enableOfflineHtml() {
        this.f43064f = true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        Log.i(f43058h, "onPageStarted:" + str);
        this.f43063e = str;
    }

    public void setIgnoreHtmlPath() {
        this.f43065g = true;
    }

    public void setStartUrl(String str) {
        if (this.f43061c == null) {
            this.f43061c = j2.urlWithoutParams(str);
            this.f43062d = zn.a.getInstance().getWebLevel(this.f43061c);
            this.f43063e = str;
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebResourceResponse webResourceResponseInterceptRequest;
        if (((Context) this.f43059a.get()) == null) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        String h5Url1 = m0.Companion.getInstance().getH5Url1();
        String str = this.f43063e;
        return (((str == null || !str.startsWith(h5Url1)) && !webResourceRequest.getUrl().toString().startsWith(h5Url1)) || (webResourceResponseInterceptRequest = pro.xworld.app.webview.cacheload.g.getInstance().interceptRequest(webResourceRequest)) == null) ? super.shouldInterceptRequest(webView, webResourceRequest) : webResourceResponseInterceptRequest;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Context context = (Context) this.f43059a.get();
        if (context == null) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        String url = webView.getUrl();
        long webLevel = zn.a.getInstance().getWebLevel(url);
        boolean zHasVisitPermission = zn.a.getInstance().hasVisitPermission(webLevel, str);
        String.format("%s, loading: %s, webLevel: %s, permission: %s", url, str, Long.valueOf(webLevel), Boolean.valueOf(zHasVisitPermission));
        if (zHasVisitPermission) {
            return a(context, webView, str);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponseInterceptRequest;
        if (((Context) this.f43059a.get()) == null) {
            return super.shouldInterceptRequest(webView, str);
        }
        String str2 = this.f43063e;
        return (((str2 == null || !str2.startsWith("https://web.xworld.pro")) && !str.startsWith("https://web.xworld.pro")) || (webResourceResponseInterceptRequest = pro.xworld.app.webview.cacheload.g.getInstance().interceptRequest(str)) == null) ? super.shouldInterceptRequest(webView, str) : webResourceResponseInterceptRequest;
    }
}
