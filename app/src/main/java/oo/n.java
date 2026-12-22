package oo;

import com.facebook.internal.ServerProtocol;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements a1.c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ u f34403Suddo;

    public n(u uVar) {
        this.f34403Suddo = uVar;
    }

    @Override // a1.c
    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        try {
            String str5 = (String) this.f34403Suddo.Sudlong.get(new JSONObject(str4).getString(ServerProtocol.DIALOG_PARAM_STATE));
            if (str5 == null) {
                str5 = "{}";
            }
            aVar.success(str5);
        } catch (Exception unused) {
            aVar.failure("{\"ret_code\":-1, \"ret_msg\":\"json serialize fail\"}");
        }
    }
}
