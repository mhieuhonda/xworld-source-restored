package tech.sud.gip.asr.base;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import c.k;
import c.p;
import com.tapjoy.TapjoyConstants;
import l0.m;
import org.json.JSONObject;
import tech.sud.gip.logger.SudLogger;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public final e Sudbyte;
    public boolean Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public long f46095Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public int f46096Suddo;
    public final long Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public String f46097Sudif;
    public long Sudlong;
    public final String Sudnew;
    public final String Sudtry;
    public final b Sudelse = new b(this);
    public final Handler Sudgoto = new Handler(Looper.getMainLooper());
    public final String Sudint = "volc";

    public d(long j10, String str, String str2, e eVar) {
        this.Sudfor = j10;
        this.Sudnew = str;
        this.Sudtry = str2;
        this.Sudbyte = eVar;
    }

    public final void Suddo() {
        String str;
        k kVar;
        c.c cVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f46095Sudchar;
        this.f46095Sudchar = SystemClock.elapsedRealtime();
        if (jElapsedRealtime > 60000) {
            return;
        }
        long j10 = this.Sudlong + jElapsedRealtime;
        this.Sudlong = j10;
        int i10 = this.f46096Suddo + 1;
        this.f46096Suddo = i10;
        String str2 = this.f46097Sudif;
        long j11 = this.Sudfor;
        String str3 = this.Sudint;
        String str4 = this.Sudnew;
        String str5 = this.Sudtry;
        long j12 = (j10 + 999) / 1000;
        c cVar2 = (c) this.Sudbyte;
        String str6 = cVar2.f46094Sudif;
        p pVar = d.c.Sudnew;
        if (pVar == null || (kVar = pVar.Sudfor) == null || (cVar = kVar.Sudcatch) == null || (str = cVar.f16342Suddo) == null) {
            str = null;
        }
        String str7 = str;
        if (TextUtils.isEmpty(str7)) {
            SudLogger.w(cVar2.f46093Suddo, "error onReportDuration error because url is null");
            LogUtils.file("CommonAsrBillingListener", "error onReportDuration error because url is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("seq_no", i10);
            jSONObject.put(TapjoyConstants.TJC_SESSION_ID, str2);
            jSONObject.put("app_id", str6);
            jSONObject.put("mg_id", j11);
            jSONObject.put("platform", 2);
            jSONObject.put("csp", str3);
            jSONObject.put("user_id", str4);
            jSONObject.put("room_id", str5);
            jSONObject.put("duration", j12);
        } catch (Exception e10) {
            LogUtils.file("error:" + LogUtils.getErrorInfo(e10));
            e10.printStackTrace();
        }
        d.c.f23804Sudif.Suddo(str7, jSONObject.toString(), (m) null, new a(), (po.a) null);
    }
}
