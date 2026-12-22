package oo;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements a1.c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ u f34391Suddo;

    public a(u uVar) {
        this.f34391Suddo = uVar;
    }

    @Override // a1.c
    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        b.c cVar = b.c.Sudtry;
        Context context = this.f34391Suddo.f34412Sudif;
        cVar.getClass();
        int iSuddo = b.c.Suddo(context);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret_code", 0);
            jSONObject.put("ret_msg", "success");
            jSONObject.put("net_type", iSuddo);
            aVar.success(jSONObject.toString());
        } catch (Exception e10) {
            aVar.failure(c.a.Suddo(e10.toString()));
        }
    }
}
