package com.alphawallet.app.web3;

/* JADX INFO: loaded from: classes3.dex */
class JsInjectorResponse {
    final String charset;
    final String data;
    final boolean isRedirect;
    final String mime;
    final String url;

    public JsInjectorResponse(String str, int i10, String str2, String str3, String str4, boolean z10) {
        this.data = str;
        this.url = str2;
        this.mime = str3;
        this.charset = str4;
        this.isRedirect = z10;
    }
}
