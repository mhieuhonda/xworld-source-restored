package io.adjoe.protection;

import android.content.Context;
import com.facebook.GraphRequest;
import com.tapjoy.TapjoyConstants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class n {
    public static JSONObject a(String str, HashMap<String, Object> map) throws JSONException {
        return b(str, map, null);
    }

    public static JSONObject b(String str, HashMap<String, Object> map) throws JSONException {
        return b(str, map, null);
    }

    public static JSONObject a(String str, HashMap<String, Object> map, Throwable th2) throws JSONException {
        return b(str, map, th2);
    }

    private static JSONObject b(String str, HashMap<String, Object> map, Throwable th2) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", str);
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : map.keySet()) {
            jSONObject2.put(str2, map.get(str2));
        }
        if (th2 != null) {
            jSONObject2.put("exception_message", th2.getMessage());
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            try {
                th2.printStackTrace(printWriter);
                printWriter.flush();
                string = stringWriter.toString();
            } catch (Exception unused) {
                string = "stacktrace error";
            } catch (Throwable th3) {
                printWriter.close();
                throw th3;
            }
            printWriter.close();
            jSONObject.put("stacktrace", string);
        }
        jSONObject.put(GraphRequest.FIELDS_PARAM, jSONObject2);
        return jSONObject;
    }

    public static m a(Context context, s sVar, io.adjoe.protection.core.u uVar) {
        boolean z10 = context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false);
        m mVarA = new m().a("user_uuid", sVar.f()).a("advertising_id_hashed", sVar.b()).a("external_user_id", sVar.e()).a("client_user_id", sVar.d());
        if (uVar != null) {
            mVarA.a(TapjoyConstants.TJC_LIBRARY_VERSION, uVar.c());
            mVarA.a("external_version", uVar.b());
            mVarA.a("client_app_version", uVar.a());
        }
        if (z10) {
            mVarA.a(TapjoyConstants.TJC_ADVERTISING_ID, sVar.a());
        }
        return mVarA;
    }
}
