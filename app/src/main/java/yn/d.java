package yn;

import android.app.Activity;
import android.webkit.WebView;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.jna.Callback;
import pro.xworld.app.webview.jsbridge.JSBridgeParseException;

/* JADX INFO: loaded from: classes8.dex */
public class d implements b {
    @Override // yn.b
    public e parse(Activity activity, WebView webView, String str, String str2) throws JSBridgeParseException {
        try {
            JsonObject asJsonObject = new JsonParser().parse(str2).getAsJsonObject();
            return new e(activity, webView, str, asJsonObject.get("method").getAsString(), asJsonObject.has(Callback.METHOD_NAME) ? asJsonObject.get(Callback.METHOD_NAME).getAsString() : null, asJsonObject.get("params").getAsJsonObject());
        } catch (Exception unused) {
            throw new JSBridgeParseException();
        }
    }
}
