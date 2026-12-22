package com.alphawallet.app.web3;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ValueCallbackJSInterface {

    @NonNull
    private final OnSetValuesListener onSetValuesListener;
    private final WebView webView;

    public ValueCallbackJSInterface(WebView webView, @NonNull OnSetValuesListener onSetValuesListener) {
        this.webView = webView;
        this.onSetValuesListener = onSetValuesListener;
    }

    @JavascriptInterface
    public void setValues(String str) {
        Map<String, String> map;
        try {
            map = (Map) new Gson().fromJson(str, new TypeToken<HashMap<String, String>>() { // from class: com.alphawallet.app.web3.ValueCallbackJSInterface.1
            }.getType());
        } catch (Exception unused) {
            map = new HashMap<>();
        }
        this.onSetValuesListener.setValues(map);
    }
}
