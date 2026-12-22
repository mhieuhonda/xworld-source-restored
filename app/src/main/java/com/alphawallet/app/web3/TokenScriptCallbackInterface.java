package com.alphawallet.app.web3;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.alphawallet.token.entity.EthereumMessage;
import com.alphawallet.token.entity.SignMessageType;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class TokenScriptCallbackInterface {

    @NonNull
    private final OnSetValuesListener onSetValuesListener;

    @NonNull
    private final OnSignPersonalMessageListener onSignPersonalMessageListener;
    private final WebView webView;

    public TokenScriptCallbackInterface(WebView webView, @NonNull OnSignPersonalMessageListener onSignPersonalMessageListener, @NonNull OnSetValuesListener onSetValuesListener) {
        this.webView = webView;
        this.onSignPersonalMessageListener = onSignPersonalMessageListener;
        this.onSetValuesListener = onSetValuesListener;
    }

    private String getUrl() {
        WebView webView = this.webView;
        return webView == null ? "" : webView.getUrl();
    }

    @JavascriptInterface
    public void setValues(String str) {
        Map<String, String> map;
        try {
            map = (Map) new Gson().fromJson(str, new TypeToken<HashMap<String, String>>() { // from class: com.alphawallet.app.web3.TokenScriptCallbackInterface.1
            }.getType());
        } catch (Exception unused) {
            map = new HashMap<>();
        }
        this.onSetValuesListener.setValues(map);
    }

    @JavascriptInterface
    public void signPersonalMessage(final int i10, final String str) {
        this.webView.post(new Runnable() { // from class: com.alphawallet.app.web3.i
            @Override // java.lang.Runnable
            public final void run() {
                TokenScriptCallbackInterface tokenScriptCallbackInterface = this.f17659a;
                tokenScriptCallbackInterface.onSignPersonalMessageListener.onSignPersonalMessage(new EthereumMessage(str, tokenScriptCallbackInterface.getUrl(), i10, SignMessageType.SIGN_PERSONAL_MESSAGE));
            }
        });
    }
}
