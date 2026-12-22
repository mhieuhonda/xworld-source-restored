package oo;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements a1.c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ u f34397Suddo;

    public g(u uVar) {
        this.f34397Suddo = uVar;
    }

    @Override // a1.c
    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret_code", 0);
            jSONObject.put("ret_msg", "success");
            jSONObject.put("user_id", this.f34397Suddo.Sudint);
            jSONObject.put("room_id", this.f34397Suddo.Sudnew);
            jSONObject.put("mg_id", this.f34397Suddo.Sudbyte);
            jSONObject.put("mg_id_str", String.valueOf(this.f34397Suddo.Sudbyte));
            jSONObject.put(ru.ok.android.sdk.d.PARAM_CODE, this.f34397Suddo.Sudtry);
            jSONObject.put("app_id", d.c.Sudbyte);
            jSONObject.put("platform", 2);
            jSONObject.put("bundle_id", d.c.Sudif());
            jSONObject.put("sud_sdk_trace_id", d.c.Sudelse);
            aVar.success(jSONObject.toString());
        } catch (Exception unused) {
            aVar.failure("{\"ret_code\":-1, \"ret_msg\":\"json serialize fail\"}");
        }
    }
}
