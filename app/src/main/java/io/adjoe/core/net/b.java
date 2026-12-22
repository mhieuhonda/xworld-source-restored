package io.adjoe.core.net;

import android.content.Intent;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdjoeActivity f25871a;

    public b(AdjoeActivity adjoeActivity) {
        this.f25871a = adjoeActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        ValueCallback valueCallback2 = this.f25871a.f27757o;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        this.f25871a.f27757o = valueCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        this.f25871a.startActivityForResult(Intent.createChooser(intent, null), 1);
        return true;
    }
}
