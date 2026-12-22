package com.tapjoy;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import com.tapjoy.TJAdUnitConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TJOfferwallDiscoverView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TJWebView f22086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TJAdUnitJSBridge f22087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJOfferwallDiscoverListener f22088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TapjoyHttpURLResponse f22089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22091f;

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22092a;

        /* JADX INFO: renamed from: com.tapjoy.TJOfferwallDiscoverView$a$a, reason: collision with other inner class name */
        public class RunnableC0335a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ TapjoyHttpURLResponse f22094a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f22095b;

            public RunnableC0335a(TapjoyHttpURLResponse tapjoyHttpURLResponse, String str) {
                this.f22094a = tapjoyHttpURLResponse;
                this.f22095b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                int i10 = this.f22094a.statusCode;
                if (i10 != 200) {
                    TJOfferwallDiscoverListener tJOfferwallDiscoverListener = TJOfferwallDiscoverView.this.f22088c;
                    if (tJOfferwallDiscoverListener != null) {
                        tJOfferwallDiscoverListener.requestFailure(new TJError(i10, "Unknown Error"));
                    }
                    TJOfferwallDiscoverView.this.clearContent();
                    return;
                }
                TJOfferwallDiscoverListener tJOfferwallDiscoverListener2 = TJOfferwallDiscoverView.this.f22088c;
                if (tJOfferwallDiscoverListener2 != null) {
                    tJOfferwallDiscoverListener2.requestSuccess();
                }
                TJOfferwallDiscoverView tJOfferwallDiscoverView = TJOfferwallDiscoverView.this;
                TapjoyHttpURLResponse tapjoyHttpURLResponse = this.f22094a;
                tJOfferwallDiscoverView.f22089d = tapjoyHttpURLResponse;
                TJWebView tJWebView = tJOfferwallDiscoverView.f22086a;
                if (tJWebView == null) {
                    TapjoyLog.d("TJOfferwallDiscoverView", "Webview is null");
                    return;
                }
                String str = this.f22095b;
                String str2 = tapjoyHttpURLResponse.response;
                JSHookAop.loadDataWithBaseURL(tJWebView, str, str2, "text/html", "charset=UTF-8", null);
                tJWebView.loadDataWithBaseURL(str, str2, "text/html", "charset=UTF-8", null);
            }
        }

        public a(String str) {
            this.f22092a = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            String placementURL = TapjoyConnectCore.getPlacementURL();
            String str = placementURL + TapjoyConstants.TJC_PLACEMENT_SERVICE_PATH + "/" + TapjoyConnectCore.getAppID() + "/" + TapjoyConstants.TJC_PLACEMENT_CONTENT_PATH;
            TapjoyURLConnection tapjoyURLConnection = new TapjoyURLConnection();
            Map<String, String> genericURLParams = TapjoyConnectCore.getGenericURLParams();
            genericURLParams.putAll(TapjoyConnectCore.getTimeStampAndVerifierParams());
            TapjoyUtil.safePut(genericURLParams, "event_name", this.f22092a, true);
            TapjoyUtil.safePut(genericURLParams, TJAdUnitConstants.PARAM_PLACEMENT_PRELOAD, "true", true);
            TapjoyUtil.safePut(genericURLParams, "offerwall_discover", "true", true);
            TapjoyUtil.runOnMainThread(new RunnableC0335a(tapjoyURLConnection.getResponseFromURL(str, (Map<String, String>) null, (Map<String, String>) null, genericURLParams), placementURL));
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TJOfferwallDiscoverView.this.removeAllViews();
            TJWebView tJWebView = TJOfferwallDiscoverView.this.f22086a;
            if (tJWebView != null) {
                JSHookAop.loadUrl(tJWebView, "about:blank");
                tJWebView.loadUrl("about:blank");
                TJOfferwallDiscoverView.this.f22086a.destroy();
                TJOfferwallDiscoverView.this.f22087b.destroy();
                TJOfferwallDiscoverView tJOfferwallDiscoverView = TJOfferwallDiscoverView.this;
                tJOfferwallDiscoverView.f22086a = null;
                tJOfferwallDiscoverView.f22087b = null;
            }
            TJOfferwallDiscoverView.this.f22090e = false;
            TJOfferwallDiscoverView.this.f22091f = false;
        }
    }

    public class c extends TJJSBridgeDelegate {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TJOfferwallDiscoverView.this.f22088c.contentReady();
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ TJError f22100a;

            public b(TJError tJError) {
                this.f22100a = tJError;
            }

            @Override // java.lang.Runnable
            public void run() {
                TJOfferwallDiscoverView.this.f22088c.contentError(this.f22100a);
            }
        }

        public /* synthetic */ c(a aVar) {
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public boolean fireContentError(TJError tJError) {
            super.fireContentError(tJError);
            if (TJOfferwallDiscoverView.this.f22088c == null) {
                return true;
            }
            TapjoyUtil.runOnMainThread(new b(tJError));
            return true;
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public boolean fireContentReady() {
            super.fireContentReady();
            if (TJOfferwallDiscoverView.this.f22088c == null) {
                return true;
            }
            TapjoyUtil.runOnMainThread(new a());
            return true;
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public Context getContext() {
            return TJOfferwallDiscoverView.this.f22086a.getContext();
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public <T> T getData(String str, Class<T> cls) {
            return str.equalsIgnoreCase(TJAdUnitConstants.String.HTML) ? (T) TJOfferwallDiscoverView.this.f22089d.response : (T) super.getData(str, cls);
        }

        @Override // com.tapjoy.TJJSBridgeDelegate
        public WebView getWebView() {
            return TJOfferwallDiscoverView.this.f22086a;
        }
    }

    public class d extends WebViewClient {
        public /* synthetic */ d(a aVar) {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            TJOfferwallDiscoverView.this.f22087b.flushMessageQueue();
            TJOfferwallDiscoverView tJOfferwallDiscoverView = TJOfferwallDiscoverView.this;
            if (!tJOfferwallDiscoverView.f22090e && tJOfferwallDiscoverView.isLaidOut()) {
                TJOfferwallDiscoverView.this.f22087b.display();
                TJOfferwallDiscoverView.this.f22090e = true;
            }
            TJOfferwallDiscoverView.this.f22091f = true;
        }
    }

    public TJOfferwallDiscoverView(Context context) {
        super(context);
        this.f22090e = false;
        this.f22091f = false;
    }

    public void clearContent() {
        TapjoyUtil.runOnMainThread(new b());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f22087b;
        if (tJAdUnitJSBridge == null || this.f22090e || !this.f22091f) {
            return;
        }
        tJAdUnitJSBridge.display();
        this.f22090e = true;
    }

    public void requestContent(Context context, String str) {
        if (!TapjoyConnectCore.isConnected()) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener = this.f22088c;
            if (tJOfferwallDiscoverListener != null) {
                tJOfferwallDiscoverListener.requestFailure(new TJError(-1, "Tapjoy SDK is not connected"));
                return;
            }
            return;
        }
        if (context == null) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener2 = this.f22088c;
            if (tJOfferwallDiscoverListener2 != null) {
                tJOfferwallDiscoverListener2.requestFailure(new TJError(0, "Context is null"));
            }
            clearContent();
            return;
        }
        if (com.tapjoy.internal.a.b(str)) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener3 = this.f22088c;
            if (tJOfferwallDiscoverListener3 != null) {
                tJOfferwallDiscoverListener3.requestFailure(new TJError(0, "Placement is null"));
            }
            clearContent();
            return;
        }
        clearContent();
        TJWebView tJWebView = new TJWebView(context);
        this.f22086a = tJWebView;
        a aVar = null;
        tJWebView.setWebViewClient(new d(aVar));
        this.f22087b = new TJAdUnitJSBridge(new c(aVar));
        addView(this.f22086a, -1, -1);
        new a(str).start();
    }

    public void setListener(TJOfferwallDiscoverListener tJOfferwallDiscoverListener) {
        this.f22088c = tJOfferwallDiscoverListener;
    }

    public TJOfferwallDiscoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22090e = false;
        this.f22091f = false;
    }

    public TJOfferwallDiscoverView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22090e = false;
        this.f22091f = false;
    }

    @TargetApi(21)
    public TJOfferwallDiscoverView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f22090e = false;
        this.f22091f = false;
    }
}
