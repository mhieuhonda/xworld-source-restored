package io.adjoe.protection;

import android.content.Context;
import com.facetec.sdk.FaceTecSessionResult;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.tapjoy.TapjoyConstants;
import com.vk.silentauth.SilentAuthInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public static JSONObject a(Context context, String str, String str2, String str3, p pVar, String str4, io.adjoe.protection.core.u uVar, boolean z10, boolean z11) throws JSONException {
        JSONObject jSONObjectA = a(context, str, str2, str3, pVar, str4, uVar, z10);
        jSONObjectA.put("preferExistingExternalUserId", z11);
        return jSONObjectA;
    }

    public static JSONObject b(Context context, String str, String str2, String str3, p pVar, String str4, io.adjoe.protection.core.u uVar, boolean z10) throws JSONException {
        String string = context.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID);
        JSONObject jSONObjectA = a(context, str, str2, str3, pVar, str4, uVar, z10);
        jSONObjectA.put(SilentAuthInfo.KEY_UUID, string);
        return jSONObjectA;
    }

    public static JSONObject a(s sVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(SilentAuthInfo.KEY_UUID, sVar.f());
        jSONObject.put("advertisingId", sVar.a());
        jSONObject.put("advertisingIdHashed", sVar.b());
        jSONObject.put("externalUserId", sVar.e());
        jSONObject.put("clientUserId", sVar.d());
        jSONObject.put("client", sVar.c());
        return jSONObject;
    }

    public static JSONObject a(s sVar, FaceTecSessionResult faceTecSessionResult) throws JSONException {
        if (faceTecSessionResult == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        String faceScanBase64 = faceTecSessionResult.getFaceScanBase64();
        jSONObject.put(SilentAuthInfo.KEY_UUID, sVar.f());
        jSONObject.put("advertisingId", sVar.a());
        jSONObject.put("advertisingIdHashed", sVar.b());
        jSONObject.put("externalUserId", sVar.e());
        jSONObject.put("clientUserId", sVar.d());
        jSONObject.put("client", sVar.c());
        jSONObject.put("faceMap", faceScanBase64);
        jSONObject.put("sessionId", faceTecSessionResult.getSessionId());
        if (faceTecSessionResult.getAuditTrailCompressedBase64().length > 0) {
            jSONObject.put("auditTrailImage", faceTecSessionResult.getAuditTrailCompressedBase64()[0]);
        }
        if (faceTecSessionResult.getLowQualityAuditTrailCompressedBase64().length > 0) {
            jSONObject.put("lowQualityAuditTrailImage", faceTecSessionResult.getLowQualityAuditTrailCompressedBase64()[0]);
        }
        return jSONObject;
    }

    public static JSONObject a(Context context, String str, String str2, String str3, long j10, String str4, long j11, boolean z10) throws JSONException {
        JSONObject jSONObjectA = DeviceUtils.a(context, str, str2, str3, z10);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(SilentAuthInfo.KEY_UUID, context.getSharedPreferences("adjoe-protection", 0).getString(SilentAuthInfo.KEY_UUID, SilentAuthInfo.KEY_UUID));
        jSONObject.put("deviceId", jSONObjectA);
        jSONObject.put("cloudProjectNumber", j10);
        jSONObject.put("integrityToken", str4);
        jSONObject.put(TapjoyConstants.TJC_TIMESTAMP, j11);
        return jSONObject;
    }

    private static JSONObject a(Context context, String str, String str2, String str3, p pVar, String str4, io.adjoe.protection.core.u uVar, boolean z10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("campaignType", str4);
        jSONObject.put(ClientData.KEY_CHALLENGE, pVar.f27580a);
        jSONObject.put(SilentAuthInfo.KEY_TOKEN, pVar.f27581b);
        if (context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false)) {
            jSONObject.put("token2", pVar.f27582c);
        }
        jSONObject.put("udsNames", pVar.f27583d);
        JSONObject jSONObjectA = DeviceUtils.a(context, str, str2, str3, z10);
        JSONObject jSONObjectA2 = DeviceUtils.a(context, uVar);
        jSONObject.put("deviceId", jSONObjectA);
        jSONObject.put("deviceInfo", jSONObjectA2);
        JSONArray jSONArrayA = DeviceUtils.a(context);
        if (jSONArrayA != null && jSONArrayA.length() > 0) {
            jSONObject.put("vpnUsage", jSONArrayA);
        }
        jSONObject.toString();
        return jSONObject;
    }
}
