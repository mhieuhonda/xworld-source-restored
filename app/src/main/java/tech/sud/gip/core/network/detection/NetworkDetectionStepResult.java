package tech.sud.gip.core.network.detection;

import androidx.core.app.v;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.sdk.d;

/* JADX INFO: loaded from: classes8.dex */
public class NetworkDetectionStepResult {
    public int code;
    public String msg;

    public NetworkDetectionStepResult deepCopy() {
        NetworkDetectionStepResult networkDetectionStepResult = new NetworkDetectionStepResult();
        networkDetectionStepResult.code = this.code;
        networkDetectionStepResult.msg = this.msg;
        return networkDetectionStepResult;
    }

    public JSONObject toJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(d.PARAM_CODE, this.code);
        jSONObject.put(v.CATEGORY_MESSAGE, this.msg);
        return jSONObject;
    }
}
