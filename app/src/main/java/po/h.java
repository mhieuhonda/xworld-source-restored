package po;

import org.json.JSONObject;
import tech.sud.gip.base.ThreadUtils;
import tech.sud.gip.core.GameInfo;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ long f37773Suddo;
    public final /* synthetic */ String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ String f37774Sudif;
    public final /* synthetic */ String Sudint;
    public final /* synthetic */ p0.h Sudnew;
    public final /* synthetic */ x Sudtry;

    public h(x xVar, long j10, String str, String str2, String str3, p0.h hVar) {
        this.Sudtry = xVar;
        this.f37773Suddo = j10;
        this.f37774Sudif = str;
        this.Sudfor = str2;
        this.Sudint = str3;
        this.Sudnew = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iSuddo;
        JSONObject jSONObject;
        GameInfo gameInfo = new GameInfo();
        e.a aVar = new e.a("getAuthMGInfo");
        aVar.Sudbyte = String.valueOf(this.f37773Suddo);
        vo.e eVar = new vo.e();
        aVar.Sudvoid = eVar;
        String string = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sdk_token", this.f37774Sudif);
            jSONObject2.put("authorization_secret", this.Sudfor);
            jSONObject2.put("mg_id", this.f37773Suddo);
            jSONObject2.put("client_version", 0);
            String str = d.c.f23803Suddo;
            jSONObject2.put("platform", 2);
            jSONObject2.put("uengine_version", "2022.3.56f1c1");
            jSONObject2.put("user_id", e.c.f24283Suddo);
            jSONObject2.put("room_id", this.Sudint);
            jSONObject = new JSONObject(x.Suddo(this.Sudtry.Sudbyte, jSONObject2.toString(), aVar.Sudfor, eVar, (uo.b) null, (a) null));
            iSuddo = jSONObject.getInt("ret_code");
        } catch (Exception e10) {
            e = e10;
            iSuddo = 0;
        }
        try {
            string = jSONObject.getString("ret_msg");
            this.Sudtry.getClass();
            x.Suddo(jSONObject, gameInfo);
        } catch (Exception e11) {
            e = e11;
            String str2 = "authMgInfo error :" + LogUtils.getErrorInfo(e);
            SudLogger.e(x.Sudcatch, str2);
            LogUtils.file("HttpService", str2);
            if (iSuddo == 0) {
                iSuddo = c.a.Suddo(e);
                string = e.toString();
            }
        }
        aVar.Sudnew = iSuddo;
        if (string != null) {
            aVar.Sudtry = string;
        }
        ThreadUtils.postUITask(new e.b(aVar.toString(), false, aVar.f24279Suddo, iSuddo));
        x xVar = this.Sudtry;
        f fVar = new f(this, iSuddo, gameInfo, string);
        xVar.getClass();
        ThreadUtils.postUITask(fVar);
    }
}
