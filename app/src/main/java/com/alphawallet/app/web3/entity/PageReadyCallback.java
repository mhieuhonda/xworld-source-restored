package com.alphawallet.app.web3.entity;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public interface PageReadyCallback {
    void onPageLoaded(WebView webView);

    void onPageRendered(WebView webView);

    boolean overridePageLoad(WebView webView, String str);
}
