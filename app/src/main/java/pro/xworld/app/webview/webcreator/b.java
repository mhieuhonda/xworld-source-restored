package pro.xworld.app.webview.webcreator;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.WebData;
import pro.xworld.app.webview.XWebView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b implements XWebView.e {
    @Override // pro.xworld.app.webview.XWebView.e
    public void doUpdateVisitedHistory(boolean z10, @NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onBlankRedirectOtherPage() {
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onPageBack() {
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onPageClose() {
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onPageCommitVisible(boolean z10) {
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onPageError(boolean z10, boolean z11, int i10, @NotNull String msg, String str, WebResourceRequest webResourceRequest) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onPageFinished(boolean z10) {
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onPageStart(boolean z10, @NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onProgress(int i10) {
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onReceivedTitle(String str) {
    }

    public void onStartGame() {
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public void onWebTouch(WebData webData) {
    }

    @Override // pro.xworld.app.webview.XWebView.e
    public boolean shouldOverrideUrlLoading(@NotNull WebView view, @NotNull String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        return false;
    }
}
