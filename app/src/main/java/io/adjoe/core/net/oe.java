package io.adjoe.core.net;

import com.vk.silentauth.SilentAuthInfo;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class oe implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final od f26392a = new od();

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("sdk_name", "android");
        jSONObject2.put("version_major", Integer.parseInt((String) this.f26392a.f26391a.get(0)));
        jSONObject2.put("version_minor", Integer.parseInt((String) this.f26392a.f26391a.get(1)));
        jSONObject2.put("version_patchlevel", Integer.parseInt(kotlin.text.z.replace$default(kotlin.text.z.replace$default((String) this.f26392a.f26391a.get(2), "-beta", "", false, 4, (Object) null), "-alpha", "", false, 4, (Object) null)));
        Unit unit = Unit.INSTANCE;
        jSONObject.put("sdk_info", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(new JSONObject().put(SilentAuthInfo.KEY_UUID, "253e7a98-7bb2-5069-9acc-257e1603d156").put("type", "proguard"));
        jSONObject.put("images", jSONArray);
        return jSONObject;
    }
}
