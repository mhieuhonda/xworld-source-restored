package com.alphawallet.app.web3;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import pro.xworld.app.R$array;
import pro.xworld.app.R$string;

/* JADX INFO: loaded from: classes3.dex */
public class Web3ViewClient extends WebViewClient {
    private final Context context;
    private final JsInjectorClient jsInjectorClient;

    public Web3ViewClient(Context context) {
        this.jsInjectorClient = new JsInjectorClient(context);
        this.context = context;
    }

    private boolean handleTrustedApps(String str) {
        for (String str2 : this.context.getResources().getStringArray(R$array.TrustedApps)) {
            String[] strArrSplit = str2.split(",");
            if (str.startsWith(strArrSplit[1])) {
                intentTryApp(strArrSplit[0], str);
                return true;
            }
        }
        return false;
    }

    private void intentTryApp(String str, String str2) {
        if (!isAppAvailable(str)) {
            Toast.makeText(this.context, "Required App not Installed", 0).show();
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage(str);
        intent.setData(Uri.parse(str2));
        intent.putExtra("android.intent.extra.TEXT", str2);
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        this.context.startActivity(intent);
    }

    private boolean isAppAvailable(String str) {
        try {
            this.context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public String getInitString(WebView webView) {
        return this.jsInjectorClient.initJs(webView.getContext());
    }

    public JsInjectorClient getJsInjectorClient() {
        return this.jsInjectorClient;
    }

    public String getProviderString(WebView webView) {
        return this.jsInjectorClient.providerJs(webView.getContext());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        new AlertDialog.Builder(this.context).setTitle(R$string.title_dialog_error).setMessage(R$string.ssl_cert_invalid).setPositiveButton(R$string.dialog_approve, new DialogInterface.OnClickListener() { // from class: com.alphawallet.app.web3.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                sslErrorHandler.proceed();
            }
        }).setNegativeButton(R$string.action_cancel, new DialogInterface.OnClickListener() { // from class: com.alphawallet.app.web3.o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                sslErrorHandler.cancel();
            }
        }).show();
    }

    public void resetInject() {
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null) {
            return null;
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return handleTrustedApps(str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null || webView == null) {
            return false;
        }
        return handleTrustedApps(webResourceRequest.getUrl().toString());
    }
}
