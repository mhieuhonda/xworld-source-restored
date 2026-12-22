package k;

import androidx.core.view.a1;
import i.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends t {
    public final void Sudint() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errMsg", "没有广告模块");
            jSONObject.put("errCode", a1.TYPE_TEXT);
        } catch (JSONException unused) {
        }
        Sudif("_error", jSONObject);
    }
}
