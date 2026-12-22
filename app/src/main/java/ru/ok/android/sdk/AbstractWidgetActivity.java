package ru.ok.android.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.http.SslError;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.KeyEvent;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractWidgetActivity extends Activity {
    protected static final HashMap<String, String> DEFAULT_OPTIONS;
    protected final HashMap<String, String> args = new HashMap<>();
    protected String mAccessToken;
    protected String mAppId;
    protected String mSessionSecretKey;

    public final class a extends c {
        public a(Context context) {
            super(context);
        }

        @Override // ru.ok.android.sdk.c, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            AbstractWidgetActivity.this.processError(getErrorMessage(i10));
        }

        @Override // ru.ok.android.sdk.c, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            AbstractWidgetActivity.this.processError(getErrorMessage(sslError));
        }

        @Override // ru.ok.android.sdk.c, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith(AbstractWidgetActivity.this.getReturnUrl())) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            AbstractWidgetActivity.this.processResult(eo.c.getUrlParameters(str).getString("result"));
            return true;
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        DEFAULT_OPTIONS = map;
        map.put("st.popup", "on");
        map.put("st.silent", "on");
    }

    public final String getBaseUrl() {
        return "https://connect.ok.ru/dk?st.cmd=" + getWidgetId() + "&st.access_token=" + this.mAccessToken + "&st.app=" + this.mAppId + "&st.return=" + getReturnUrl();
    }

    public abstract int getCancelledMessageId();

    public final String getReturnUrl() {
        return "okwidget://" + getWidgetId().toLowerCase();
    }

    public abstract String getWidgetId();

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        HashMap map;
        super.onCreate(bundle);
        this.args.clear();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.mAppId = extras.getString(d.PARAM_APP_ID);
            this.mAccessToken = extras.getString("access_token");
            this.mSessionSecretKey = extras.getString(d.PARAM_SESSION_SECRET_KEY);
            if (!extras.containsKey(d.PARAM_WIDGET_ARGS) || (map = (HashMap) extras.getSerializable(d.PARAM_WIDGET_ARGS)) == null) {
                return;
            }
            this.args.putAll(map);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (4 != i10) {
            return false;
        }
        processError(getString(getCancelledMessageId()));
        return true;
    }

    @Override // android.app.Activity
    @SensorsDataInstrumented
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        PushAutoTrackHelper.onNewIntent(this, intent);
    }

    public String prepareUrl(@Nullable HashMap<String, String> map) {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, String> entry : this.args.entrySet()) {
            treeMap.put(entry.getKey(), entry.getValue());
        }
        treeMap.put("st.return", getReturnUrl());
        StringBuilder sb2 = new StringBuilder(200);
        StringBuilder sb3 = new StringBuilder(getBaseUrl());
        for (Map.Entry entry2 : treeMap.entrySet()) {
            if (d.WIDGET_SIGNED_ARGS.contains(entry2.getKey())) {
                sb2.append((String) entry2.getKey());
                sb2.append('=');
                sb2.append((String) entry2.getValue());
            }
            if (!((String) entry2.getKey()).equals("st.return")) {
                sb3.append('&');
                sb3.append((String) entry2.getKey());
                sb3.append('=');
                sb3.append(eo.c.encode((String) entry2.getValue()));
            }
        }
        String md5 = eo.a.toMD5(((Object) sb2) + this.mSessionSecretKey);
        if (map == null) {
            map = DEFAULT_OPTIONS;
        }
        for (Map.Entry<String, String> entry3 : map.entrySet()) {
            sb3.append('&');
            sb3.append(entry3.getKey());
            sb3.append('=');
            sb3.append(entry3.getValue());
        }
        sb3.append("&st.signature=");
        sb3.append(md5);
        return sb3.toString();
    }

    public abstract void processError(String str);

    public abstract void processResult(String str);
}
