package z;

import android.text.TextUtils;
import org.json.JSONObject;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public final class d implements i {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ f f48044Suddo;

    public d(f fVar) {
        this.f48044Suddo = fVar;
    }

    @Override // z.i
    public final void onCompleted(String str) {
        f fVar = this.f48044Suddo;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i10 = jSONObject.getInt("ret_code");
            String strOptString = jSONObject.optString("ret_msg");
            if (i10 != 0) {
                fVar.f48047Suddo.onFailure(i10, strOptString);
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                fVar.f48048Sudif = jSONObjectOptJSONObject.optString("model_url");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("crypto");
                if (jSONObjectOptJSONObject2 != null) {
                    fVar.Sudfor = jSONObjectOptJSONObject2.optString("algorithm");
                    fVar.Sudint = jSONObjectOptJSONObject2.optString(v8.a.DID_METHOD_KEY);
                }
            }
            if (TextUtils.isEmpty(fVar.f48048Sudif)) {
                fVar.f48047Suddo.onFailure(-1, "modelUrl can not be empty");
                return;
            }
            if (TextUtils.isEmpty(fVar.Sudfor)) {
                fVar.f48047Suddo.onFailure(-1, "algorithm can not be empty");
            } else if (TextUtils.isEmpty(fVar.Sudint)) {
                fVar.f48047Suddo.onFailure(-1, "key can not be empty");
            } else {
                fVar.Suddo();
            }
        } catch (Exception e10) {
            LogUtils.file("AiLoadModelTask", LogUtils.getErrorInfo(e10));
            fVar.f48047Suddo.onFailure(-1, "json error:" + e10.toString());
        }
    }
}
