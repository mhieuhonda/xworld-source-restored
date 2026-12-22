package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJAdUnitJSBridge;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class n4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f22950f = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TJAdUnitJSBridge f22951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e2 f22952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f2 f22953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o2 f22954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s2 f22955e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f22957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ JSONObject f22958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f22959d;

        public a(String str, boolean z10, JSONObject jSONObject, String str2) {
            this.f22956a = str;
            this.f22957b = z10;
            this.f22958c = jSONObject;
            this.f22959d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float f10;
            try {
                if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_LOADED)) {
                    if (this.f22957b) {
                        float f11 = Float.parseFloat(this.f22958c.optString(TJAdUnitConstants.String.VIDEO_SKIPOFFSET, "0.0"));
                        e2 e2Var = n4.this.f22952b;
                        t2 t2Var = t2.STANDALONE;
                        com.tapjoy.internal.a.a((Object) t2Var, "Position is null");
                        e2Var.a(new u2(true, Float.valueOf(f11), true, t2Var));
                    } else {
                        e2 e2Var2 = n4.this.f22952b;
                        t2 t2Var2 = t2.STANDALONE;
                        com.tapjoy.internal.a.a((Object) t2Var2, "Position is null");
                        e2Var2.a(new u2(false, null, false, t2Var2));
                    }
                } else if (this.f22956a.equals(TJAdUnitConstants.String.AD_IMPRESSION)) {
                    n4.this.f22952b.a();
                } else if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_BUFFER_START)) {
                    s2 s2Var = n4.this.f22955e;
                    com.tapjoy.internal.a.b(s2Var.f23164a);
                    s2Var.f23164a.f23091e.a(TJAdUnitConstants.String.VIDEO_BUFFER_START);
                } else if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_BUFFER_END)) {
                    s2 s2Var2 = n4.this.f22955e;
                    com.tapjoy.internal.a.b(s2Var2.f23164a);
                    s2Var2.f23164a.f23091e.a("bufferFinish");
                } else {
                    if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_START)) {
                        f10 = n4.this.f22951a.a().isMuted() ? 0.0f : 1.0f;
                        n4.this.f22955e.a(r0.f22951a.a().getVideoView().getDuration(), f10);
                    } else if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_FIRST_QUARTILE)) {
                        s2 s2Var3 = n4.this.f22955e;
                        com.tapjoy.internal.a.b(s2Var3.f23164a);
                        s2Var3.f23164a.f23091e.a(TJAdUnitConstants.String.VIDEO_FIRST_QUARTILE);
                    } else if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_MIDPOINT)) {
                        s2 s2Var4 = n4.this.f22955e;
                        com.tapjoy.internal.a.b(s2Var4.f23164a);
                        s2Var4.f23164a.f23091e.a(TJAdUnitConstants.String.VIDEO_MIDPOINT);
                    } else if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_THIRD_QUARTILE)) {
                        s2 s2Var5 = n4.this.f22955e;
                        com.tapjoy.internal.a.b(s2Var5.f23164a);
                        s2Var5.f23164a.f23091e.a(TJAdUnitConstants.String.VIDEO_THIRD_QUARTILE);
                    } else if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_PAUSED)) {
                        s2 s2Var6 = n4.this.f22955e;
                        com.tapjoy.internal.a.b(s2Var6.f23164a);
                        s2Var6.f23164a.f23091e.a("pause");
                    } else if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_PLAYING)) {
                        s2 s2Var7 = n4.this.f22955e;
                        com.tapjoy.internal.a.b(s2Var7.f23164a);
                        s2Var7.f23164a.f23091e.a("resume");
                    } else if (this.f22956a.equals("skipped")) {
                        s2 s2Var8 = n4.this.f22955e;
                        com.tapjoy.internal.a.b(s2Var8.f23164a);
                        s2Var8.f23164a.f23091e.a("skipped");
                    } else if (this.f22956a.equals(TJAdUnitConstants.String.VOLUME_CHANGED)) {
                        f10 = n4.this.f22951a.a().isMuted() ? 0.0f : 1.0f;
                        s2 s2Var9 = n4.this.f22955e;
                        s2Var9.a(f10);
                        com.tapjoy.internal.a.b(s2Var9.f23164a);
                        JSONObject jSONObject = new JSONObject();
                        h3.a(jSONObject, "mediaPlayerVolume", Float.valueOf(f10));
                        h3.a(jSONObject, "deviceVolume", Float.valueOf(b3.c().f22385a));
                        s2Var9.f23164a.f23091e.a("volumeChange", jSONObject);
                    } else if (this.f22956a.equals(TJAdUnitConstants.String.AD_USER_INTERACTION)) {
                        n4.this.f22955e.a(r2.CLICK);
                    } else if (this.f22956a.equals(TJAdUnitConstants.String.VIDEO_COMPLETE)) {
                        s2 s2Var10 = n4.this.f22955e;
                        com.tapjoy.internal.a.b(s2Var10.f23164a);
                        s2Var10.f23164a.f23091e.a(TJAdUnitConstants.String.VIDEO_COMPLETE);
                    } else if (this.f22956a.equals(TJAdUnitConstants.String.SESSION_ERROR)) {
                        try {
                            if (this.f22958c.getString("errorType").equals("video")) {
                                n4.this.f22953c.a(k2.VIDEO, this.f22958c.getString("message"));
                            } else {
                                n4.this.f22953c.a(k2.GENERIC, this.f22958c.getString("message"));
                            }
                            TapjoyLog.d("TJOMViewabilityAgent", "Session Error: " + this.f22958c.getString("errorType") + ", " + this.f22958c.getString("message"));
                        } catch (JSONException e10) {
                            TapjoyLog.d("TJOMViewabilityAgent", "Failed to getting session error information: " + e10.getMessage());
                        }
                    } else {
                        if (!this.f22956a.equals(TJAdUnitConstants.String.SESSION_FINISH)) {
                            TapjoyLog.d("TJOMViewabilityAgent", "triggerEvent: event name '" + this.f22956a + "' not found");
                            n4.this.f22951a.invokeJSCallback(this.f22959d, Boolean.FALSE);
                            return;
                        }
                        n4.this.f22953c.a();
                        n4.this.f22953c = null;
                    }
                }
                StringBuilder sbA = w1.a("triggerEvent: event name '");
                sbA.append(this.f22956a);
                sbA.append("'");
                TapjoyLog.d("TJOMViewabilityAgent", sbA.toString());
                n4.this.f22951a.invokeJSCallback(this.f22959d, Boolean.TRUE);
            } catch (Exception e11) {
                StringBuilder sbA2 = w1.a("triggerEvent exception:");
                sbA2.append(e11.getMessage());
                TapjoyLog.d("TJOMViewabilityAgent", sbA2.toString());
                n4.this.f22951a.invokeJSCallback(this.f22959d, Boolean.FALSE);
            }
        }
    }

    public n4(TJAdUnitJSBridge tJAdUnitJSBridge) {
        com.tapjoy.internal.a.a("Tapjoy", "Name is null or empty");
        com.tapjoy.internal.a.a("13.0.1", "Version is null or empty");
        this.f22954d = new o2("Tapjoy", "13.0.1");
        this.f22951a = tJAdUnitJSBridge;
    }

    public void a(String str) {
        if (x1.f23373a.b()) {
            this.f22951a.invokeJSCallback(str, Boolean.TRUE);
            TapjoyUtil.runOnMainThread(new m4(this));
        } else {
            TapjoyLog.d("TJOMViewabilityAgent", "Can not start -- TJOMViewabilityAgent is not initialized");
            this.f22951a.invokeJSCallback(str, Boolean.FALSE);
        }
    }

    public void a(JSONObject jSONObject, String str) {
        if (!x1.f23373a.b()) {
            TapjoyLog.d("TJOMViewabilityAgent", "Can not triggerEvent -- TJOMViewabilityAgent is not initialized");
            this.f22951a.invokeJSCallback(str, Boolean.FALSE);
        } else {
            if (jSONObject == null) {
                TapjoyLog.d("TJOMViewabilityAgent", "Can not triggerEvent -- json parameter is null");
                this.f22951a.invokeJSCallback(str, Boolean.FALSE);
                return;
            }
            String strOptString = jSONObject.optString("eventName", null);
            if (strOptString == null) {
                TapjoyLog.d("TJOMViewabilityAgent", "triggerEvent: params json did not contain 'eventName'");
                this.f22951a.invokeJSCallback(str, Boolean.FALSE);
            } else {
                TapjoyUtil.runOnMainThread(new a(strOptString, jSONObject.optBoolean(TJAdUnitConstants.String.VIDEO_SKIPPABLE, false), jSONObject, str));
            }
        }
    }

    public final List<p2> a(JSONArray jSONArray) {
        p2 p2Var;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String strOptString = jSONObject.optString(TJAdUnitConstants.String.VENDOR_JS_URL, null);
                if (strOptString == null) {
                    TapjoyLog.d("TJOMViewabilityAgent", "Vendor JS URL not found. Skipping.");
                } else {
                    try {
                        URL url = new URL(strOptString);
                        String strOptString2 = jSONObject.optString(TJAdUnitConstants.String.VENDOR_NAME, null);
                        String strOptString3 = jSONObject.optString(TJAdUnitConstants.String.VENDOR_PARAMETERS, null);
                        if (strOptString3 != null && strOptString2 != null) {
                            com.tapjoy.internal.a.a(strOptString2, "VendorKey is null or empty");
                            com.tapjoy.internal.a.a((Object) url, "ResourceURL is null");
                            com.tapjoy.internal.a.a(strOptString3, "VerificationParameters is null or empty");
                            p2Var = new p2(strOptString2, url, strOptString3);
                        } else {
                            com.tapjoy.internal.a.a((Object) url, "ResourceURL is null");
                            p2Var = new p2(null, url, null);
                        }
                        arrayList.add(p2Var);
                    } catch (Exception unused) {
                        TapjoyLog.d("TJOMViewabilityAgent", "Malformed vendor JS URL. Skipping " + strOptString);
                    }
                }
            } catch (JSONException unused2) {
                TapjoyLog.d("TJOMViewabilityAgent", "Malformed vendor object. Skipping.");
            }
        }
        return arrayList;
    }
}
