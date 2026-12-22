package io.adjoe.core.net;

import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes6.dex */
public final class rf extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wf f26546a;

    public rf(wf wfVar) {
        this.f26546a = wfVar;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        wf.a(this.f26546a, "onJsAlert", webView, str, new Object[]{str2});
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        wf.a(this.f26546a, "onJsConfirm", webView, str, new Object[]{str2});
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        wf.a(this.f26546a, "onJsPrompt", webView, str, new Object[]{str2, str3});
        jsPromptResult.cancel();
        return true;
    }
}
