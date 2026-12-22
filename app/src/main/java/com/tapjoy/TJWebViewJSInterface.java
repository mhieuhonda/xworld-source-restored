package com.tapjoy;

import android.annotation.TargetApi;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.w1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TJWebViewJSInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue<String> f22182a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WebView f22183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJWebViewJSInterfaceListener f22184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22185d;

    @TargetApi(19)
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WebView f22186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f22187b;

        public a(TJWebViewJSInterface tJWebViewJSInterface, WebView webView, String str) {
            this.f22186a = webView;
            this.f22187b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f22186a != null) {
                if (!this.f22187b.startsWith("javascript:")) {
                    try {
                        WebView webView = this.f22186a;
                        String str = this.f22187b;
                        JSHookAop.loadUrl(webView, str);
                        webView.loadUrl(str);
                        return;
                    } catch (Exception e10) {
                        TapjoyErrorMessage.ErrorType errorType = TapjoyErrorMessage.ErrorType.INTERNAL_ERROR;
                        StringBuilder sbA = w1.a("Exception in loadUrl. Device not supported. ");
                        sbA.append(e10.toString());
                        TapjoyLog.e("TJWebViewJSInterface", new TapjoyErrorMessage(errorType, sbA.toString()));
                        return;
                    }
                }
                try {
                    String strReplaceFirst = this.f22187b.replaceFirst("javascript:", "");
                    this.f22187b = strReplaceFirst;
                    WebView webView2 = this.f22186a;
                    if (webView2 == null) {
                        return;
                    }
                    webView2.evaluateJavascript(strReplaceFirst, null);
                } catch (Exception e11) {
                    TapjoyErrorMessage.ErrorType errorType2 = TapjoyErrorMessage.ErrorType.INTERNAL_ERROR;
                    StringBuilder sbA2 = w1.a("Exception in evaluateJavascript. Device not supported. ");
                    sbA2.append(e11.toString());
                    TapjoyLog.e("TJWebViewJSInterface", new TapjoyErrorMessage(errorType2, sbA2.toString()));
                }
            }
        }
    }

    public TJWebViewJSInterface(WebView webView, TJWebViewJSInterfaceListener tJWebViewJSInterfaceListener) {
        this.f22183b = webView;
        this.f22184c = tJWebViewJSInterfaceListener;
    }

    public void callback(ArrayList<?> arrayList, String str, String str2) {
        try {
            callbackToJavaScript(new JSONArray((Collection) arrayList), str, str2);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void callbackToJavaScript(Object obj, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TJAdUnitConstants.String.ARGUMENTS, obj);
            if (str != null && str.length() > 0) {
                jSONObject.put("method", str);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (str2 != null && str2.length() > 0) {
                jSONObject2.put(TJAdUnitConstants.String.CALLBACK_ID, str2);
            }
            jSONObject2.put("data", jSONObject);
            String str3 = "javascript:if(window.AndroidWebViewJavascriptBridge) AndroidWebViewJavascriptBridge._handleMessageFromAndroid('" + jSONObject2 + "');";
            if (!this.f22185d) {
                this.f22182a.add(str3);
                return;
            }
            WebView webView = this.f22183b;
            if (webView != null) {
                TapjoyUtil.runOnMainThread(new a(this, webView, str3));
            } else {
                TapjoyLog.w("TJWebViewJSInterface", "No available webview to execute js");
            }
        } catch (Exception e10) {
            StringBuilder sbA = w1.a("Exception in callback to JS: ");
            sbA.append(e10.toString());
            TapjoyLog.e("TJWebViewJSInterface", sbA.toString());
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public void dispatchMethod(String str) {
        TapjoyLog.d("TJWebViewJSInterface", "dispatchMethod params: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getJSONObject("data").getString("method");
            TapjoyLog.d("TJWebViewJSInterface", "method: " + string);
            TJWebViewJSInterfaceListener tJWebViewJSInterfaceListener = this.f22184c;
            if (tJWebViewJSInterfaceListener == null || this.f22183b == null) {
                return;
            }
            tJWebViewJSInterfaceListener.onDispatchMethod(string, jSONObject);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void flushMessageQueue() {
        if (this.f22185d) {
            return;
        }
        while (true) {
            String strPoll = this.f22182a.poll();
            if (strPoll == null) {
                this.f22185d = true;
                return;
            } else {
                WebView webView = this.f22183b;
                if (webView != null) {
                    TapjoyUtil.runOnMainThread(new a(this, webView, strPoll));
                }
            }
        }
    }

    public void callback(Map<?, ?> map, String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject(map));
            callbackToJavaScript(jSONArray, str, str2);
        } catch (Exception e10) {
            StringBuilder sbA = w1.a("Exception in callback to JS: ");
            sbA.append(e10.toString());
            TapjoyLog.e("TJWebViewJSInterface", sbA.toString());
            e10.printStackTrace();
        }
    }
}
