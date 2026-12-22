package com.tapjoy.internal;

import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyURLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class y5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f23422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Map<String, String> f23423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f23424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Map<String, Object> f23425f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23426a = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TapjoyURLConnection f23427b = new TapjoyURLConnection();

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f23428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Map f23429b;

        public a(String str, Map map) {
            this.f23428a = str;
            this.f23429b = map;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            StringBuilder sbA = w1.a("Beacon_id = ");
            sbA.append(y5.this.f23426a);
            TapjoyLog.i("Tapjoy", sbA.toString());
            TapjoyURLConnection tapjoyURLConnection = y5.this.f23427b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(y5.f23422c);
            sb2.append("/");
            String str = (String) y5.f23425f.get(this.f23428a);
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            tapjoyURLConnection.getResponseFromURL(sb2.toString(), (Map<String, String>) null, (Map<String, String>) null, this.f23429b);
        }
    }

    public static void a(Map<String, String> map, Map<String, Object> map2) {
        String str = (String) map2.get("url");
        if (str == null) {
            str = "";
        }
        f23422c = str;
        f23424e = true;
        f23423d = map;
        f23425f = map2;
    }

    public void a(String str, Map<String, String> map) {
        Map<String, Object> map2 = f23425f;
        if (map2 == null || map2.get(str) == null) {
            return;
        }
        HashMap map3 = new HashMap(f23423d);
        map3.put("sdk_beacon_id", this.f23426a);
        if (map != null) {
            map3.putAll(map);
        }
        new a(str, map3).start();
    }
}
