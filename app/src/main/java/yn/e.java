package yn;

import android.app.Activity;
import android.webkit.WebView;
import com.google.gson.JsonObject;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f48027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f48028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JsonObject f48031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f48032f;

    public e(Activity activity, WebView webView, String str, String str2, String str3, JsonObject jsonObject) {
        this.f48027a = activity;
        this.f48028b = webView;
        this.f48029c = str;
        this.f48030d = str2;
        this.f48031e = jsonObject;
        this.f48032f = new g(webView, str, str3);
    }

    public Activity getActivity() {
        return this.f48027a;
    }

    public g getJsCall() {
        return this.f48032f;
    }

    public String getMethodName() {
        return this.f48030d;
    }

    public JsonObject getParams() {
        return this.f48031e;
    }

    public String getUrl() {
        return this.f48029c;
    }

    public WebView getWebView() {
        return this.f48028b;
    }

    public String toString() {
        return "JSRequestData{activity=" + this.f48027a + ", webView=" + this.f48028b + ", url='" + this.f48029c + "', methodName='" + this.f48030d + "', params=" + this.f48031e + ", jsCall=" + this.f48032f + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
