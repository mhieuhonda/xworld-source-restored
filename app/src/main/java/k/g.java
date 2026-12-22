package k;

import i.r;
import i.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g extends r {
    @Override // i.r
    public final t Suddo(JSONObject jSONObject) {
        try {
            jSONObject.getString("adUnitId");
            return new a();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
