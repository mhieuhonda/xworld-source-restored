package io.adjoe.core.net;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class eg extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f26042a;

    public eg(ArrayList arrayList) {
        this.f26042a = arrayList;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Platform", "android");
        jSONObject.put("PartnerAppsOnly", false);
        JSONArray jSONArray = new JSONArray();
        for (dg dgVar : this.f26042a) {
            dgVar.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("AppID", dgVar.f26006a);
            jSONObject2.put("InstalledAt", dgVar.f26007b);
            jSONObject2.put("InstalledAtInUnixTime", dgVar.f26008c);
            jSONObject2.put("DeviceTimeZoneID", dgVar.f26009d);
            if (!Cif.a(dgVar.f26010e) || !Cif.a(dgVar.f26011f)) {
                JSONObject jSONObject3 = new JSONObject();
                if (!Cif.a(dgVar.f26010e)) {
                    jSONObject3.put("ClickUUID", dgVar.f26010e);
                }
                if (!Cif.a(dgVar.f26011f)) {
                    jSONObject3.put("ViewUUID", dgVar.f26011f);
                }
                jSONObject3.put("AdFormat", dgVar.f26012g);
                jSONObject2.put("InstallSource", jSONObject3);
            }
            jSONObject2.put("Installer", dgVar.f26013h);
            if (dgVar.f26014i) {
                jSONObject2.put("HasLaunchIntent", true);
            }
            if (dgVar.f26015j) {
                jSONObject2.put("HasSystemFlag", true);
            }
            jSONObject2.put("Signatures", dgVar.f26016k);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("UserApps", jSONArray);
        return jSONObject;
    }
}
