package i;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends t {
    @Override // i.t
    public final void Sudif() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errMsg", "fail: invalid param");
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        Sudif("fail", jSONObject);
    }

    @Override // i.t
    public final void Sudfor() {
    }
}
