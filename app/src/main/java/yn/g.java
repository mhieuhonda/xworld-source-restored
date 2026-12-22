package yn;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.core.app.v;
import com.google.gson.JsonObject;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f48036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48038c;

    public g(WebView webView, String str, String str2) {
        this.f48036a = new WeakReference(webView);
        this.f48038c = str;
        this.f48037b = str2;
    }

    public static boolean a(String str, String str2) {
        URL url;
        URL url2 = null;
        try {
            url = new URL(str);
        } catch (MalformedURLException unused) {
            url = null;
        }
        try {
            url2 = new URL(str2);
        } catch (MalformedURLException unused2) {
        }
        if (url == null || url2 == null || !TextUtils.equals(url.getHost(), url2.getHost())) {
            return true;
        }
        String path = url.getPath();
        String path2 = url2.getPath();
        if (TextUtils.equals(path, path2)) {
            return false;
        }
        return true ^ b(path, path2);
    }

    public static boolean b(String str, String str2) {
        Log.e("JsCall", String.format("ur path changed, url: %s , current: %s", str, str2));
        if (str.contains("/en-US")) {
            str = str.replace("/en-US", "");
        }
        if (str2.contains("/en-US")) {
            str2 = str2.replace("/en-US", "");
        }
        return TextUtils.equals(str, str2);
    }

    @Override // yn.a
    public void callback(f fVar) {
        if (TextUtils.isEmpty(this.f48037b)) {
            Log.e("JsCall", "callback is empty.");
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("ret", Integer.valueOf(fVar.getRet()));
        jsonObject.addProperty(v.CATEGORY_MESSAGE, fVar.getMsg());
        jsonObject.add("params", fVar.getParams());
        String str = String.format(Locale.ENGLISH, "javascript:%s('%s')", this.f48037b, jsonObject.toString());
        WebView webView = (WebView) this.f48036a.get();
        if (webView == null) {
            Log.e("JsCall", "webView is null.");
            return;
        }
        String url = webView.getUrl();
        if (a(this.f48038c, url)) {
            Log.e("JsCall", String.format("ur changed, url: %s , current: %s", this.f48038c, url));
        } else {
            JSHookAop.loadUrl(webView, str);
            webView.loadUrl(str);
        }
    }

    @Override // yn.a
    public void destroy() {
        this.f48036a.clear();
    }
}
