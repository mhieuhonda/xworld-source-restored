package co;

import bo.c;
import lb.d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static d Suddo(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                d dVar = new d();
                dVar.f32897Suddo = jSONObject.getLong("mgId");
                dVar.f32898Sudif = jSONObject.getString("version");
                dVar.Sudfor = jSONObject.getString("url");
                dVar.Sudint = jSONObject.getString("fNameMd5");
                dVar.Sudnew = jSONObject.getInt("fTotalSize");
                dVar.Sudtry = jSONObject.getLong("lastUseTimestamp");
                return dVar;
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public static c Sudif(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                c cVar = new c();
                cVar.f16337Suddo = jSONObject.getLong("mgId");
                cVar.f16338Sudif = jSONObject.getString("fGamePackageMd5");
                return cVar;
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
