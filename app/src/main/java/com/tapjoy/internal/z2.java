package com.tapjoy.internal;

import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;

/* JADX INFO: loaded from: classes6.dex */
public class z2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f23446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23447b;

    public z2(a3 a3Var, WebView webView, String str) {
        this.f23446a = webView;
        this.f23447b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebView webView = this.f23446a;
        String str = this.f23447b;
        JSHookAop.loadUrl(webView, str);
        webView.loadUrl(str);
    }
}
