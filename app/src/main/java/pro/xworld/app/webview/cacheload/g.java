package pro.xworld.app.webview.cacheload;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class g implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile g f43026b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f43027a;

    public static g getInstance() {
        if (f43026b == null) {
            synchronized (g.class) {
                try {
                    if (f43026b == null) {
                        f43026b = new g();
                    }
                } finally {
                }
            }
        }
        return f43026b;
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void clearCache() {
        i iVar = this.f43027a;
        if (iVar == null) {
            return;
        }
        iVar.clearCache();
    }

    public void init(Context context) {
        this.f43027a = new h(context);
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public WebResourceResponse interceptRequest(WebResourceRequest webResourceRequest) {
        i iVar = this.f43027a;
        if (iVar == null) {
            return null;
        }
        return iVar.interceptRequest(webResourceRequest);
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void loadUrl(WebView webView, String str) {
        i iVar = this.f43027a;
        if (iVar == null) {
            return;
        }
        iVar.loadUrl(webView, str);
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public WebResourceResponse interceptRequest(String str) {
        i iVar = this.f43027a;
        if (iVar == null) {
            return null;
        }
        return iVar.interceptRequest(str);
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void loadUrl(String str, String str2) {
        i iVar = this.f43027a;
        if (iVar == null) {
            return;
        }
        iVar.loadUrl(str, str2);
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void loadUrl(String str, Map<String, String> map, String str2) {
        i iVar = this.f43027a;
        if (iVar == null) {
            return;
        }
        iVar.loadUrl(str, map, str2);
    }

    @Override // pro.xworld.app.webview.cacheload.i
    public void loadUrl(WebView webView, String str, Map<String, String> map) {
        i iVar = this.f43027a;
        if (iVar == null) {
            return;
        }
        iVar.loadUrl(webView, str, map);
    }
}
