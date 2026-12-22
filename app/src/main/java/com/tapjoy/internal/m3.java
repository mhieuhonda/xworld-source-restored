package com.tapjoy.internal;

import android.os.Handler;
import android.webkit.WebView;
import j$.util.DesugarCollections;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class m3 extends k3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WebView f22918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f22919g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<String, p2> f22920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f22921i;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WebView f22922a;

        public a() {
            this.f22922a = m3.this.f22918f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f22922a.destroy();
        }
    }

    public m3(Map<String, p2> map, String str) {
        this.f22920h = map;
        this.f22921i = str;
    }

    @Override // com.tapjoy.internal.k3
    public void a() {
        super.a();
        WebView webView = new WebView(y2.f23413b.a());
        this.f22918f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        a(this.f22918f);
        a3.f22331a.a(this.f22918f, this.f22921i);
        for (String str : this.f22920h.keySet()) {
            a3.f22331a.a(this.f22918f, this.f22920h.get(str).f23044b.toExternalForm(), str);
        }
        this.f22919g = Long.valueOf(System.nanoTime());
    }

    @Override // com.tapjoy.internal.k3
    public void b() {
        super.b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f22919g == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f22919g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f22918f = null;
    }

    @Override // com.tapjoy.internal.k3
    public void a(q2 q2Var, h2 h2Var) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(h2Var.f22705d);
        for (String str : mapUnmodifiableMap.keySet()) {
            h3.a(jSONObject, str, (p2) mapUnmodifiableMap.get(str));
        }
        a(q2Var, h2Var, jSONObject);
    }
}
