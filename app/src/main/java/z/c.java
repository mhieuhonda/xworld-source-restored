package z;

import android.text.TextUtils;
import c.p;
import java.lang.ref.WeakReference;
import java.util.UUID;
import okhttp3.EventListener;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONObject;
import po.x;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static void Suddo(String str, i iVar) {
        String strOptString;
        String strOptString2;
        c.k kVar;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString("request_id");
        } catch (Exception e10) {
            e = e10;
            strOptString = null;
        }
        try {
            strOptString2 = jSONObject.optString("event");
        } catch (Exception e11) {
            e = e11;
            LogUtils.file("SudAiManager", LogUtils.getErrorInfo(e));
            strOptString2 = null;
        }
        m mVar = new m(new WeakReference(iVar), strOptString, strOptString2);
        if (!d.c.f23804Sudif.f37839Suddo) {
            mVar.onFailure(-10103, "Please call initSDK first successfully");
            return;
        }
        p pVar = d.c.Sudnew;
        c.b bVar = (pVar == null || (kVar = pVar.Sudfor) == null) ? null : kVar.Sudthis;
        String str2 = bVar != null ? bVar.f16340Suddo : null;
        if (TextUtils.isEmpty(str2)) {
            mVar.onFailure(-1, "model_api_cfg ai_normal url is null");
            return;
        }
        Request.Builder builderPost = x.Suddo(t.j.Suddo(UUID.randomUUID().toString()), new vo.e(), (EventListener) null).url(str2).post(RequestBody.create(MediaType.get("application/json; charset=utf-8"), str));
        po.i.Suddo(builderPost);
        po.i.f37776Sudif.newCall(builderPost.build()).enqueue(new to.c(mVar));
    }

    public static void Suddo(String str, k kVar) {
        String strOptString;
        String strOptString2;
        c.k kVar2;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString("request_id");
        } catch (Exception e10) {
            e = e10;
            strOptString = null;
        }
        try {
            strOptString2 = jSONObject.optString("event");
        } catch (Exception e11) {
            e = e11;
            LogUtils.file("SudAiManager", LogUtils.getErrorInfo(e));
            strOptString2 = null;
        }
        WeakReference weakReference = new WeakReference(kVar);
        a aVar = new a(weakReference, strOptString, strOptString2);
        if (!d.c.f23804Sudif.f37839Suddo) {
            k kVar3 = (k) weakReference.get();
            if (kVar3 != null) {
                kVar3.Suddo(Suddo(-10103, strOptString, "Please call initSDK first successfully"));
                return;
            }
            return;
        }
        p pVar = d.c.Sudnew;
        c.b bVar = (pVar == null || (kVar2 = pVar.Sudfor) == null) ? null : kVar2.Sudthis;
        String str2 = bVar != null ? bVar.f16341Sudif : null;
        if (TextUtils.isEmpty(str2)) {
            k kVar4 = (k) weakReference.get();
            if (kVar4 != null) {
                kVar4.Suddo(Suddo(-1, strOptString, "model_api_cfg sse url is null"));
                return;
            }
            return;
        }
        Request.Builder builderPost = x.Suddo(t.j.Suddo(UUID.randomUUID().toString()), new vo.e(), (EventListener) null).url(str2).post(RequestBody.create(MediaType.get("application/json; charset=utf-8"), str));
        builderPost.addHeader("sud_log_level_key", "sud_log_level_value_headers");
        po.i.Suddo(builderPost);
        po.i.f37776Sudif.newCall(builderPost.build()).enqueue(new to.i(aVar));
    }

    public static String Suddo(int i10, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_id", str);
            jSONObject.put("ret_code", i10);
            jSONObject.put("ret_msg", str2);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return jSONObject.toString();
    }
}
