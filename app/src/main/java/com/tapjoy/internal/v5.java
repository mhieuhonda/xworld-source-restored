package com.tapjoy.internal;

import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyURLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<String, String> f23263b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f23265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TapjoyURLConnection f23266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23267f;

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Map f23268a;

        public a(Map map) {
            this.f23268a = map;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            v5.this.f23266e.getResponseFromURL(v5.this.f23262a + v5.this.f23264c, (Map<String, String>) null, (Map<String, String>) null, this.f23268a);
        }
    }

    public class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Map f23270a;

        public b(Map map) {
            this.f23270a = map;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            v5.this.f23266e.getResponseFromURL(v5.this.f23262a + v5.this.f23265d, (Map<String, String>) null, (Map<String, String>) null, this.f23270a);
        }
    }

    public v5(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        this.f23262a = str;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f23263b.put(next, jSONObject.optString(next));
        }
        this.f23264c = jSONObject2.optString(TJAdUnitConstants.String.BEACON_SHOW_PATH);
        this.f23265d = jSONObject2.optString("error");
        this.f23266e = new TapjoyURLConnection();
    }

    public void a() {
        if (TextUtils.isEmpty(this.f23264c) || this.f23267f) {
            return;
        }
        this.f23267f = true;
        new a(new HashMap(this.f23263b)).start();
    }

    public void a(String str) {
        if (TextUtils.isEmpty(this.f23265d)) {
            return;
        }
        HashMap map = new HashMap(this.f23263b);
        map.put("error", str);
        new b(map).start();
    }
}
