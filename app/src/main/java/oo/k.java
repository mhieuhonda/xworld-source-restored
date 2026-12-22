package oo;

import android.os.Vibrator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements a1.c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ u f34400Suddo;

    public k(u uVar) {
        this.f34400Suddo = uVar;
    }

    @Override // a1.c
    public final void Suddo(String str, String str2, String str3, String str4, d1.a aVar) {
        try {
            ((Vibrator) this.f34400Suddo.f34412Sudif.getSystemService("vibrator")).vibrate(new JSONObject(str4).getLong("milliseconds"));
            aVar.success("{\"ret_code\":0, \"ret_msg\":\"success\"}");
        } catch (Exception unused) {
            aVar.failure("{\"ret_code\":-1, \"ret_msg\":\"json serialize fail\"}");
        }
    }
}
