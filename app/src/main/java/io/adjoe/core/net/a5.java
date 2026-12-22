package io.adjoe.core.net;

import io.adjoe.sdk.Playtime;
import java.util.Map;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a5 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f25818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f25819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f25820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f25821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f25822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f25823j;

    public a5(String message, String channel, String sessionID, String countryCode, String packageName, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.f25814a = message;
        this.f25815b = channel;
        this.f25816c = sessionID;
        this.f25817d = countryCode;
        this.f25818e = packageName;
        this.f25819f = str;
        String id2 = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id2, "getID(...)");
        this.f25820g = id2;
        this.f25822i = String.valueOf(Playtime.getVersion());
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Platform", "android");
        jSONObject.put("EventSource", "MonetizeSDK");
        jSONObject.put("Message", this.f25814a);
        jSONObject.put("Timestamp", this.f25819f);
        jSONObject.put("Timezone", this.f25820g);
        jSONObject.put("Country", this.f25817d);
        jSONObject.put("Channel", this.f25815b);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("AppId", this.f25818e);
        jSONObject2.put("CampaignUUID", -1);
        Map map = this.f25821h;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
        }
        jSONObject.put("Context", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("SDKVersion", this.f25822i);
        jSONObject3.put("SessionID", this.f25816c);
        Map map2 = this.f25823j;
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                jSONObject3.put((String) entry2.getKey(), entry2.getValue());
            }
        }
        jSONObject.put("Extra", jSONObject3);
        return jSONObject;
    }
}
