package oo;

import com.tapjoy.TapjoyConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements a1.c {
    @Override // a1.c
    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        try {
            a1.a.f83Suddo = new JSONObject(str4).getBoolean(TapjoyConstants.TJC_DEBUG);
            aVar.success("{\"ret_code\":0, \"ret_msg\":\"success\"}");
        } catch (Exception unused) {
            aVar.failure("{\"ret_code\":-1, \"ret_msg\":\"json serialize fail\"}");
        }
    }
}
