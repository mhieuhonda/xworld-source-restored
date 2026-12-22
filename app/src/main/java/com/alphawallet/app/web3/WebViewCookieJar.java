package com.alphawallet.app.web3;

import android.text.TextUtils;
import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public class WebViewCookieJar implements CookieJar {
    private CookieManager webViewCookieManager;

    public WebViewCookieJar() {
        try {
            this.webViewCookieManager = CookieManager.getInstance();
        } catch (Exception unused) {
        }
    }

    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(@NonNull HttpUrl httpUrl) {
        if (this.webViewCookieManager != null) {
            String cookie = this.webViewCookieManager.getCookie(httpUrl.getUrl());
            if (cookie != null && !TextUtils.isEmpty(cookie)) {
                String[] strArrSplit = cookie.split(";");
                ArrayList arrayList = new ArrayList();
                for (String str : strArrSplit) {
                    arrayList.add(Cookie.parse(httpUrl, str));
                }
                return arrayList;
            }
        }
        return Collections.EMPTY_LIST;
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(@NonNull HttpUrl httpUrl, @NonNull List<Cookie> list) {
        if (this.webViewCookieManager != null) {
            String string = httpUrl.getUrl();
            Iterator<Cookie> it = list.iterator();
            while (it.hasNext()) {
                this.webViewCookieManager.setCookie(string, it.next().toString());
            }
        }
    }
}
