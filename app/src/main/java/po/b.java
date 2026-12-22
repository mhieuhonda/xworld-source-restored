package po;

import org.json.JSONObject;
import tech.sud.gip.base.ThreadUtils;
import tech.sud.gip.core.ISudListenerGetMGList;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ String f37763Suddo;
    public final /* synthetic */ x Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final /* synthetic */ ISudListenerGetMGList f37764Sudif;

    public b(x xVar, String str, ISudListenerGetMGList iSudListenerGetMGList) {
        this.Sudfor = xVar;
        this.f37763Suddo = str;
        this.f37764Sudif = iSudListenerGetMGList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iSuddo;
        String strSuddo;
        JSONObject jSONObject;
        e.a aVar = new e.a("getMGList");
        vo.e eVar = new vo.e();
        aVar.Sudvoid = eVar;
        String string = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sdk_token", this.f37763Suddo);
            String str = d.c.f23803Suddo;
            jSONObject2.put("platform", 2);
            strSuddo = x.Suddo(this.Sudfor.Sudint, jSONObject2.toString(), aVar.Sudfor, eVar, (uo.b) null, (a) null);
            try {
                jSONObject = new JSONObject(strSuddo);
                iSuddo = jSONObject.getInt("ret_code");
            } catch (Exception e10) {
                e = e10;
                iSuddo = 0;
            }
        } catch (Exception e11) {
            e = e11;
            iSuddo = 0;
            strSuddo = null;
        }
        try {
            string = jSONObject.getString("ret_msg");
        } catch (Exception e12) {
            e = e12;
            String str2 = "mgList error :" + LogUtils.getErrorInfo(e);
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
        x xVar = this.Sudfor;
        y yVar = new y(this, iSuddo, strSuddo, string);
        xVar.getClass();
        ThreadUtils.postUITask(yVar);
    }
}
