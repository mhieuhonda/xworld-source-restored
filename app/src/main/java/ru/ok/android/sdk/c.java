package ru.ok.android.sdk;

import android.content.Context;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes8.dex */
public class c extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f45334a;
    protected boolean showPage = true;

    public c(Context context) {
        this.f45334a = context;
    }

    public final String a(int i10) {
        return this.f45334a.getString(i10);
    }

    public String getErrorMessage(int i10) {
        String strA = i10 != -11 ? i10 != -8 ? i10 != -6 ? i10 != -2 ? null : a(R$string.error_host_lookup) : a(R$string.error_connect) : a(R$string.error_timeout) : a(R$string.error_failed_ssl_handshake);
        return strA != null ? strA : a(R$string.error_unknown);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.showPage) {
            webView.setVisibility(0);
        } else {
            webView.setVisibility(4);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        this.showPage = false;
        super.onReceivedError(webView, i10, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.showPage = false;
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        this.showPage = true;
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public String getErrorMessage(SslError sslError) {
        String strA;
        int primaryError = sslError.getPrimaryError();
        if (primaryError == 0) {
            strA = a(R$string.error_ssl_not_yet_valid);
        } else if (primaryError == 1) {
            strA = a(R$string.error_ssl_expired);
        } else if (primaryError != 2) {
            strA = primaryError != 3 ? null : a(R$string.error_ssl_untrusted);
        } else {
            strA = a(R$string.error_ssl_id_mismatch);
        }
        if (strA == null && primaryError == 4) {
            strA = a(R$string.error_ssl_date_invalid);
        }
        return strA != null ? strA : a(R$string.error_unknown);
    }
}
