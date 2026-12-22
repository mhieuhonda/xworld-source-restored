package k;

import i.r;
import i.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b extends r {
    @Override // i.r
    public final t Suddo(JSONObject jSONObject) {
        try {
            jSONObject.getString("adUnitId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("style");
            jSONObject2.optInt("left");
            jSONObject2.optInt("top");
            jSONObject2.optInt("width");
            jSONObject2.optInt("height");
            return new d();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
