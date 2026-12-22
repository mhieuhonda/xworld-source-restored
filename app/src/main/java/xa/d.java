package xa;

import android.text.TextUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final ExecutorService f47718Suddo = Executors.newSingleThreadExecutor();

    public static void Suddo() {
        String string = a0.a.Suddo("TechSudMGPGlobal.sp").f82Suddo.getString("key_upload_anr_log_info", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            Suddo(jSONObject.getLong("mgId"), 1, jSONObject.getString("logId"));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void Suddo(long j10, int i10, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g1.e eVar = new g1.e();
        eVar.f24972Suddo = d.c.Sudbyte;
        eVar.f24973Sudif = j10;
        eVar.Sudfor = str;
        eVar.Sudint = d.c.Sudnew();
        eVar.Sudnew = i10;
        f47718Suddo.execute(new f(eVar));
    }
}
