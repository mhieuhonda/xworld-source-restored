package com.tapjoy.internal;

import android.os.Build;
import android.webkit.WebView;
import com.tapjoy.TapjoyConstants;
import j$.util.DesugarCollections;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e2 f22859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s2 f22860c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22862e = System.nanoTime();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f22861d = a.AD_STATE_IDLE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j3 f22858a = new j3(null);

    public enum a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public void a() {
    }

    public void b() {
        this.f22858a.clear();
    }

    public void c() {
        a3.f22331a.a(e(), "finishSession", new Object[0]);
    }

    public void d() {
        a3.f22331a.a(e(), "publishImpressionEvent", new Object[0]);
    }

    public WebView e() {
        return this.f22858a.get();
    }

    public void f() {
        this.f22862e = System.nanoTime();
        this.f22861d = a.AD_STATE_IDLE;
    }

    public void a(WebView webView) {
        this.f22858a = new j3(webView);
    }

    public void a(q2 q2Var, h2 h2Var) {
        a(q2Var, h2Var, null);
    }

    public void a(float f10) {
        a3.f22331a.a(e(), f10);
    }

    public void a(g2 g2Var) {
        a3.f22331a.a(e(), "init", g2Var.c());
    }

    public void a(k2 k2Var, String str) {
        a3.f22331a.a(e(), k2Var, str);
    }

    public void a(q2 q2Var, h2 h2Var, JSONObject jSONObject) {
        String str = q2Var.f23094h;
        JSONObject jSONObject2 = new JSONObject();
        h3.a(jSONObject2, "environment", TapjoyConstants.TJC_APP_PLACEMENT);
        h3.a(jSONObject2, "adSessionType", h2Var.f22709h);
        JSONObject jSONObject3 = new JSONObject();
        h3.a(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        h3.a(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        h3.a(jSONObject3, "os", "Android");
        h3.a(jSONObject2, "deviceInfo", jSONObject3);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        h3.a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        h3.a(jSONObject4, "partnerName", h2Var.f22702a.f23003a);
        h3.a(jSONObject4, "partnerVersion", h2Var.f22702a.f23004b);
        h3.a(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        h3.a(jSONObject5, "libraryVersion", "1.3.16-tapjoy");
        h3.a(jSONObject5, ru.ok.android.sdk.d.PARAM_APP_ID, y2.f23413b.f23414a.getApplicationContext().getPackageName());
        h3.a(jSONObject2, TapjoyConstants.TJC_APP_PLACEMENT, jSONObject5);
        String str2 = h2Var.f22708g;
        if (str2 != null) {
            h3.a(jSONObject2, "contentUrl", str2);
        }
        String str3 = h2Var.f22707f;
        if (str3 != null) {
            h3.a(jSONObject2, "customReferenceData", str3);
        }
        JSONObject jSONObject6 = new JSONObject();
        for (p2 p2Var : DesugarCollections.unmodifiableList(h2Var.f22704c)) {
            h3.a(jSONObject6, p2Var.f23043a, p2Var.f23045c);
        }
        a3.f22331a.a(e(), "startSession", str, jSONObject2, jSONObject6, jSONObject);
    }

    public void a(String str) {
        a3.f22331a.a(e(), str, (JSONObject) null);
    }

    public void a(String str, JSONObject jSONObject) {
        a3.f22331a.a(e(), str, jSONObject);
    }

    public void a(JSONObject jSONObject) {
        a3.f22331a.a(e(), "publishLoadedEvent", jSONObject);
    }
}
